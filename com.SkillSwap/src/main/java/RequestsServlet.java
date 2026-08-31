import Model.Service;
import Model.RequestData;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

//@WebServlet("/api/requests")
//public class RequestsServlet extends HttpServlet {
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//
//        if (session == null || session.getAttribute("user") == null) {
//            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            return;
//        }
//
//        String email = (String) session.getAttribute("user");
//
//        Service service = new Service();
//
//        List<RequestData> received = service.getReceivedRequests(email);
//        List<RequestData> sent = service.getSentRequests(email);
//
//        Gson gson = new Gson();
//
//        JsonObject root = new JsonObject();
//        root.addProperty("userId", email);
//        root.add("received", gson.toJsonTree(received));
//        root.add("sent", gson.toJsonTree(sent));
//
//        response.setContentType("application/json");
//        response.setCharacterEncoding("UTF-8");
//        response.getWriter().write(gson.toJson(root));
//    }
@WebServlet("/api/requests")
public class RequestsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        String email = (String) session.getAttribute("user");
        Service service = new Service();

        List<RequestData> received = service.getReceivedRequests(email);
        List<RequestData> sent     = service.getSentRequests(email);

        Gson gson = new Gson();
        JsonObject root = new JsonObject();
        root.addProperty("userId", email);
        root.add("received", gson.toJsonTree(received));
        root.add("sent",     gson.toJsonTree(sent));

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(gson.toJson(root));
    }  // ← closes doGet
}      // ← closes class  (THIS WAS MISSING)
