//import java.io.IOException;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//@WebServlet("/Book_Details")
//public class Book_Details extends HttpServlet 
//{
//    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
//            throws ServletException, IOException 
//    {
//        // ✅ Get session
//        HttpSession session = request.getSession(false);
//
//        if (session == null || session.getAttribute("USER_EMAIL") == null) 
//        {
//            response.sendRedirect("Sing_In.html");
//            return;
//        }
//
//        // ✅ Get email automatically from session
//        String email = (String) session.getAttribute("USER_EMAIL");
//
//        String bookName = request.getParameter("bookName");
//        String returnDate = request.getParameter("returnDate");
//
//        response.setContentType("text/html");
//
//        try 
//        {
//            Model.Service ser = new Model.Service();
//
//            boolean result = ser.updateBookByEmail(email, bookName, returnDate);
//
//            if (result) 
//            {
//                // ✅ Redirect (better)
//                response.sendRedirect("Home_Libraries.html");
//            } 
//            else 
//            {
//                response.getWriter().println(
//                    "<h3 style='color:red;text-align:center;'>Update failed!</h3>"
//                );
//            }
//
//        } 
//        catch (Exception e) 
//        {
//            e.printStackTrace();
//        }
//    }
//}

//----------------------------------------------------------------------------------------------------------------

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/Book_Details")
public class Book_Details extends HttpServlet 
{
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException 
    {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("USER_EMAIL") == null) 
        {
            response.sendRedirect("Sing_In.html");
            return;
        }

        // ✔ USE SESSION EMAIL ONLY
        String email = (String) session.getAttribute("USER_EMAIL");

        String bookIds = request.getParameter("bookIds");
        String returnDate = request.getParameter("returnDate");

        System.out.println("EMAIL: " + email);
        System.out.println("BOOK IDS: " + bookIds);
        System.out.println("RETURN DATE: " + returnDate);

        response.setContentType("text/html");

        try 
        {
            Model.Service ser = new Model.Service();

            boolean result = ser.updateBookByEmail(email, bookIds, returnDate);

            if (result) 
            {
                response.sendRedirect("Home_Libraries.html");
            } 
            else 
            {
                response.getWriter().println(
                    "<h3 style='color:red;text-align:center;'>DB operation failed!</h3>"
                );
            }

        } 
        catch (Exception e) 
        {
            e.printStackTrace();
        }
    }
}