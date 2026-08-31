
//import java.io.IOException;
//import java.io.PrintWriter;
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//@WebServlet("/SignIn_Backend")
//public class SignIn_Backend extends HttpServlet {
//
//    public void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String EMAIL = request.getParameter("Email_Name");
//        String PASSWORD = request.getParameter("Password");
//
//        try {
//            // ✅ ADMIN CHECK — unchanged
//            String ADMIN_EMAIL = "admin@gmail.com";
//            String ADMIN_PASSWORD = "admin123";
//            if (ADMIN_EMAIL.equalsIgnoreCase(EMAIL) && ADMIN_PASSWORD.equals(PASSWORD)) {
//                HttpSession session = request.getSession();
//                session.setAttribute("ADMIN", EMAIL);
//                RequestDispatcher re = request.getRequestDispatcher("Home.html");
//                re.forward(request, response);
//                return;
//            }
//
//            // ✅ STUDENT LOGIN
//            Model.Service ser = new Model.Service();
//            Model.codecampus_Data d = ser.Sign_In(EMAIL, PASSWORD);
//
//            if (d != null) {
//                HttpSession session = request.getSession();
//
//                // ✅ FIX: store EMAIL so View_Videos_Data can fetch full user
//                // Old code only stored EMAIL and Password — dashboard got "Guest"
//                session.setAttribute("EMAIL", d.getEmail());
//                session.setAttribute("Password", d.getPassword());
//
//                RequestDispatcher re = request.getRequestDispatcher("View_Videos_Data");
//                re.forward(request, response);
//
//            } else {
//                response.setContentType("text/html");
//                PrintWriter out = response.getWriter();
//                out.println("<h3 style='color:red;text-align:center;'>Invalid Email or Password!</h3>");
//            }
//
//        } catch (Exception e) {
//            System.out.println("Login error: " + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//}
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SignIn_Backend")
public class SignIn_Backend extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String EMAIL    = request.getParameter("Email_Name");
        String PASSWORD = request.getParameter("Password");

        try {
            // ✅ ADMIN CHECK
            String ADMIN_EMAIL    = "admin@gmail.com";
            String ADMIN_PASSWORD = "admin123";

            if (ADMIN_EMAIL.equalsIgnoreCase(EMAIL) && ADMIN_PASSWORD.equals(PASSWORD)) {
                HttpSession session = request.getSession();
                session.setAttribute("ADMIN", EMAIL);
                RequestDispatcher re = request.getRequestDispatcher("Home.html");
                re.forward(request, response);
                return;
            }

            // ✅ STUDENT LOGIN
            Model.Service ser = new Model.Service();

            // First check: does email exist at all?
            Model.codecampus_Data userByEmail = ser.getUserByEmail(EMAIL);

            if (userByEmail == null) {
                // Email not found in DB → redirect back with error code
                response.sendRedirect("SignIn.html?error=EMAIL_NOT_FOUND");
                return;
            }

            // Email exists → now check password
            Model.codecampus_Data d = ser.Sign_In(EMAIL, PASSWORD);

            if (d != null) {
                // ✅ SUCCESS
                HttpSession session = request.getSession();
                session.setAttribute("EMAIL",    d.getEmail());
                session.setAttribute("Password", d.getPassword());
                RequestDispatcher re = request.getRequestDispatcher("View_Videos_Data");
                re.forward(request, response);
            } else {
                // Email exists but password wrong
                response.sendRedirect("SignIn_Page.html?error=INVALID_PASSWORD");
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            e.printStackTrace();
            // Generic server error
            response.sendRedirect("SignIn_Page.html?error=ERROR");
        }
    }
}