import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import org.apache.tomcat.util.log.UserDataHelper.Mode;

import Model.codecampus_Data;

@WebServlet("/Register_Backend")
@MultipartConfig
public class Register_Backend extends HttpServlet 
{

//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//	{
//		try 
//		{
//			
//			String fullName = request.getParameter("fullname");
//			String fatherName = request.getParameter("fathername");
//			String email = request.getParameter("email");
//			String mobile = request.getParameter("mobile");
//			String dob = request.getParameter("dob");
//			String ageStr = request.getParameter("age");
//			String collegeName = request.getParameter("college");
//			String course=request.getParameter("course");//add new
//			String aadhaar = request.getParameter("aadhaar");
//
//			// ✅ Added gender
//			String gender = request.getParameter("gender");
//
//			// convert age to int
//			int age = Integer.parseInt(ageStr);
//
//			Part memoPart = request.getPart("memo");
//			Part photoPart = request.getPart("photo");
//			Part resumePart = request.getPart("resume");
//
//			// Convert to InputStream
//			InputStream memoImage = memoPart.getInputStream();
//			InputStream photoImage = photoPart.getInputStream();
//			InputStream resumeImage = resumePart.getInputStream();
//
//			Model.codecampus_Data d = new codecampus_Data();
//
//			d.setFullName(fullName);
//			d.setFatherName(fatherName);
//			d.setEmail(email);
//			d.setMobile(mobile);
//			d.setDob(dob);
//			d.setAge(age);
//
//			// ✅ Set gender
//			d.setGender(gender);
//
//			d.setCollegeName(collegeName);
//			d.setCourse(course);
//
////			d.setMemoImage(memoImage);
////			d.setPhotoImage(photoImage);
////			d.setResumeImage(resumeImage);
//			
//			d.setMemoImage(memoPart.getInputStream());
//			d.setPhotoImage(photoPart.getInputStream());
//			d.setResumeImage(resumePart.getInputStream());
//
//			d.setAadhaarNumber(aadhaar);
//			
//			
//			Model.Service service = new Model.Service();
//            int result = service.Register(d);   
//
//            if (result > 0) {
//                response.getWriter().print("✅ Data uploaded successfully");
//            } else {
//                response.getWriter().print("❌ Data not saved");
//            }
//            
////			Model.codecampus_Data d = new codecampus_Data();
////
////			d.setFullName(fullName);
////			d.setFatherName(fatherName);
////			d.setEmail(email);
////			d.setMobile(mobile);
////			d.setDob(dob);
////			d.setAge(age);
////			d.setCollegeName(collegeName);
////			d.setAadhaarNumber(aadhaar);
////
////			try (
////			    InputStream memoImage1 = memoPart.getInputStream();
////			    InputStream photoImage1 = photoPart.getInputStream();
////			    InputStream resumeImage1 = resumePart.getInputStream();
////			) {
////			    d.setMemoImage(memoImage1);
////			    d.setPhotoImage(photoImage1);
////			    d.setResumeImage(resumeImage1);
////
////			    Model.Service service = new Model.Service();
////			    int result = service.Register(d);
////
////			    if (result > 0) {
////			        response.getWriter().print("✅ Data uploaded successfully");
////			    } else {
////			        response.getWriter().print("❌ Data not saved");
////			    }
////			}
//
//    	}//close of try
//		catch (Exception e) 
//		{
//		    e.printStackTrace();   // ✅ show actual error
//		}
//		
//	}//close of method
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    try {

	        // ✅ 1. GET FORM DATA
	        String fullName = request.getParameter("fullname");
	        String fatherName = request.getParameter("fathername");
	        String email = request.getParameter("email");
	        String mobile = request.getParameter("mobile");
	        String dob = request.getParameter("dob");
	        String ageStr = request.getParameter("age");
	        String collegeName = request.getParameter("college");
	        String course = request.getParameter("course");
	        String aadhaar = request.getParameter("aadhaar");
	        String gender = request.getParameter("gender");

	        int age = Integer.parseInt(ageStr);

	        Part memoPart = request.getPart("memo");
	        Part photoPart = request.getPart("photo");
	        Part resumePart = request.getPart("resume");

	        InputStream memoImage = memoPart.getInputStream();
	        InputStream photoImage = photoPart.getInputStream();
	        InputStream resumeImage = resumePart.getInputStream();

	        // ✅ 2. CREATE SERVICE OBJECT
	        Model.Service service = new Model.Service();

	        // 🔥 3. GENERATE PASSWORD (ADD HERE)
	        String password = service.generatePassword();

	        // ✅ 4. SET DATA INTO OBJECT
	        codecampus_Data user = new codecampus_Data();

	        user.setFullName(fullName);
	        user.setFatherName(fatherName);
	        user.setEmail(email);
	        user.setMobile(mobile);
	        user.setDob(dob);
	        user.setAge(age);
	        user.setGender(gender);
	        user.setCollegeName(collegeName);
	        user.setCourse(course);
	        user.setAadhaarNumber(aadhaar);

	        user.setMemoImage(memoImage);
	        user.setPhotoImage(photoImage);
	        user.setResumeImage(resumeImage);

	        // 🔥 5. SET PASSWORD (ADD HERE)
	        user.setPassword(password);

	        // ✅ 6. CALL REGISTER METHOD
	        int result = service.Register(user);

	        // 🔥 7. SHOW PASSWORD TO USER
//	        if (result > 0) {
//
//	            // ✅ SEND EMAIL
//	            Model.MailUtil.sendLoginDetails(email, fullName, password);
//
//	            response.setContentType("text/html");
//	            response.getWriter().println("<h2>Registration Successful ✅</h2>");
//	            response.getWriter().println("<h3>Login details sent to your email 📧</h3>");
//
//	        } else {
//	            response.getWriter().println("Registration Failed ❌");
//	        }
	     // 🔥 CLOSE STREAMS
	        memoImage.close();
	        photoImage.close();
	        resumeImage.close();

	        if (result > 0) {
	        	
	        	// ✅ SEND EMAIL
	        	Model.MailUtil.sendLoginDetails(email, fullName, password);
	        	
	            response.sendRedirect(request.getContextPath() + "/Register_Page.html?status=success");
	        }
	        else if (result == -1) {
	            response.sendRedirect(request.getContextPath() + "/Register_Page.html?status=email");
	        }
	        else if (result == -2) {
	            response.sendRedirect(request.getContextPath() + "/Register_Page.html?status=aadhaar");
	        }
	        else {
	            response.sendRedirect(request.getContextPath() + "/Register_Page.html?status=fail");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
}//close of class
