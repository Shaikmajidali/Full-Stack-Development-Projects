//import java.io.File;
//import java.io.IOException;
//import java.io.InputStream;
//import java.nio.file.Paths;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.MultipartConfig;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.Part;
//
//import org.apache.catalina.Server;
//
//import Model.DataVideo;
//import Model.Service;
//
//@WebServlet("/Login")
//@MultipartConfig(
//       
//)
//public class UplodingVideos_Backend extends HttpServlet {
//
//	@Override
//	protected void doPost(HttpServletRequest request, HttpServletResponse response)
//	        throws ServletException, IOException {
//
//	    try {
//	        // 🔹 Get text fields
//	        String title = request.getParameter("title");
//	        String description = request.getParameter("description");
//
//	        // 🔹 Get file parts
//	        Part videoPart = request.getPart("video");
//	        Part imagePart = request.getPart("image");
//
//	        System.out.println("TITLE = " + title);
//	        System.out.println("DESCRIPTION = " + description);
//	        System.out.println("VIDEO SIZE = " + (videoPart != null ? videoPart.getSize() : 0));
//	        System.out.println("IMAGE SIZE = " + (imagePart != null ? imagePart.getSize() : 0));
//
//	        // 🔹 Create Data object
//	        Model.DataVideo d = new Model.DataVideo();
//	        d.setTitle(title);
//	        d.setDescription(description);
//
//	        // ✅ Set video stream
//	        if (videoPart != null && videoPart.getSize() > 0) {
//	            InputStream videoStream = videoPart.getInputStream();
//	            d.setVideo(videoStream);
//	        }
//
//	        // ✅ Set image stream
//	        if (imagePart != null && imagePart.getSize() > 0) {
//	            InputStream imageStream = imagePart.getInputStream();
//	            d.setImage(imageStream);
//	        }
//
//	        // 🔹 Call service
//	        Model.Service service = new Model.Service();
//	        int result = service.UploadVideo(d);
//
//	        // 🔹 Response
//	        if (result > 0) {
//	            response.getWriter().print("✅ Video & Image uploaded successfully");
//	        } else {
//	            response.getWriter().print("❌ Data not saved");
//	        }
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        response.getWriter().print("⚠ Error occurred");
//	    }
//	}//close of method doPost
//	}//closeing of class
//
//
import java.io.IOException;
import java.io.InputStream;
import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import Model.DataVideo;
import Model.Service;

@WebServlet("/UplodingVideos_Backend")
@MultipartConfig
public class UplodingVideos_Backend extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 🔹 Get text fields
            String title = request.getParameter("title");
            String description = request.getParameter("description");

            // 🔹 Get TIME_FOR_JOIN (from form)
            String timeForJoinStr = request.getParameter("timeForJoin");

            // 🔹 Get video file
            Part videoPart = request.getPart("video");

            System.out.println("TITLE = " + title);
            System.out.println("DESCRIPTION = " + description);
            System.out.println("VIDEO SIZE = " + (videoPart != null ? videoPart.getSize() : 0));
            System.out.println("TIME_FOR_JOIN = " + timeForJoinStr);

            // 🔹 Create Data object
            DataVideo d = new DataVideo();
            d.setTitle(title);
            d.setDescription(description);

            // ✅ Set video stream
            if (videoPart != null && videoPart.getSize() > 0) {
                InputStream videoStream = videoPart.getInputStream();
                d.setVideo(videoStream);
            }

            // ✅ Convert TIME_FOR_JOIN to Timestamp
            if (timeForJoinStr != null && !timeForJoinStr.isEmpty()) {
                // Expected format: "yyyy-MM-ddTHH:mm"
                timeForJoinStr = timeForJoinStr.replace("T", " ") + ":00";
                Timestamp ts = Timestamp.valueOf(timeForJoinStr);
                d.setTimeForJoin(ts);
            }

            // 🔹 Call service
            Service service = new Service();
            int result = service.UploadVideo(d);

            // 🔹 Response
//            if (result > 0) {
//                response.getWriter().print("✅ Video uploaded successfully");
//            } else {
//                response.getWriter().print("❌ Data not saved");
//            }
            
            if (result > 0) {
                response.sendRedirect("Uploding_Videos.html?status=success");
            } else {
                response.sendRedirect("Uploding_Videos.html?status=fail");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().print("⚠ Error occurred");
        }
    }//close of doPost
}//closing of class
