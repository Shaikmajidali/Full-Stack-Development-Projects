//import java.io.IOException;
//import java.io.PrintWriter;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//@WebServlet("/Sign_In_Backend")
//public class Sign_In_Backend extends HttpServlet 
//{
//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException 
//    {
//        String EMAIL_OR_USERNAME = request.getParameter("email_or_username");
//        String PASSWORD = request.getParameter("password");
//
//        response.setContentType("text/html");
//
//        try 
//        {
//            // ⚙️ Call service method
//            Model.Service ser = new Model.Service();
//            Model.Data_SingUp user = ser.Sign_In(EMAIL_OR_USERNAME, PASSWORD);
//
//            if (user != null) 
//            {
//                // ✅ Create session
//                HttpSession session = request.getSession();
//                session.setAttribute("USER_EMAIL", user.getEmail());
//                session.setAttribute("USER_NAME", user.getFullName());
//
//                // 🔁 Redirect to home/dashboard page
//                RequestDispatcher rd = request.getRequestDispatcher("Home_Libraries.html");
//                rd.forward(request, response);
//            } 
//            else 
//            {
//                // ❌ Invalid login
//                PrintWriter out = response.getWriter();
//                out.println("<h3 style='color:red;text-align:center;'>Invalid Email/Username or Password!</h3>");
//            }
//
//        } 
//        catch (Exception e) 
//        {
//            e.printStackTrace();
//            System.out.println("Error in SignIn_Backend");
//        }
//    }
//}

//----------------------------------------------------------------------------

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Sign_In_Backend")
public class Sign_In_Backend extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String EMAIL_OR_USERNAME = request.getParameter("email_or_username");
        String PASSWORD = request.getParameter("password");

        try {

            if (EMAIL_OR_USERNAME == null || EMAIL_OR_USERNAME.trim().isEmpty()
                    || PASSWORD == null || PASSWORD.trim().isEmpty()) {
                response.sendRedirect("Sign_In.html?error=empty");
                return;
            }

            if ("Admin@gmail.com".equalsIgnoreCase(EMAIL_OR_USERNAME)
                    && "Admin123".equals(PASSWORD)) {

                HttpSession session = request.getSession();
                session.setAttribute("EMAIL", EMAIL_OR_USERNAME);
                session.setAttribute("STUDENT_NAME", "Administrator");
                session.setAttribute("ROLE", "ADMIN");

                response.sendRedirect("Admin_Dashboot_Backend");
                return;
            }
            Model.Service ser = new Model.Service();

            Model.Data_SingUp result =
                    ser.Sign_In(EMAIL_OR_USERNAME.trim(), PASSWORD.trim());

            if (result != null) {

                HttpSession session = request.getSession();
                session.setAttribute("USER_EMAIL", result.getEmail());
                session.setAttribute("USER_NAME", result.getFullName());

                // ✅ REDIRECT TO HOME PAGE
                response.sendRedirect("Home_Libraries.html");

            } else {
                response.sendRedirect("Sign_In.html?error=invalid");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("Sign_In.html?error=server");
        }
    }
}