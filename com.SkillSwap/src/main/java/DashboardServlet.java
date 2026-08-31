//import Model.Service;
//import Model.UserData;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import com.google.gson.Gson;
//
//@WebServlet("/api/dashboard")
//public class DashboardServlet extends HttpServlet {
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//
//        // 🔴 Check login
//        if (session == null || session.getAttribute("user") == null) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }
//
//        String email = (String) session.getAttribute("user");
//
//        Service service = new Service();
//
//        UserData user = service.getUserByEmail(email);
//
//        // 🔴 Send JSON
//        response.setContentType("application/json");
//
//        Gson gson = new Gson();
//
//        // simple response object
//        String json = gson.toJson(new Object() {
//            final UserData userData = user;
//        });
//
//        response.getWriter().write("{\"user\": " + gson.toJson(user) + "}");
//    }
//}

//=============================================================================================================

import Model.Service;
import Model.UserData;
import Model.SkillData;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

@WebServlet("/api/dashboard")
public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String email = (String) session.getAttribute("user");
        Service service = new Service();

        UserData user             = service.getUserByEmail(email);
        List<SkillData> offered   = service.getSkillsByEmailAndType(email, "OFFER");
        List<SkillData> wanted    = service.getSkillsByEmailAndType(email, "WANT");
        int pendingCount          = service.getPendingCount(email);

        Gson gson = new Gson();
        JsonObject root = new JsonObject();
        root.add("user",          gson.toJsonTree(user));
        root.add("offeredSkills", gson.toJsonTree(offered));
        root.add("wantedSkills",  gson.toJsonTree(wanted));
        root.addProperty("pendingCount", pendingCount);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(root));
    }
}