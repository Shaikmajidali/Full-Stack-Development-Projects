import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Model.Service;

@WebServlet("/SendReminders")
public class SendReminderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Service service = new Service();
        service.sendReminderEmails();

        response.getWriter().println("Reminder Emails Sent!");
    }
}