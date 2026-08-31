import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Delete_Full_row_Backend")
public class Delete_Full_row_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {

        // ✅ Admin check (hardcoded)
        String name = request.getParameter("Name");
        String password = request.getParameter("Password");

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        if ("shaik majid ali".equalsIgnoreCase(name) && "majidhello".equals(password)
        	    || "Shaik majid ali".equalsIgnoreCase(name) && "Majidhello".equals(password)) {

        	    Model.Service ser = new Model.Service();
        	    String result = ser.Delete_Full_Data();

        	    // ✅ Redirect based on result
        	    if(result.equalsIgnoreCase("success")){
        	        response.sendRedirect("Delete_Full_row.html?status=success");
        	    }
        	    else if(result.equalsIgnoreCase("notfound")){
        	        response.sendRedirect("Delete_Full_row.html?status=notfound");
        	    }
        	    else{
        	        response.sendRedirect("Delete_Full_row.html?status=fail");
        	    }

        	} else {
        	    // ❌ Unauthorized
        	    response.sendRedirect("Delete_Full_row.html?status=unauthorized");
        	}
    }
}