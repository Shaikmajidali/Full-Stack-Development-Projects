//
//
//import java.io.IOException;
//import java.security.Provider.Service;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/Delete_Video")
//public class Delete_Video extends HttpServlet 
//{
//	protected void doGet(HttpServletRequest request, HttpServletResponse response)
//	        throws ServletException, IOException {
//
//	    String title = request.getParameter("title");
//
//	    Model.Service s = new Model.Service();
//
//	    // ✅ CALL DELETE METHOD
//	    boolean result = s.deleteVideo(title);
//
//	    // ✅ REDIRECT BACK AFTER DELETE
//	    response.sendRedirect("Delete_Videos");
//	    
//	    boolean status = s.deleteVideo(title);
//
//	    if (status) {
//	        response.sendRedirect("View_Delete_Videos?msg=success");
//	    } else {
//	        response.sendRedirect("View_Delete_Videos?msg=fail");
//	    }
//	}//close of method   
//}//close of class

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Delete_Video")
public class Delete_Video extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String title = request.getParameter("title");

        Model.Service s = new Model.Service();

        // ✅ CALL ONLY ONCE
        boolean status = s.deleteVideo(title);

        // ✅ ONLY ONE REDIRECT
        if (status) {
            response.sendRedirect("View_Delete_Videos?msg=success");
        } else {
            response.sendRedirect("View_Delete_Videos?msg=fail");
        }
    }
}