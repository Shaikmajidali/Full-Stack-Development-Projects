import java.io.IOException;
import java.io.PrintWriter;
import java.security.Provider.Service;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.codecampus_Data;


@WebServlet("/Delete_UserData_Backend")

public class Delete_UserData_Backend extends HttpServlet 
{
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // ✅ Get parameters from form
        String fullName = request.getParameter("sname");
        String email = request.getParameter("email");

        // ✅ Create object (NEW MODEL)
        codecampus_Data ff = new codecampus_Data();
        ff.setFullName(fullName);
        ff.setEmail(email);

        // ✅ Call NEW method
        Model.Service ser = new Model.Service();
        String result = ser.Delete_Detils(ff);

     // ✅ Redirect for UI popup
        if(result != null && result.toLowerCase().contains("delete")) {

            response.sendRedirect("Delete_UserData.html?status=success");

        }
        else if(result != null && result.toLowerCase().contains("not found")) {

            response.sendRedirect("Delete_UserData.html?status=notfound");

        }
        else {

            response.sendRedirect("Delete_UserData.html?status=failed");

        }
    }
}//close of class
