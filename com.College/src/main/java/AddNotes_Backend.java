import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/AddNotes_Backend")
public class AddNotes_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");
        String notes = request.getParameter("notes");

        Model.Service dao = new Model.Service();

        boolean ok = dao.addNotes(email, notes);

        response.setContentType("text/plain");
        response.getWriter().print(ok ? "Notes Added" : "Failed");
    }
}