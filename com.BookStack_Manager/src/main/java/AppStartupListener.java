
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import Model.ReminderScheduler;

@WebListener
public class AppStartupListener implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {
        System.out.println("🚀 Server Started...");
        ReminderScheduler.startScheduler();
    }

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
    }
}