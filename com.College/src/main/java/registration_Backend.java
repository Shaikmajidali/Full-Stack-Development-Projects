import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

// ── FIX: URL pattern now matches the fetch() call in the front-end exactly.
//    The form action AND fetch URL both use "registration_Backend"
//    so this servlet must map to "/registration_Backend".
@WebServlet("/registration_Backend")
@MultipartConfig(
    maxFileSize    = 5 * 1024 * 1024,   // 5 MB per file
    maxRequestSize = 10 * 1024 * 1024   // 10 MB total
)
public class registration_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ── FIX: Set headers BEFORE writing any response body
        response.setContentType("application/json;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        // Prevent caching so the browser always gets fresh JSON
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");

        try (PrintWriter pw = response.getWriter()) {

            // ── 1. Read text fields ───────────────────────────────
            String STUDENT_NAME = request.getParameter("NAM");
            String EMAIL        = request.getParameter("UnS");
            String PASSWORD     = request.getParameter("PAS");   // ← now sent by the form
            String PHONE        = request.getParameter("PHO");
            String GENDER       = request.getParameter("GEN");
            String COLLEGE      = request.getParameter("COL");

            // ── 2. Basic server-side validation (guards against direct API calls) ──
            if (isBlank(STUDENT_NAME) || isBlank(EMAIL) || isBlank(PHONE)
                    || isBlank(GENDER)   || isBlank(COLLEGE) || isBlank(PASSWORD)) {

                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
                pw.print("{\"status\":\"fail\",\"msg\":\"Required fields are missing.\"}");
                return;
            }

            // ── 3. Populate Data model ────────────────────────────
            Model.Data d = new Model.Data();
            d.setSTUDENT_NAME(STUDENT_NAME.trim());
            d.setEMAIL(EMAIL.trim());
            d.setPASSWORD(PASSWORD);        // hash this in production!
            d.setPHONE(PHONE.trim());
            d.setGENDER(GENDER.trim());
            d.setCOLLEGE(COLLEGE.trim());

            // ── 4. Handle MEMO file (optional) ────────────────────
            Part memoPart = request.getPart("MEMO");
            if (memoPart != null && memoPart.getSize() > 0) {
                try (InputStream is = memoPart.getInputStream()) {
                    d.setMEMO(new ByteArrayInputStream(is.readAllBytes()));
                }
            }

            // ── 5. Handle PHOTO file (optional) ──────────────────
            Part photoPart = request.getPart("PIC");
            if (photoPart != null && photoPart.getSize() > 0) {
                try (InputStream is = photoPart.getInputStream()) {
                    d.setPHOTO(new ByteArrayInputStream(is.readAllBytes()));
                }
            }

            // ── 6. Persist to Oracle DB ───────────────────────────
            Model.Service svc = new Model.Service();
            int rows = svc.registration(d);

            // ── 7. Respond with JSON ──────────────────────────────
            if (rows > 0) {
                response.setStatus(HttpServletResponse.SC_OK);
                pw.print("{\"status\":\"success\",\"msg\":\"Registration successful\"}");
            } else {
                response.setStatus(HttpServletResponse.SC_OK);
                pw.print("{\"status\":\"fail\",\"msg\":\"Failed to insert data. Please try again.\"}");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            try (PrintWriter pw = response.getWriter()) {
                String safeMsg = e.getMessage() != null
                    ? e.getMessage().replace("\"", "'")
                    : "Unknown server error";
                pw.print("{\"status\":\"error\",\"msg\":\"" + safeMsg + "\"}");
            }
        }
    }

    // ── Utility ──────────────────────────────────────────────
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }//close of method doPost
}//close of backend registration