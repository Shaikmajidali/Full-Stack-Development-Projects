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

//@WebServlet("/api/browse")
//public class BrowseServlet extends HttpServlet {
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//        if (session == null || session.getAttribute("user") == null) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }
//
//        String email = (String) session.getAttribute("user");
//        Service service = new Service();
//
//        // All users except current user (with their skills)
//        List<UserData> users = service.getAllUsersExcept(email);
//
//        // My skills (to populate "offer" dropdown in modal)
//        List<SkillData> mySkills = service.getSkillsByEmail(email);
//
//        // Match IDs — users who offer what I want AND want what I offer
//        List<String> matchIds = service.getMatchIds(email);
//
//        Gson gson = new Gson();
//        JsonObject root = new JsonObject();
//        root.add("users",    gson.toJsonTree(users));
//        root.add("mySkills", gson.toJsonTree(mySkills));
//        root.add("matchIds", gson.toJsonTree(matchIds));
//
//        response.setContentType("application/json");
//        response.setCharacterEncoding("UTF-8");
//        response.getWriter().write(gson.toJson(root));
//    }
//}

@WebServlet("/api/browse")
public class BrowseServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

//        String email = (String) session.getAttribute("user");
//        System.out.println("=== BrowseServlet ===");
//        System.out.println("Logged in as: " + email);
        String email = (String) session.getAttribute("user");
        System.out.println("SESSION EMAIL = [" + email + "]");
        System.out.println("EMAIL LENGTH  = " + email.length());

        Service service = new Service();

        List<SkillData> mySkills = service.getSkillsByEmail(email);
        List<UserData>  users    = service.getAllUsersExcept(email);
        List<String>    matchIds = service.getMatchIds(email);

        System.out.println("mySkills count : " + mySkills.size());
        System.out.println("users count    : " + users.size());
        System.out.println("matchIds count : " + matchIds.size());

        // Print each skill for debug
        for (SkillData s : mySkills) {
            System.out.println("  skill → " + s.getSkillName() + " | type=" + s.getType() + " | id=" + s.getSkillId());
        }

        Gson gson = new Gson();
        JsonObject root = new JsonObject();
        root.add("users",    gson.toJsonTree(users));
        root.add("mySkills", gson.toJsonTree(mySkills));
        root.add("matchIds", gson.toJsonTree(matchIds));

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(root));
    }
}