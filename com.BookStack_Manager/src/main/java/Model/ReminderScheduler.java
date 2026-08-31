//package Model;
//
//import java.util.concurrent.Executors;
//import java.util.concurrent.ScheduledExecutorService;
//import java.util.concurrent.TimeUnit;
//import Model.Service;
//
//public class ReminderScheduler {
//
//    public static void startScheduler() {
//
//        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
//
//        Runnable task = new Runnable() {
//            public void run() {
//                System.out.println("🔄 Checking database...");
//
//                Service service = new Service();
//                int count = service.sendReminderEmails();
//
//                System.out.println("✅ Emails sent: " + count);
//            }
//        };
//
//        // Run every 24 hours
//        scheduler.scheduleAtFixedRate(task, 0, 1, TimeUnit.DAYS);
//    }
//}

//==========================================================================================

package Model;

import java.util.concurrent.*;

public class ReminderScheduler {

    private static ScheduledExecutorService scheduler;

    public static void startScheduler() {

        if (scheduler == null) {
            scheduler = Executors.newSingleThreadScheduledExecutor();
        }

        Runnable task = new Runnable() {
            public void run() {
                try {
                    System.out.println("🔄 Running Daily Email Reminder Check...");

                    Service service = new Service();
                    int count = service.sendReminderEmails();

                    System.out.println("✅ Emails Sent: " + count);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };

        // 🔥 Run every 24 hours
        scheduler.scheduleAtFixedRate(task, 0, 24, TimeUnit.HOURS);
    }
}