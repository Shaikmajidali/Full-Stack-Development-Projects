import java.io.IOException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import Model.Data;

@WebServlet("/Login_Backend")
public class Login_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String EMAIL    = request.getParameter("Un");
        String PASSWORD = request.getParameter("Ps");

        // ── Basic null/empty guard ──
        if (EMAIL == null || EMAIL.trim().isEmpty()) {
            response.sendRedirect("Login_Page.html?error=email");
            return;
        }
        if (PASSWORD == null || PASSWORD.trim().isEmpty()) {
            response.sendRedirect("Login_Page.html?error=password");
            return;
        }

        try {
            // ── 1. Admin Login ──
        	 // ── ADMIN LOGIN ──
            if ("Aims@gmail.com".equalsIgnoreCase(EMAIL)
                    && "Aims123".equals(PASSWORD)) {

                HttpSession session = request.getSession();
                session.setAttribute("EMAIL", EMAIL);
                session.setAttribute("STUDENT_NAME", "Administrator");
                session.setAttribute("ROLE", "ADMIN");

                response.sendRedirect("Admin_Dashboot_Backend");
                return;
            }


            // ── 2. Normal User Login (DB Check) ──
            Model.Service ser = new Model.Service();
            Data d = ser.loginCheck(EMAIL.trim(), PASSWORD.trim());

            if (d != null) {
                // ✅ Valid — create session and go to dashboard
                HttpSession session = request.getSession(true);
                session.setAttribute("EMAIL",        d.getEMAIL());
                session.setAttribute("PASSWORD",     PASSWORD);
                session.setAttribute("STUDENT_NAME", d.getSTUDENT_NAME());
                session.setAttribute("ROLE",         "STUDENT");
                RequestDispatcher re = request.getRequestDispatcher("Student_dashboard_Backend");
                re.forward(request, response);

            } else {
                // ❌ No match found — could be wrong email or wrong password
                // Redirect back to login page with error flag so the JS popup fires
                response.sendRedirect("Login_Page.html?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            // Server-side exception — show a different popup
            response.sendRedirect("Login_Page.html?error=server");
        }
    }

    // Prevent direct GET access to this servlet URL
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Login_Page.html");
    }
}