import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.Service;
import Model.codecampus_Data;

@WebServlet("/Login_Backend")
public class Login_Backend extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String EMAIL = request.getParameter("Email");
        String PASSWORD = request.getParameter("Password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            // ✅ ADMIN CREDENTIALS (only admin can login)
            String ADMIN_EMAIL = "admin@gmail.com";
            String ADMIN_PASSWORD = "admin123";

            if (ADMIN_EMAIL.equalsIgnoreCase(EMAIL) && ADMIN_PASSWORD.equals(PASSWORD)) {

                // Create admin session
                HttpSession session = request.getSession();
                session.setAttribute("ADMIN", EMAIL);

                // Forward to full data view
                RequestDispatcher re = request.getRequestDispatcher("View_Full_Data");
                re.forward(request, response);
                return;
            }

            // ❌ If not admin → reject
            out.println("<h3 style='color:red;text-align:center;'>Access Denied! Admin Only Login</h3>");
            return;

        } catch (Exception e) {
            System.out.println("Login error: " + e);
            out.println("<h3 style='color:red;text-align:center;'>Something went wrong!</h3>");
        }

    }// close doGet

}// close class