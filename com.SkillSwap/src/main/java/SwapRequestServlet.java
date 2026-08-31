//import Model.Service;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//
//@WebServlet("/swaprequest")
//public class SwapRequestServlet extends HttpServlet {
//
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//        if (session == null || session.getAttribute("user") == null) {
//            response.sendRedirect("login.html");
//            return;
//        }
//
//        String email  = (String) session.getAttribute("user");
//        String action = request.getParameter("action");
//
//        Service service = new Service();
//
//        System.out.println("Action: " + action);
//
//        // 🔥 HANDLE SEND REQUEST (FROM BROWSE PAGE)
//        if ("send".equals(action)) {
//
//            String offeredStr = request.getParameter("offeredSkillId");
//            String wantedStr  = request.getParameter("wantedSkillId");
//            String receiverId = request.getParameter("receiverId");
//
//            int offeredSkillId = 0;
//            int wantedSkillId  = 0;
//
//            try {
//                if (offeredStr != null && !offeredStr.isEmpty()) {
//                    offeredSkillId = Integer.parseInt(offeredStr);
//                }
//                if (wantedStr != null && !wantedStr.isEmpty()) {
//                    wantedSkillId = Integer.parseInt(wantedStr);
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//                response.getWriter().println("Invalid input");
//                return;
//            }
//
//            if (offeredSkillId == 0 || wantedSkillId == 0) {
//                response.getWriter().println("Please select skills");
//                return;
//            }
//
//            // ✅ CALL SERVICE METHOD (YOU MUST HAVE THIS)
//            service.createSwapRequest(email, receiverId, offeredSkillId, wantedSkillId);
//
//            response.sendRedirect("browse.html");
//            return;
//        }
//
//        // 🔥 HANDLE ACCEPT / REJECT / COMPLETE
//        String requestIdStr = request.getParameter("requestId");
//
//        int requestId = 0;
//        if (requestIdStr != null && !requestIdStr.isEmpty()) {
//            requestId = Integer.parseInt(requestIdStr);
//        } else {
//            System.out.println("❌ requestId is missing");
//            response.sendRedirect("requests.html");
//            return;
//        }
//
//        System.out.println("SwapRequestServlet: action=" + action + " requestId=" + requestId);
//
//        switch (action) {
//            case "accept":
//                service.updateRequestStatus(requestId, "ACCEPTED", email);
//                break;
//            case "reject":
//                service.updateRequestStatus(requestId, "REJECTED", email);
//                break;
//            case "complete":
//                service.updateRequestStatus(requestId, "COMPLETED", email);
//                break;
//        }
//
//        response.sendRedirect("requests.html");
//    }
//}

//==========================================================================================================================
import Model.Service;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
@WebServlet("/swaprequest")
public class SwapRequestServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        String email  = (String) session.getAttribute("user");
        String action = request.getParameter("action");

        System.out.println("=== SwapRequestServlet ===");
        System.out.println("action     = " + action);
        System.out.println("email      = " + email);

        Service service = new Service();

        if ("send".equals(action)) {
            String receiverId  = request.getParameter("receiverId");
            String offeredStr  = request.getParameter("offeredSkillId");
            String wantedStr   = request.getParameter("wantedSkillId");
            String message     = request.getParameter("message");

            System.out.println("receiverId     = " + receiverId);
            System.out.println("offeredSkillId = " + offeredStr);
            System.out.println("wantedSkillId  = " + wantedStr);

            // Validate before inserting
            if (receiverId == null || receiverId.equals("undefined") || receiverId.isEmpty()) {
                System.out.println("❌ Invalid receiverId — aborting");
                response.sendRedirect("browse.html?error=invalid");
                return;
            }

            int offeredSkillId = Integer.parseInt(offeredStr);
            int wantedSkillId  = Integer.parseInt(wantedStr);

            service.sendSwapRequest(email, receiverId, offeredSkillId, wantedSkillId, message);
            response.sendRedirect("browse.html?success=sent");

        } else {
            int requestId = Integer.parseInt(request.getParameter("requestId"));
            switch (action) {
                case "accept":   service.updateRequestStatus(requestId, "ACCEPTED",  email); break;
                case "reject":   service.updateRequestStatus(requestId, "REJECTED",  email); break;
                case "complete": service.updateRequestStatus(requestId, "COMPLETED", email); break;
            }
            response.sendRedirect("requests.html");
        }
    }
}