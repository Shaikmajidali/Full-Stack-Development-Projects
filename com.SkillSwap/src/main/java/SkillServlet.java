import Model.Service;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/skill")
public class SkillServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            System.out.println("❌ SkillServlet: No session");
            response.sendRedirect("login.html");
            return;
        }

        String email  = (String) session.getAttribute("user");
        String action = request.getParameter("action");

        System.out.println("✅ SkillServlet hit — email: " + email + " | action: " + action);

        Service service = new Service();

        if ("add".equals(action)) {
            String skillName   = request.getParameter("skillName");
            String category    = request.getParameter("category");
            String type        = request.getParameter("type");
            String proficiency = request.getParameter("proficiency");
            String description = request.getParameter("description");

            System.out.println("📌 skill: " + skillName + " | " + type);

            service.addSkill(email, skillName, category, type, proficiency, description);

        } else if ("delete".equals(action)) {
            int skillId = Integer.parseInt(request.getParameter("skillId"));
            System.out.println("🗑️ Deleting skillId: " + skillId);
            service.deleteSkill(skillId, email);
        }

        response.sendRedirect("dashboard.jsp");
    }
}