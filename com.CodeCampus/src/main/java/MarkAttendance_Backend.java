//import java.io.IOException;
//import java.io.PrintWriter;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//@WebServlet("/MarkAttendance")
//public class MarkAttendance_Backend extends HttpServlet {
//
//    // ── How many minutes BEFORE the scheduled time the student may join ──
//    private static final int EARLY_MINUTES = 2;
//
//    // ── How many minutes AFTER the scheduled time the student may still join ──
//    private static final int GRACE_MINUTES = 5;
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        response.setContentType("application/json;charset=UTF-8");
//        PrintWriter out = response.getWriter();
//
//        HttpSession session = request.getSession(false);
//
//        /* ── 1. Session / email guard ─────────────────────────────────── */
//        if (session == null || session.getAttribute("EMAIL") == null) {
//            out.print("{\"success\":false,\"message\":\"Session expired. Please log in again.\"}");
//            return;
//        }
//
//        String email = (String) session.getAttribute("EMAIL");
//
//        /* ── 2. Load user from DB ─────────────────────────────────────── */
//        Model.Service service = new Model.Service();
//        Model.Signin_fetch user = service.fetchUserForDashboard(email);
//
//        if (user == null) {
//            out.print("{\"success\":false,\"message\":\"User not found.\"}");
//            return;
//        }
//
//        String rawClassTime = user.getClassTime();           // e.g. "14:30" or "14:30:00"
//        if (rawClassTime == null || rawClassTime.length() < 5) {
//            out.print("{\"success\":false,\"message\":\"No class time configured for your account.\"}");
//            return;
//        }
//
//        // Normalise to "HH:MM"
//        String classTime = rawClassTime.substring(0, 5);
//
//        /* ── 3. Server-side time validation (cannot be spoofed by JS) ─── */
//        java.time.LocalTime now       = java.time.LocalTime.now();
//        java.time.LocalTime scheduled;
//        try {
//            String[] parts = classTime.split(":");
//            scheduled = java.time.LocalTime.of(Integer.parseInt(parts[0]),
//                                               Integer.parseInt(parts[1]));
//        } catch (Exception e) {
//            out.print("{\"success\":false,\"message\":\"Invalid class time format in database.\"}");
//            return;
//        }
//
//        long diffSeconds = java.time.Duration.between(scheduled, now).getSeconds();
//        // diffSeconds < 0 → before class,  diffSeconds > 0 → after class
//
//        boolean tooEarly = diffSeconds < -(EARLY_MINUTES * 60L);
//        boolean tooLate  = diffSeconds > (GRACE_MINUTES  * 60L);
//
//        if (tooEarly) {
//            long waitSec = -(diffSeconds) - (EARLY_MINUTES * 60L);
//            long waitMin = waitSec / 60;
//            long waitS   = waitSec % 60;
//            out.print("{\"success\":false,\"message\":\"Class hasn't started yet. Please wait "
//                      + waitMin + "m " + waitS + "s.\"}");
//            return;
//        }
//
//        if (tooLate) {
//            out.print("{\"success\":false,\"message\":\"The join window has closed. Class started at "
//                      + classTime + " and the window was " + GRACE_MINUTES + " minutes.\"}");
//            return;
//        }
//
//        /* ── 4. Record attendance in DB ───────────────────────────────── */
//        boolean recorded = service.markAttendance(email, classTime);
//
//        if (recorded) {
//            // Return the Google Meet link so JS can open it
//            String gLink = (user.getG_link() != null && !user.getG_link().isEmpty())
//                           ? user.getG_link() : "#";
//            out.print("{\"success\":true,\"message\":\"Attendance marked! Joining class…\","
//                      + "\"link\":\"" + escapeJson(gLink) + "\"}");
//        } else {
//            out.print("{\"success\":false,\"message\":\"Attendance already recorded or a database error occurred.\"}");
//        }
//    }
//
//    /** Minimal JSON string escaper — avoids XSS in the link value */
//    private String escapeJson(String s) {
//        return s.replace("\\", "\\\\")
//                .replace("\"", "\\\"")
//                .replace("\n", "\\n")
//                .replace("\r", "\\r");
//    }
//}
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/MarkAttendance")
public class MarkAttendance_Backend extends HttpServlet {

    // ── How many minutes BEFORE the scheduled time the student may join ──
    private static final int EARLY_MINUTES = 2;

    // ── How many minutes AFTER the scheduled time the student may still join ──
    private static final int GRACE_MINUTES = 5;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        /* ── 1. Session / email guard ─────────────────────────────────── */
        if (session == null || session.getAttribute("EMAIL") == null) {
            out.print("{\"success\":false,\"message\":\"Session expired. Please log in again.\"}");
            return;
        }

        String email = (String) session.getAttribute("EMAIL");

        /* ── 2. Load user from DB ─────────────────────────────────────── */
        Model.Service service = new Model.Service();
        Model.Signin_fetch user = service.fetchUserForDashboard(email);

        if (user == null) {
            out.print("{\"success\":false,\"message\":\"User not found.\"}");
            return;
        }

        String rawClassTime = user.getClassTime(); // e.g. "14:30" or "14:30:00"
        if (rawClassTime == null || rawClassTime.length() < 5) {
            out.print("{\"success\":false,\"message\":\"No class time configured for your account.\"}");
            return;
        }

        // Normalize to "HH:MM"
        String classTime = rawClassTime.substring(0, 5);

        /* ── 3. Server-side time validation ───────────────────────────── */
        java.time.LocalTime now = java.time.LocalTime.now();
        java.time.LocalTime scheduled;

        try {
            String[] parts = classTime.split(":");
            scheduled = java.time.LocalTime.of(
                    Integer.parseInt(parts[0]),
                    Integer.parseInt(parts[1])
            );
        } catch (Exception e) {
            out.print("{\"success\":false,\"message\":\"Invalid class time format in database.\"}");
            return;
        }

        long diffSeconds = java.time.Duration.between(scheduled, now).getSeconds();

        boolean tooEarly = diffSeconds < -(EARLY_MINUTES * 60L);
        boolean tooLate  = diffSeconds > (GRACE_MINUTES * 60L);

        if (tooEarly) {
            long waitSec = -(diffSeconds) - (EARLY_MINUTES * 60L);
            long waitMin = waitSec / 60;
            long waitS   = waitSec % 60;

            out.print("{\"success\":false,\"message\":\"Class hasn't started yet. Please wait "
                    + waitMin + "m " + waitS + "s.\"}");
            return;
        }

        if (tooLate) {
            out.print("{\"success\":false,\"message\":\"The join window has closed. Class started at "
                    + classTime + " and the window was " + GRACE_MINUTES + " minutes.\"}");
            return;
        }

        /* ── 4. Record attendance in DB (FIXED) ───────────────────────── */
        boolean recorded = service.markAttendance(email); // ✅ FIXED HERE

        if (recorded) {
            String gLink = (user.getG_link() != null && !user.getG_link().isEmpty())
                    ? user.getG_link()
                    : "#";

            out.print("{\"success\":true,"
                    + "\"message\":\"Attendance marked! Joining class…\","
                    + "\"link\":\"" + escapeJson(gLink) + "\"}");
        } else {
            out.print("{\"success\":false,"
                    + "\"message\":\"Attendance already recorded or a database error occurred.\"}");
        }
    }

    /* ── JSON escape helper ─────────────────────────────────────────── */
    private String escapeJson(String s) {
        return s.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }
}