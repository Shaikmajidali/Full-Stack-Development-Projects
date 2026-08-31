//import java.io.IOException;
//import java.io.PrintWriter;
//
//import javax.servlet.RequestDispatcher;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/Password_Generator_Backend")
//public class Course_Details_Backend extends HttpServlet {
//
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
//	{
//		// Get values from form
//		String FULL_NAME = request.getParameter("name");  
//		String EMAIL = request.getParameter("email");  
//		String PASSWORD = request.getParameter("password");  
//		String  G_LINK = request.getParameter("link");//link
//
//		// Put values into codecampus_Data object
//		Model.codecampus_Data enp = new Model.codecampus_Data();
//
//		enp.setFullName(FULL_NAME);
//		enp.setEmail(EMAIL);
//		enp.setPassword(PASSWORD);
//        enp.setG_link(G_LINK);
//		// Call service
//		Model.Service h = new Model.Service();
//		String S = h.Password_Generator(enp);
//
//		// Response back to browser
//		response.setContentType("text/html");
//		PrintWriter pw = response.getWriter();
//
//		pw.print("<h1>🔐 Password Update Status</h1>");
//		pw.print("<p>" + S +"</p>");		
//	}//close of method doPost
//}//close of class
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Course_Details_Backend")
public class Course_Details_Backend extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // ✅ Get values from form
        String COURSE = request.getParameter("course");
        String TIME = request.getParameter("time");
        String G_LINK = request.getParameter("link");

        // ✅ Set into model
        Model.codecampus_Data data = new Model.codecampus_Data();
        data.setCourse(COURSE);
        data.setClassTime(TIME);
        data.setG_link(G_LINK);

        // ✅ Call service
        Model.Service service = new Model.Service();
        String result = service.updateCourseDetails(data);

        // ✅ Response
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

     // ✅ REDIRECT (for popup UI)
        if(result != null && result.toLowerCase().contains("updated")) {

            // Extract number of students (optional)
            String count = result.replaceAll("\\D+", "");
            if(count.isEmpty()) count = "1";

            response.sendRedirect("Course_Details.html?status=success&count=" 
                                  + count + "&time=" + TIME);

        }
        else if(result != null && result.toLowerCase().contains("not found")) {

            response.sendRedirect("Course_Details.html?status=notfound");

        }
        else {

            response.sendRedirect("Course_Details.html?status=failed");

        }
    }
}
