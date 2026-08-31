import Model.Service;
import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Model.Service service = new Model.Service();

        boolean result = service.loginUser(email, password);

        if (result) {
            // ✅ SUCCESS
            HttpSession session = request.getSession();
            session.setAttribute("user", email);

            response.sendRedirect("dashboard.jsp");
        } else {
            // ❌ FAILED
            response.sendRedirect("login.html?error=invalid");
        }
    }
}