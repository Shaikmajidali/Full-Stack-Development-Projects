//import java.io.IOException;
//
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/DeleteStudent_Backend")
//public class DeleteStudent_Backend extends HttpServlet {
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws IOException {
//
//        String email = request.getParameter("email");
//
//        Model.Service dao = new Model.Service();
//
//        boolean ok = dao.deleteStudent(email);
//
//        response.getWriter().print(ok ? "Deleted" : "Failed");
//    }
//}

import java.io.IOException;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteStudent_Backend")
public class DeleteStudent_Backend extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String email = request.getParameter("email");

        Model.Service dao = new Model.Service();

        boolean ok = dao.deleteStudent(email);

        response.setContentType("text/plain");
        response.getWriter().print(ok ? "Deleted Successfully" : "Delete Failed");
    }
}