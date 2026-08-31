import Model.Service;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/feedback")
public class FeedbackServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String email      = (String) session.getAttribute("user");
        int    requestId  = Integer.parseInt(request.getParameter("requestId"));
        String receiverId = request.getParameter("receiverId");
        int    rating     = Integer.parseInt(request.getParameter("rating"));
        String comment    = request.getParameter("comment");

        Service service = new Service();
        service.saveFeedback(email, receiverId, requestId, rating, comment);

        response.sendRedirect("requests.html");
    }
}