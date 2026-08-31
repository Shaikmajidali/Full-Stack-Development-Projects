//import java.io.IOException;
//import java.io.PrintWriter;
//import java.net.URLEncoder;
//import java.util.Vector;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//
//import Model.DataVideo;
//
//@WebServlet("/View_Delete_Videos")
//public class View_Delete_Videos extends HttpServlet {
//
//protected void doGet(HttpServletRequest request, HttpServletResponse response)
//        throws ServletException, IOException {
//
//    Model.Service n = new Model.Service();
//    Vector<DataVideo> list = n.fetchVideos();
//
//    response.setContentType("text/html;charset=UTF-8");
//    PrintWriter out = response.getWriter();
//
//    out.println("<html><head><title>Delete Videos</title>");
//
//    /* ================= CSS ================= */
//    out.println("<style>");
//    out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Segoe UI;}");
//
//    out.println("body{background:linear-gradient(rgba(10,10,30,0.9),rgba(10,10,30,0.95)),url('Logo.png');background-size:cover;color:white;}");
//
//    out.println(".center{padding:30px;display:grid;grid-template-columns:repeat(auto-fit,minmax(300px,1fr));gap:20px;}");
//
//    out.println(".video-card{position:relative;background:rgba(255,255,255,0.08);padding:15px;border-radius:15px;box-shadow:0 10px 25px rgba(0,0,0,0.5);transition:0.3s;}");
//
//    out.println(".video-card:hover{transform:scale(1.05);} ");
//
//    out.println("video{width:100%;border-radius:10px;margin-top:10px;}");
//
//    out.println(".menu{position:absolute;top:10px;right:10px;font-size:22px;cursor:pointer;}");
//
//    out.println(".dropdown{display:none;position:absolute;right:10px;top:35px;background:white;color:black;border-radius:8px;box-shadow:0 5px 15px rgba(0,0,0,0.3);} ");
//
//    out.println(".dropdown a{display:block;padding:10px;text-decoration:none;color:black;}");
//
//    out.println(".dropdown a:hover{background:#f2f2f2;}");
//
//    out.println("</style></head><body>");
//
//    /* ================= TITLE ================= */
//    out.println("<h2 style='text-align:center;margin:20px;color:#00e5ff;'>Manage Videos</h2>");
//
//    /* ================= SUCCESS MESSAGE ================= */
//    String msg = request.getParameter("msg");
//    if (msg != null) {
//        out.println("<p style='text-align:center;color:lightgreen;font-size:18px;'>" + msg + "</p>");
//    }
//
//    /* ================= VIDEO GRID ================= */
//    out.println("<div class='center'>");
//
//    for (DataVideo v : list) {
//
//        String encodedTitle = URLEncoder.encode(v.getTitle(), "UTF-8");
//
//        out.println("<div class='video-card'>");
//
//        /* 3 DOT MENU */
//        out.println("<div class='menu' onclick=\"toggleMenu(this)\">⋮</div>");
//
//        out.println("<div class='dropdown'>");
//        out.println("<a href='Delete_Video?title=" + encodedTitle + 
//        "' onclick=\"return confirm('Delete this video?')\">Delete</a>");
//        out.println("</div>");
//
//        out.println("<h3>" + v.getTitle() + "</h3>");
//        out.println("<p>" + v.getDescription() + "</p>");
//
//        out.println("<video controls>");
//        out.println("<source src='StreamVideo?title=" + encodedTitle + "' type='video/mp4'>");
//        out.println("</video>");
//
//        out.println("</div>");
//    }
//
//    out.println("</div>");
//
//    /* ================= JS ================= */
//    out.println("<script>");
//
//    out.println("function toggleMenu(el){");
//    out.println(" let d = el.nextElementSibling;");
//    out.println(" d.style.display = d.style.display==='block' ? 'none':'block';");
//    out.println("}");
//
//    out.println("window.onclick=function(e){");
//    out.println(" if(!e.target.matches('.menu')){");
//    out.println("  document.querySelectorAll('.dropdown').forEach(x=>x.style.display='none');");
//    out.println(" }");
//    out.println("}");
//
//    out.println("</script>");
//
//    out.println("</body></html>");
//}
//}

//----------------------------------------------new--code----------------------------------------------------
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.net.URLEncoder;
//import java.util.Vector;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//
//import Model.DataVideo;
//
//@WebServlet("/View_Delete_Videos")
//public class View_Delete_Videos extends HttpServlet {
//
//protected void doGet(HttpServletRequest request, HttpServletResponse response)
//        throws ServletException, IOException {
//
//    Model.Service n = new Model.Service();
//    Vector<DataVideo> list = n.fetchVideos();
//
//    response.setContentType("text/html;charset=UTF-8");
//    PrintWriter out = response.getWriter();
//
//    String msg = request.getParameter("msg");
//
//    out.println("<html><head><title>Delete Videos</title>");
//
//    /* ================= YOUR SAME CSS ================= */
//    out.println("<style>");
//    out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Segoe UI;}");
//
//    out.println("body{background:linear-gradient(rgba(10,10,30,0.9),rgba(10,10,30,0.95)),url('Logo.png');background-size:cover;color:white;}");
//
//    out.println(".center{padding:30px;display:grid;grid-template-columns:repeat(auto-fit,minmax(300px,1fr));gap:20px;}");
//
//    out.println(".video-card{position:relative;background:rgba(255,255,255,0.08);padding:15px;border-radius:15px;box-shadow:0 10px 25px rgba(0,0,0,0.5);transition:0.3s;}");
//
//    out.println(".video-card:hover{transform:scale(1.05);} ");
//
//    out.println("video{width:100%;border-radius:10px;margin-top:10px;}");
//
//    out.println(".menu{position:absolute;top:10px;right:10px;font-size:22px;cursor:pointer;}");
//
//    out.println(".dropdown{display:none;position:absolute;right:10px;top:35px;background:white;color:black;border-radius:8px;}");
//
//    out.println(".dropdown a{display:block;padding:10px;text-decoration:none;color:black;}");
//
//    /* 🔥 ONLY POPUP CSS ADDED */
//    out.println(".popup{position:fixed;top:0;left:0;width:100%;height:100%;background:rgba(0,0,0,0.6);display:none;justify-content:center;align-items:center;z-index:9999;}");
//    out.println(".popup-box{background:white;color:black;padding:25px;border-radius:10px;text-align:center;}");
//    out.println(".popup-box button{margin-top:10px;padding:8px 15px;background:#2575fc;color:white;border:none;border-radius:5px;}");
//
//    out.println("</style></head><body>");
//
//    out.println("<h2 style='text-align:center;margin:20px;color:#00e5ff;'>Manage Videos</h2>");
//
//    /* ================= VIDEO GRID ================= */
//    out.println("<div class='center'>");
//
//    for (DataVideo v : list) {
//
//        String encodedTitle = URLEncoder.encode(v.getTitle(), "UTF-8");
//
//        out.println("<div class='video-card'>");
//
//        out.println("<div class='menu' onclick=\"toggleMenu(this)\">⋮</div>");
//
//        out.println("<div class='dropdown'>");
//        out.println("<a href='Delete_Video?title=" + encodedTitle + "' onclick=\"return confirm('Delete this video?')\">Delete</a>");
//        out.println("</div>");
//
//        out.println("<h3>" + v.getTitle() + "</h3>");
//        out.println("<p>" + v.getDescription() + "</p>");
//
//        out.println("<video controls>");
//        out.println("<source src='StreamVideo?title=" + encodedTitle + "' type='video/mp4'>");
//        out.println("</video>");
//
//        out.println("</div>");
//    }
//
//    out.println("</div>");
//
//    /* 🔥 POPUP HTML (ADDED ONLY) */
//    out.println("<div id='popup' class='popup'>");
//    out.println("<div class='popup-box'>");
//    out.println("<h3 id='popupMsg'></h3>");
//    out.println("<button onclick='closePopup()'>OK</button>");
//    out.println("</div></div>");
//
//    /* ================= JS ================= */
//    out.println("<script>");
//
//    out.println("function toggleMenu(el){");
//    out.println(" let d = el.nextElementSibling;");
//    out.println(" d.style.display = d.style.display==='block' ? 'none':'block';");
//    out.println("}");
//
//    out.println("window.onclick=function(e){");
//    out.println(" if(!e.target.matches('.menu')){");
//    out.println("  document.querySelectorAll('.dropdown').forEach(x=>x.style.display='none');");
//    out.println(" }");
//    out.println("}");
//
//    /* 🔥 POPUP LOGIC */
//    if (msg != null) {
//
//        String message = "";
//
//        if (msg.equals("success")) {
//            message = "Video Deleted Successfully ✅";
//        } else if (msg.equals("fail")) {
//            message = "Delete Failed ❌";
//        } else {
//            message = "Something went wrong ⚠";
//        }
//
//        out.println("<script>");
//        out.println("window.onload = function() {");
//        out.println(" document.getElementById('popupMsg').innerText = '" + message + "';");
//        out.println(" document.getElementById('popup').style.display = 'flex';");
//        out.println("};");
//
//        out.println("function closePopup(){");
//        out.println(" document.getElementById('popup').style.display='none';");
//        out.println(" window.history.replaceState({}, document.title, window.location.pathname);");
//        out.println("}");
//        out.println("</script>");
//    }
//
//    out.println("function showPopup(msg){");
//    out.println(" document.getElementById('popupMsg').innerText = msg;");
//    out.println(" document.getElementById('popup').style.display='flex';");
//    out.println("}");
//
//    out.println("function closePopup(){");
//    out.println(" document.getElementById('popup').style.display='none';");
//    out.println(" window.history.replaceState({}, document.title, window.location.pathname);");
//    out.println("}");
//
//    out.println("</script>");
//    out.println("</body></html>");
//}
//}
//------------------------------------------------------------------------------------
import java.io.IOException;
import java.io.PrintWriter;
import java.net.URLEncoder;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Model.DataVideo;

@WebServlet("/View_Delete_Videos")
public class View_Delete_Videos extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Model.Service n = new Model.Service();
        Vector<DataVideo> list = n.fetchVideos();

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        /* ✅ MESSAGE RECEIVED HERE */
        String msg = request.getParameter("msg");

        out.println("<html><head><title>Delete Videos</title>");

        /* ================= YOUR SAME CSS ================= */
        out.println("<style>");
        out.println("*{margin:0;padding:0;box-sizing:border-box;font-family:Segoe UI;}");

        out.println("body{background:linear-gradient(rgba(10,10,30,0.9),rgba(10,10,30,0.95)),url('Logo.png');background-size:cover;color:white;}");

        out.println(".center{padding:30px;display:grid;grid-template-columns:repeat(auto-fit,minmax(300px,1fr));gap:20px;}");

        out.println(".video-card{position:relative;background:rgba(255,255,255,0.08);padding:15px;border-radius:15px;box-shadow:0 10px 25px rgba(0,0,0,0.5);transition:0.3s;}");
        out.println(".video-card:hover{transform:scale(1.05);} ");

        out.println("video{width:100%;border-radius:10px;margin-top:10px;}");

        out.println(".menu{position:absolute;top:10px;right:10px;font-size:22px;cursor:pointer;}");

        out.println(".dropdown{display:none;position:absolute;right:10px;top:35px;background:white;color:black;border-radius:8px;}");

        out.println(".dropdown a{display:block;padding:10px;text-decoration:none;color:black;}");

        /* ================= POPUP CSS ================= */
        out.println(".popup{position:fixed;top:0;left:0;width:100%;height:100%;background:rgba(0,0,0,0.6);display:none;justify-content:center;align-items:center;z-index:9999;}");
        out.println(".popup-box{background:white;color:black;padding:25px;border-radius:10px;text-align:center;}");
        out.println(".popup-box button{margin-top:10px;padding:8px 15px;background:#2575fc;color:white;border:none;border-radius:5px;cursor:pointer;}");

        out.println("</style></head><body>");

        out.println("<h2 style='text-align:center;margin:20px;color:#00e5ff;'>Manage Videos</h2>");

        /* ================= VIDEO GRID ================= */
        out.println("<div class='center'>");

        for (DataVideo v : list) {

            String encodedTitle = URLEncoder.encode(v.getTitle(), "UTF-8");

            out.println("<div class='video-card'>");

            out.println("<div class='menu' onclick=\"toggleMenu(this)\">⋮</div>");

            out.println("<div class='dropdown'>");
            out.println("<a href='Delete_Video?title=" + encodedTitle + "' onclick=\"return confirm('Delete this video?')\">Delete</a>");
            out.println("</div>");

            out.println("<h3>" + v.getTitle() + "</h3>");
            out.println("<p>" + v.getDescription() + "</p>");

            out.println("<video controls>");
            out.println("<source src='StreamVideo?title=" + encodedTitle + "' type='video/mp4'>");
            out.println("</video>");

            out.println("</div>");
        }

        out.println("</div>");

        /* ================= POPUP HTML ================= */
        out.println("<div id='popup' class='popup'>");
        out.println("<div class='popup-box'>");
        out.println("<h3 id='popupMsg'></h3>");
        out.println("<button onclick='closePopup()'>OK</button>");
        out.println("</div></div>");

        /* ================= JS ================= */
        out.println("<script>");

        out.println("function toggleMenu(el){");
        out.println(" let d = el.nextElementSibling;");
        out.println(" d.style.display = d.style.display==='block' ? 'none':'block';");
        out.println("}");

        out.println("window.onclick=function(e){");
        out.println(" if(!e.target.matches('.menu')){");
        out.println("  document.querySelectorAll('.dropdown').forEach(x=>x.style.display='none');");
        out.println(" }");
        out.println("}");

        /* ================= POPUP LOGIC ================= */
        if (msg != null) {

            String message = "";

            if (msg.equals("success")) {
                message = "Video Deleted Successfully ✅";
            } else if (msg.equals("fail")) {
                message = "Delete Failed ❌";
            } else {
                message = "Something went wrong ⚠";
            }

            out.println("window.onload=function(){");
            out.println(" document.getElementById('popupMsg').innerText = '" + message + "';");
            out.println(" document.getElementById('popup').style.display='flex';");
            out.println("};");
        }

        out.println("function closePopup(){");
        out.println(" document.getElementById('popup').style.display='none';");
        out.println(" window.history.replaceState({}, document.title, window.location.pathname);");
        out.println("}");

        out.println("</script>");

        out.println("</body></html>");
    }
}