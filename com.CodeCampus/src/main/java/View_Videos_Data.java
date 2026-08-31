//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.Vector;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//import Model.Signin_fetch;
//
//@WebServlet("/View_Videos_Data")
//public class View_Videos_Data extends HttpServlet {
//
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        Model.Service n = new Model.Service();
//
//        HttpSession session = request.getSession(false);
//
//        Signin_fetch user = null;
//        if (session != null) {
//            String email = (String) session.getAttribute("EMAIL");
//            if (email != null && !email.isEmpty()) {
//                user = n.fetchUserForDashboard(email);
//            }
//        }
//
//        Vector<Model.DataVideo> allVideos = n.fetchVideos();
//
//        // ── Course-based video filtering ─────────────────────────────────────
//        // Get user's enrolled course name and filter videos whose title contains it
//        String userCourse = (user != null && user.getCourse() != null) ? user.getCourse().trim() : "";
//
//        Vector<Model.DataVideo> list = new Vector<>();
//        if (allVideos != null) {
//            for (Model.DataVideo v : allVideos) {
//                if (userCourse.isEmpty()) {
//                    // No course set → show all videos
//                    list.add(v);
//                } else {
//                    // Strict match: video title must exactly equal the user's course name (case-insensitive)
//                    String vTitle = v.getTitle() != null ? v.getTitle().trim().toLowerCase() : "";
//                    String cLower = userCourse.toLowerCase();
//                    if (vTitle.equals(cLower)) {
//                        list.add(v);
//                    }
//                }
//            }
//            // NO fallback — if no videos match, list stays empty and we show "No videos uploaded"
//        }
//
//        response.setContentType("text/html;charset=UTF-8");
//        PrintWriter out = response.getWriter();
//
//        // ── Base64 profile photo ────────────────────────────────────────────
//        String base64Photo = "";
//        if (user != null && user.getPhotoImage() != null) {
//            byte[] imgBytes = user.getPhotoImage();
//            base64Photo = java.util.Base64.getEncoder().encodeToString(imgBytes);
//        }
//
//        // ── Convert DB time (12hr OR 24hr) → always 24-hour "HH:MM" ───────
//        String rawTime = (user != null && user.getClassTime() != null)
//                         ? user.getClassTime().trim()
//                         : "00:00";
//
//        System.out.println("DEBUG rawTime from DB = [" + rawTime + "]");
//
//        String classTime = "00:00";
//        try {
//            java.text.SimpleDateFormat sdf12 = new java.text.SimpleDateFormat("hh:mm a");
//            java.text.SimpleDateFormat sdf24 = new java.text.SimpleDateFormat("HH:mm");
//            sdf12.setLenient(false);
//            java.util.Date parsedTime = sdf12.parse(rawTime.toUpperCase());
//            classTime = sdf24.format(parsedTime);
//            System.out.println("DEBUG classTime (12hr→24hr converted) = " + classTime);
//        } catch (Exception e1) {
//            try {
//                String slice = rawTime.length() >= 5 ? rawTime.substring(0, 5) : rawTime;
//                java.text.SimpleDateFormat sdf24check = new java.text.SimpleDateFormat("HH:mm");
//                sdf24check.setLenient(false);
//                sdf24check.parse(slice);
//                classTime = slice;
//                System.out.println("DEBUG classTime (already 24hr) = " + classTime);
//            } catch (Exception e2) {
//                classTime = "00:00";
//                System.out.println("⚠️ Could not parse classTime: [" + rawTime + "] – defaulting to 00:00");
//            }
//        }
//
//        System.out.println("DEBUG classTime sent to JS = [" + classTime + "]");
//
//        // ── gLink ───────────────────────────────────────────────────────────
//        String gLinkRaw = (user != null && user.getG_link() != null) ? user.getG_link() : "#";
//        String gLink    = gLinkRaw.replace("'", "\\'");
//
//        // ── Names ───────────────────────────────────────────────────────────
//        String fullName  = (user != null) ? user.getFullName() : "Guest";
//        String firstName = fullName.split(" ")[0];
//
//        // ── Attendance count ─────────────────────────────────────────────────
//        // fetchUserForDashboard re-queries the DB on every page load, so
//        // getAttendance() always reflects the real current value.
//        // We also cache in session so a momentary DB hiccup never resets the
//        // displayed number to 0 on a plain refresh.
//        int attendanceCount = 0;
//        if (user != null) {
//            try { attendanceCount = user.getAttendance(); } catch (Exception ignored) {}
//        }
//        // Session cross-check — keep the highest known value (never go backwards)
//        if (session != null) {
//            Object sessAtt = session.getAttribute("ATTENDANCE_COUNT");
//            if (sessAtt != null) {
//                try {
//                    int sessCount = Integer.parseInt(sessAtt.toString());
//                    if (sessCount > attendanceCount) attendanceCount = sessCount;
//                } catch (Exception ignored) {}
//            }
//            session.setAttribute("ATTENDANCE_COUNT", attendanceCount);
//        }
//
//        System.out.println("DEBUG attendanceCount (final) = " + attendanceCount);
//
//        // ── Total sessions (for percentage) — assume fixed total or fetch ───
//        int totalSessions = 30; // Change this to fetch from DB if available
//
//        System.out.println("DEBUG fullName      = " + fullName);
//        System.out.println("DEBUG gLink         = " + gLink);
//        System.out.println("DEBUG attendance    = " + attendanceCount);
//        System.out.println("DEBUG userCourse    = " + userCourse);
//        System.out.println("DEBUG photo         = " + (base64Photo.isEmpty() ? "EMPTY" : base64Photo.length() + " chars"));
//
//        /* ================================================================
//           HTML START
//        ================================================================ */
//        out.println("<!DOCTYPE html>");
//        out.println("<html lang='en'><head><meta charset='UTF-8'>");
//        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
//        out.println("<title>CodeCampus – Dashboard</title>");
//        out.println("<link href='https://fonts.googleapis.com/css2?family=Syne:wght@400;600;700;800&family=DM+Sans:wght@300;400;500&display=swap' rel='stylesheet'>");
//        out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css'>");
//
//        /* ================================================================
//           CSS
//        ================================================================ */
//        out.println("<style>");
//        out.println("*{margin:0;padding:0;box-sizing:border-box;}");
//        out.println(":root{");
//        out.println("  --bg:#0c0f1a;");
//        out.println("  --panel:#131726;");
//        out.println("  --card:#1a1f35;");
//        out.println("  --border:#252c44;");
//        out.println("  --accent:#4f8ef7;");
//        out.println("  --accent2:#7c3aed;");
//        out.println("  --green:#22c55e;");
//        out.println("  --red:#ef4444;");
//        out.println("  --orange:#f97316;");
//        out.println("  --text:#e2e8f0;");
//        out.println("  --muted:#64748b;");
//        out.println("  --font-head:'Syne',sans-serif;");
//        out.println("  --font-body:'DM Sans',sans-serif;");
//        out.println("}");
//        out.println("body{background:var(--bg);color:var(--text);font-family:var(--font-body);min-height:100vh;display:flex;flex-direction:column;overflow-x:hidden;}");
//        out.println("body::before{content:'';position:fixed;inset:0;background-image:url(\"data:image/svg+xml,%3Csvg viewBox='0 0 512 512' xmlns='http://www.w3.org/2000/svg'%3E%3Cfilter id='n'%3E%3CfeTurbulence type='fractalNoise' baseFrequency='0.9' numOctaves='4' stitchTiles='stitch'/%3E%3C/filter%3E%3Crect width='100%25' height='100%25' filter='url(%23n)' opacity='0.04'/%3E%3C/svg%3E\");pointer-events:none;z-index:0;opacity:.5;}");
//
//        // Header
//        out.println("header{position:sticky;top:0;z-index:100;display:flex;align-items:center;justify-content:space-between;padding:0 32px;height:68px;background:rgba(13,16,30,0.85);backdrop-filter:blur(20px);border-bottom:1px solid var(--border);}");
//        out.println(".logo{font-family:var(--font-head);font-size:22px;font-weight:800;background:linear-gradient(90deg,var(--accent),var(--accent2));-webkit-background-clip:text;-webkit-text-fill-color:transparent;}");
//        out.println(".logo span{opacity:.5;font-weight:400;}");
//        out.println(".header-right{display:flex;align-items:center;gap:20px;}");
//        out.println(".live-clock{font-family:var(--font-head);font-size:13px;color:var(--muted);letter-spacing:.05em;}");
//        out.println(".avatar-wrap{display:flex;align-items:center;gap:12px;}");
//        out.println(".avatar-wrap .name{font-size:14px;font-weight:500;color:var(--text);}");
//        out.println(".avatar-wrap .role{font-size:11px;color:var(--muted);}");
//        out.println(".avatar{width:42px;height:42px;border-radius:50%;border:2px solid var(--accent);object-fit:cover;}");
//        out.println(".avatar-placeholder{width:42px;height:42px;border-radius:50%;border:2px solid var(--accent);background:linear-gradient(135deg,var(--accent),var(--accent2));display:flex;align-items:center;justify-content:center;font-family:var(--font-head);font-weight:700;font-size:16px;color:#fff;}");
//
//        // Layout
//        out.println(".layout{display:flex;flex:1;gap:0;min-height:calc(100vh - 68px);}");
//        out.println(".sidebar{width:300px;min-width:300px;background:var(--panel);border-right:1px solid var(--border);padding:28px 20px;display:flex;flex-direction:column;gap:28px;}");
//        out.println(".sidebar-section-title{font-family:var(--font-head);font-size:10px;font-weight:700;letter-spacing:.15em;color:var(--muted);text-transform:uppercase;margin-bottom:12px;}");
//
//        // User card
//        out.println(".user-card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:20px;text-align:center;}");
//        out.println(".user-card .big-avatar{width:72px;height:72px;border-radius:50%;border:3px solid var(--accent);object-fit:cover;margin:0 auto 12px;}");
//        out.println(".user-card .big-placeholder{width:72px;height:72px;border-radius:50%;border:3px solid var(--accent);background:linear-gradient(135deg,var(--accent),var(--accent2));display:flex;align-items:center;justify-content:center;font-family:var(--font-head);font-weight:800;font-size:26px;color:#fff;margin:0 auto 12px;}");
//        out.println(".user-card .uc-name{font-family:var(--font-head);font-weight:700;font-size:16px;margin-bottom:4px;}");
//        out.println(".user-card .uc-badge{display:inline-block;font-size:11px;padding:3px 10px;border-radius:20px;background:rgba(79,142,247,.15);color:var(--accent);border:1px solid rgba(79,142,247,.3);}");
//
//        // Attendance stats inside user card
//        out.println(".attendance-stats{margin-top:14px;display:flex;gap:8px;justify-content:center;}");
//        out.println(".att-pill{display:flex;flex-direction:column;align-items:center;background:rgba(255,255,255,.04);border:1px solid var(--border);border-radius:10px;padding:8px 14px;flex:1;}");
//        out.println(".att-pill .ap-val{font-family:var(--font-head);font-size:18px;font-weight:800;color:var(--green);}");
//        out.println(".att-pill .ap-lbl{font-size:10px;color:var(--muted);margin-top:2px;}");
//        out.println(".att-pill.total .ap-val{color:var(--accent);}");
//
//        // Attendance progress bar
//        out.println(".att-progress-wrap{margin-top:12px;}");
//        out.println(".att-progress-label{display:flex;justify-content:space-between;font-size:11px;color:var(--muted);margin-bottom:5px;}");
//        out.println(".att-progress-bar{height:6px;background:var(--border);border-radius:10px;overflow:hidden;}");
//        out.println(".att-progress-fill{height:100%;background:linear-gradient(90deg,var(--green),var(--accent));border-radius:10px;transition:width 1s ease;}");
//
//        // Course badge
//        out.println(".course-badge{margin-top:10px;display:inline-flex;align-items:center;gap:6px;font-size:11px;padding:4px 12px;border-radius:20px;background:rgba(124,58,237,.12);color:#a78bfa;border:1px solid rgba(124,58,237,.3);}");
//
//        // Class card
//        out.println(".class-card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:20px;}");
//        out.println(".class-card .class-label{font-size:12px;color:var(--muted);margin-bottom:8px;display:flex;align-items:center;gap:6px;}");
//        out.println(".class-card .class-time{font-family:var(--font-head);font-size:28px;font-weight:800;letter-spacing:.05em;margin-bottom:16px;}");
//        out.println(".class-card .status-row{display:flex;align-items:center;gap:8px;font-size:12px;margin-bottom:18px;}");
//        out.println(".dot{width:8px;height:8px;border-radius:50%;}");
//        out.println(".dot-green{background:var(--green);box-shadow:0 0 8px var(--green);}");
//        out.println(".dot-orange{background:var(--orange);box-shadow:0 0 8px var(--orange);}");
//        out.println(".dot-red{background:var(--red);}");
//        out.println(".dot-gray{background:var(--muted);}");
//
//        // ── NEW: Late window indicator ───────────────────────────────────
//        out.println(".late-notice{display:none;margin-top:10px;font-size:11px;color:var(--orange);background:rgba(249,115,22,.1);border:1px solid rgba(249,115,22,.25);border-radius:8px;padding:7px 10px;text-align:center;}");
//
//        // Join button
//        out.println(".join-btn{width:100%;padding:14px;border:none;border-radius:12px;font-family:var(--font-head);font-size:15px;font-weight:700;cursor:pointer;letter-spacing:.03em;transition:all .3s;display:flex;align-items:center;justify-content:center;gap:10px;}");
//        out.println(".join-btn.active{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;box-shadow:0 8px 30px rgba(79,142,247,.4);}");
//        out.println(".join-btn.late-join{background:linear-gradient(135deg,var(--orange),#ef4444);color:#fff;box-shadow:0 8px 30px rgba(249,115,22,.35);}");
//        out.println(".join-btn.waiting{background:var(--border);color:var(--muted);cursor:default;}");
//        out.println(".join-btn.closed{background:var(--border);color:var(--muted);cursor:not-allowed;opacity:.6;}");
//        out.println(".join-btn.done{background:rgba(34,197,94,.15);color:var(--green);border:1px solid rgba(34,197,94,.3);cursor:default;}");
//        out.println(".join-btn.active:hover{transform:translateY(-2px);box-shadow:0 12px 40px rgba(79,142,247,.55);}");
//        out.println(".join-btn.late-join:hover{transform:translateY(-2px);box-shadow:0 12px 40px rgba(249,115,22,.5);}");
//
//        // Rejoin button
//        out.println(".rejoin-btn{width:100%;padding:10px;border:1px solid var(--accent);border-radius:10px;font-family:var(--font-head);font-size:13px;font-weight:600;cursor:pointer;color:var(--accent);background:rgba(79,142,247,.08);margin-top:8px;transition:.2s;display:none;}");
//        out.println(".rejoin-btn:hover{background:rgba(79,142,247,.18);}");
//
//        // Animations
//        out.println("@keyframes shake{0%,100%{transform:translateX(0);}25%{transform:translateX(-5px);}75%{transform:translateX(5px);}}");
//        out.println("@keyframes pulse-glow{0%,100%{box-shadow:0 8px 30px rgba(79,142,247,.4);}50%{box-shadow:0 8px 50px rgba(79,142,247,.8),0 0 80px rgba(124,58,237,.3);}}");
//        out.println("@keyframes pulse-orange{0%,100%{box-shadow:0 8px 30px rgba(249,115,22,.35);}50%{box-shadow:0 8px 50px rgba(249,115,22,.7);}}");
//        out.println(".shake{animation:shake 0.6s ease-in-out infinite, pulse-glow 1.5s ease-in-out infinite !important;}");
//        out.println(".shake-orange{animation:shake 0.6s ease-in-out infinite, pulse-orange 1.5s ease-in-out infinite !important;}");
//
//        out.println(".countdown{font-size:12px;color:var(--muted);text-align:center;margin-top:10px;min-height:18px;}");
//
//        // Nav
//        out.println(".nav-link{display:flex;align-items:center;gap:12px;padding:11px 14px;border-radius:10px;color:var(--muted);font-size:14px;text-decoration:none;transition:.2s;}");
//        out.println(".nav-link:hover,.nav-link.active{background:rgba(79,142,247,.1);color:var(--accent);}");
//        out.println(".nav-link i{width:18px;text-align:center;}");
//
//        // Content
//        out.println(".content{flex:1;padding:32px;overflow-y:auto;}");
//        out.println(".page-title{font-family:var(--font-head);font-size:26px;font-weight:800;margin-bottom:6px;}");
//        out.println(".page-sub{color:var(--muted);font-size:14px;margin-bottom:28px;}");
//        out.println(".stats-row{display:grid;grid-template-columns:repeat(4,1fr);gap:16px;margin-bottom:32px;}");
//        out.println(".stat-card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:20px;display:flex;align-items:center;gap:16px;}");
//        out.println(".stat-icon{width:46px;height:46px;border-radius:12px;display:flex;align-items:center;justify-content:center;font-size:20px;}");
//        out.println(".stat-icon.blue{background:rgba(79,142,247,.15);color:var(--accent);}");
//        out.println(".stat-icon.purple{background:rgba(124,58,237,.15);color:#a78bfa;}");
//        out.println(".stat-icon.green{background:rgba(34,197,94,.15);color:var(--green);}");
//        out.println(".stat-icon.orange{background:rgba(249,115,22,.15);color:var(--orange);}");
//        out.println(".stat-val{font-family:var(--font-head);font-size:22px;font-weight:800;}");
//        out.println(".stat-lbl{font-size:12px;color:var(--muted);}");
//        out.println(".section-header{display:flex;align-items:center;justify-content:space-between;margin-bottom:18px;}");
//        out.println(".section-title{font-family:var(--font-head);font-size:18px;font-weight:700;}");
//
//        // Course filter label
//        out.println(".course-filter-badge{font-size:12px;color:#a78bfa;background:rgba(124,58,237,.1);border:1px solid rgba(124,58,237,.25);border-radius:20px;padding:4px 12px;}");
//
//        out.println(".video-grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(340px,1fr));gap:20px;}");
//        out.println(".video-card{background:var(--card);border:1px solid var(--border);border-radius:16px;overflow:hidden;transition:.3s;}");
//        out.println(".video-card:hover{transform:translateY(-4px);border-color:var(--accent);box-shadow:0 16px 48px rgba(79,142,247,.15);}");
//        out.println(".video-thumb{position:relative;}");
//        out.println("video{width:100%;display:block;aspect-ratio:16/9;background:#000;}");
//        out.println(".video-info{padding:16px 18px 18px;}");
//        out.println(".video-title{font-family:var(--font-head);font-size:15px;font-weight:700;margin-bottom:6px;}");
//        out.println(".video-desc{font-size:13px;color:var(--muted);line-height:1.5;}");
//        out.println(".video-footer{display:flex;align-items:center;gap:8px;margin-top:12px;}");
//        out.println(".tag{font-size:11px;padding:3px 10px;border-radius:20px;background:rgba(79,142,247,.12);color:var(--accent);border:1px solid rgba(79,142,247,.2);}");
//        out.println(".tag.course{background:rgba(124,58,237,.12);color:#a78bfa;border-color:rgba(124,58,237,.2);}");
//
//        // Toast
//        out.println(".toast{position:fixed;bottom:28px;right:28px;z-index:999;padding:16px 22px;border-radius:14px;font-size:14px;font-weight:500;display:none;align-items:center;gap:12px;backdrop-filter:blur(20px);border:1px solid;animation:slideUp .4s ease;}");
//        out.println("@keyframes slideUp{from{transform:translateY(30px);opacity:0;}to{transform:translateY(0);opacity:1;}}");
//        out.println(".toast.success{background:rgba(34,197,94,.15);border-color:rgba(34,197,94,.4);color:#4ade80;}");
//        out.println(".toast.warning{background:rgba(249,115,22,.15);border-color:rgba(249,115,22,.4);color:#fb923c;}");
//        out.println(".toast.danger{background:rgba(239,68,68,.15);border-color:rgba(239,68,68,.4);color:#f87171;}");
//        out.println(".toast.info{background:rgba(79,142,247,.15);border-color:rgba(79,142,247,.4);color:#93c5fd;}");
//
//        // Modal
//        out.println(".modal-overlay{position:fixed;inset:0;background:rgba(0,0,0,.7);backdrop-filter:blur(8px);z-index:200;display:none;align-items:center;justify-content:center;}");
//        out.println(".modal{background:var(--panel);border:1px solid var(--border);border-radius:20px;padding:36px;max-width:420px;width:90%;text-align:center;}");
//        out.println(".modal-icon{width:64px;height:64px;border-radius:50%;margin:0 auto 20px;display:flex;align-items:center;justify-content:center;font-size:28px;}");
//        out.println(".modal-icon.live{background:rgba(34,197,94,.15);color:var(--green);}");
//        out.println(".modal-icon.late{background:rgba(249,115,22,.15);color:var(--orange);}");
//        out.println(".modal-icon.closed{background:rgba(100,116,139,.15);color:var(--muted);}");
//        out.println(".modal h2{font-family:var(--font-head);font-size:22px;font-weight:800;margin-bottom:10px;}");
//        out.println(".modal p{color:var(--muted);font-size:14px;line-height:1.6;margin-bottom:24px;}");
//        out.println(".modal-btn{padding:13px 28px;border-radius:10px;border:none;font-family:var(--font-head);font-size:14px;font-weight:700;cursor:pointer;transition:.2s;}");
//        out.println(".modal-btn.go{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;margin-right:10px;}");
//        out.println(".modal-btn.go:hover{opacity:.85;}");
//        out.println(".modal-btn.dismiss{background:var(--border);color:var(--muted);}");
//        out.println(".modal-btn.dismiss:hover{color:var(--text);}");
//
//        // Spinner overlay
//        out.println(".spinner-overlay{position:fixed;inset:0;background:rgba(0,0,0,.6);z-index:300;display:none;align-items:center;justify-content:center;flex-direction:column;gap:16px;}");
//        out.println(".spinner{width:48px;height:48px;border:4px solid var(--border);border-top-color:var(--accent);border-radius:50%;animation:spin .8s linear infinite;}");
//        out.println("@keyframes spin{to{transform:rotate(360deg);}}");
//        out.println(".spinner-overlay p{color:var(--text);font-family:var(--font-head);font-size:14px;}");
//
//        out.println(".time-debug{font-size:10px;color:var(--muted);text-align:center;margin-top:6px;opacity:.6;}");
//
//        out.println("</style></head><body>");
//
//        /* ================================================================
//           HEADER
//        ================================================================ */
//        out.println("<header>");
//        out.println("<div class='logo'>Code<span>Campus</span></div>");
//        out.println("<div class='header-right'>");
//        out.println("<div class='live-clock' id='liveClock'></div>");
//        out.println("<div class='avatar-wrap'>");
//        out.println("<div><div class='name'>" + fullName + "</div><div class='role'>Student</div></div>");
//        if (!base64Photo.isEmpty()) {
//            out.println("<img class='avatar' src='data:image/jpeg;base64," + base64Photo + "' alt='avatar'>");
//        } else {
//            String initials = fullName.length() >= 1 ? fullName.substring(0, 1).toUpperCase() : "U";
//            out.println("<div class='avatar-placeholder'>" + initials + "</div>");
//        }
//        out.println("</div></div></header>");
//
//        /* ================================================================
//           LAYOUT
//        ================================================================ */
//        out.println("<div class='layout'>");
//
//        /* ── SIDEBAR ──────────────────────────────────────────────────── */
//        out.println("<aside class='sidebar'>");
//
//        // User card with attendance stats
//        out.println("<div class='user-card'>");
//        if (!base64Photo.isEmpty()) {
//            out.println("<img class='big-avatar' src='data:image/jpeg;base64," + base64Photo + "' alt='profile'>");
//        } else {
//            String initials = fullName.length() >= 1 ? fullName.substring(0, 1).toUpperCase() : "U";
//            out.println("<div class='big-placeholder'>" + initials + "</div>");
//        }
//        out.println("<div class='uc-name'>" + fullName + "</div>");
//        out.println("<div class='uc-badge'><i class='fa fa-graduation-cap' style='margin-right:5px;'></i>Active Student</div>");
//
//        // Course badge
//        if (!userCourse.isEmpty()) {
//            out.println("<div class='course-badge'><i class='fa fa-book'></i>" + userCourse + "</div>");
//        }
//
//        // Attendance stats — attended / total / percentage
//        int attPct = totalSessions > 0 ? Math.round((float) attendanceCount / totalSessions * 100) : 0;
//        out.println("<div class='attendance-stats'>");
//        out.println("  <div class='att-pill'>");
//        out.println("    <div class='ap-val' id='attendanceLive'>" + attendanceCount + "</div>");
//        out.println("    <div class='ap-lbl'>Attended</div>");
//        out.println("  </div>");
//        out.println("  <div class='att-pill total'>");
//        out.println("    <div class='ap-val'>" + totalSessions + "</div>");
//        out.println("    <div class='ap-lbl'>Total</div>");
//        out.println("  </div>");
//        out.println("  <div class='att-pill'>");
//        out.println("    <div class='ap-val' id='attPctLive' style='color:var(--orange);'>" + attPct + "%</div>");
//        out.println("    <div class='ap-lbl'>Rate</div>");
//        out.println("  </div>");
//        out.println("</div>");
//
//        // Progress bar
//        out.println("<div class='att-progress-wrap'>");
//        out.println("  <div class='att-progress-label'><span>Attendance</span><span id='attPctLabel'>" + attPct + "%</span></div>");
//        out.println("  <div class='att-progress-bar'><div class='att-progress-fill' id='attProgressFill' style='width:" + attPct + "%'></div></div>");
//        out.println("</div>");
//        out.println("</div>"); // user-card
//
//        // Class card
//        out.println("<div>");
//        out.println("<div class='sidebar-section-title'><i class='fa fa-video' style='margin-right:6px;'></i>Online Class</div>");
//        out.println("<div class='class-card'>");
//        out.println("<div class='class-label'><i class='fa fa-clock'></i>Scheduled Time</div>");
//        out.println("<div class='class-time'>" + classTime + "</div>");
//        out.println("<div class='time-debug'>DB value: " + rawTime + "</div>");
//        out.println("<div class='status-row'><div class='dot dot-gray' id='statusDot'></div><span id='statusText' style='color:var(--muted);'>Checking schedule…</span></div>");
//
//        // ── Late window notice (shown when in late window) ──────────────
//        out.println("<div class='late-notice' id='lateNotice'>");
//        out.println("  <i class='fa fa-clock-rotate-left'></i> Late join window — attendance will still be marked");
//        out.println("</div>");
//
//        out.println("<button id='joinBtn' class='join-btn waiting' onclick='joinClass()'>");
//        out.println("<i class='fa fa-clock' id='btnIcon'></i><span id='btnLabel'>Loading…</span>");
//        out.println("</button>");
//
//        // ── Rejoin button (shown after first join, while window still open) ──
//        out.println("<button id='rejoinBtn' class='rejoin-btn' onclick='rejoinClass()'>");
//        out.println("<i class='fa fa-rotate-right'></i> Rejoin Class");
//        out.println("</button>");
//
//        out.println("<div class='countdown' id='countdown'></div>");
//        out.println("</div></div>");
//
//        // Nav links
//        out.println("<div>");
//        out.println("<div class='sidebar-section-title'>Navigation</div>");
//        out.println("<a class='nav-link active' href='#'><i class='fa fa-house'></i>Dashboard</a>");
//        out.println("<a class='nav-link' href='#'><i class='fa fa-film'></i>My Videos</a>");
//        out.println("<a class='nav-link' href='#'><i class='fa fa-chart-bar'></i>Progress</a>");
//        out.println("<a class='nav-link' href='#'><i class='fa fa-gear'></i>Settings</a>");
//        out.println("</div>");
//        out.println("</aside>");
//
//        /* ── CONTENT ──────────────────────────────────────────────────── */
//        out.println("<main class='content'>");
//        out.println("<div class='page-title'>Welcome back, " + firstName + " 👋</div>");
//        out.println("<div class='page-sub'>Here's what's happening in your learning journey today.</div>");
//
//        // Stats row
//        int videoCount = (list != null) ? list.size() : 0;
//        out.println("<div class='stats-row'>");
//        out.println("<div class='stat-card'><div class='stat-icon blue'><i class='fa fa-film'></i></div><div><div class='stat-val'>" + videoCount + "</div><div class='stat-lbl'>Videos Available</div></div></div>");
//        out.println("<div class='stat-card'><div class='stat-icon purple'><i class='fa fa-star'></i></div><div><div class='stat-val'>12</div><div class='stat-lbl'>Lessons Completed</div></div></div>");
//        out.println("<div class='stat-card'><div class='stat-icon green'><i class='fa fa-trophy'></i></div><div><div class='stat-val'>87%</div><div class='stat-lbl'>Course Progress</div></div></div>");
//        // Attendance stat card shows attended / total
//        out.println("<div class='stat-card'><div class='stat-icon orange'><i class='fa fa-calendar-check'></i></div><div><div class='stat-val'><span id='attendanceStat'>" + attendanceCount + "</span><span style='font-size:14px;color:var(--muted);font-family:var(--font-body);'>/" + totalSessions + "</span></div><div class='stat-lbl'>Classes Attended</div></div></div>");
//        out.println("</div>");
//
//        // Video section header — shows course filter label if active
//        out.println("<div class='section-header'>");
//        out.println("<div class='section-title'><i class='fa fa-play-circle' style='color:var(--accent);margin-right:10px;'></i>Course Videos</div>");
//        if (!userCourse.isEmpty()) {
//            out.println("<span class='course-filter-badge'><i class='fa fa-filter' style='margin-right:5px;'></i>" + userCourse + "</span>");
//        }
//        out.println("</div>");
//
//        out.println("<div class='video-grid'>");
//        if (list != null && !list.isEmpty()) {
//            int idx = 0;
//            for (Model.DataVideo v : list) {
//                idx++;
//                out.println("<div class='video-card'>");
//                out.println("<div class='video-thumb'>");
//                out.println("<video controls preload='metadata'>");
//                out.println("<source src='StreamVideo?title=" + v.getTitle() + "' type='video/mp4'>");
//                out.println("Your browser does not support the video tag.");
//                out.println("</video></div>");
//                out.println("<div class='video-info'>");
//                out.println("<div class='video-title'>" + v.getTitle() + "</div>");
//                out.println("<div class='video-desc'>" + v.getDescription() + "</div>");
//                out.println("<div class='video-footer'>");
//                out.println("<span class='tag'><i class='fa fa-play' style='margin-right:4px;font-size:10px;'></i>Lesson " + idx + "</span>");
//                if (!userCourse.isEmpty()) {
//                    out.println("<span class='tag course'><i class='fa fa-book' style='margin-right:4px;font-size:10px;'></i>" + userCourse + "</span>");
//                }
//                out.println("</div></div></div>");
//            }
//        } else {
//            // ── Empty state: no videos uploaded for this course ──────────────
//            String courseLabel = userCourse.isEmpty() ? "your course" : userCourse;
//            out.println("<div style='grid-column:1/-1;display:flex;flex-direction:column;align-items:center;justify-content:center;padding:70px 20px;text-align:center;'>");
//            out.println("  <div style='width:88px;height:88px;border-radius:22px;background:rgba(79,142,247,.07);border:1px solid var(--border);display:flex;align-items:center;justify-content:center;margin-bottom:22px;'>");
//            out.println("    <i class='fa fa-film' style='font-size:34px;color:var(--muted);opacity:.6;'></i>");
//            out.println("  </div>");
//            out.println("  <div style='font-family:var(--font-head);font-size:20px;font-weight:800;margin-bottom:10px;color:var(--text);'>No Videos Uploaded Yet</div>");
//            out.println("  <div style='color:var(--muted);font-size:14px;line-height:1.7;max-width:380px;'>No videos have been uploaded for <span style=\"color:var(--accent);font-weight:600;\">" + courseLabel + "</span> yet.<br>Check back later — your instructor will upload content soon.</div>");
//            out.println("  <div style='margin-top:20px;font-size:12px;color:var(--muted);background:rgba(255,255,255,.03);border:1px solid var(--border);border-radius:10px;padding:10px 18px;display:inline-flex;align-items:center;gap:8px;'>");
//            out.println("    <i class='fa fa-circle-info' style='color:var(--accent);'></i> Videos are filtered to match your enrolled course");
//            out.println("  </div>");
//            out.println("</div>");
//        }
//        out.println("</div>"); // video-grid
//        out.println("</main>");
//        out.println("</div>"); // layout
//
//        /* ================================================================
//           TOAST
//        ================================================================ */
//        out.println("<div class='toast' id='toast'><i class='fa' id='toastIcon'></i><span id='toastMsg'></span></div>");
//
//        /* ================================================================
//           MODAL
//        ================================================================ */
//        out.println("<div class='modal-overlay' id='modalOverlay'>");
//        out.println("<div class='modal'>");
//        out.println("<div class='modal-icon' id='modalIcon'></div>");
//        out.println("<h2 id='modalTitle'></h2>");
//        out.println("<p id='modalBody'></p>");
//        out.println("<button class='modal-btn go' id='modalGo' onclick='confirmJoin()'>Join Now</button>");
//        out.println("<button class='modal-btn dismiss' onclick='closeModal()'>Dismiss</button>");
//        out.println("</div></div>");
//
//        /* Spinner overlay */
//        out.println("<div class='spinner-overlay' id='spinnerOverlay'>");
//        out.println("<div class='spinner'></div>");
//        out.println("<p>Marking attendance…</p>");
//        out.println("</div>");
//
//        /* ================================================================
//           JAVASCRIPT — fixed version
//           1. CLASS_TIME is always HH:MM 24-hr (converted in Java above)
//           2. Timing uses diffSeconds only — no floating point diffMin bugs
//           3. GRACE = 25 minutes after class start
//           4. attendanceMarked persists in sessionStorage so refresh keeps state
//           5. Attendance count read from server response (data.totalAttendance)
//              so refresh always shows correct DB value
//        ================================================================ */
//        out.println("<script>");
//
//        // Inject server-side values
//        out.println("const CLASS_TIME     = '" + classTime + "';  // HH:MM 24-hr");
//        out.println("const TOTAL_SESSIONS = " + totalSessions + ";");
//        out.println("const EARLY_SEC      = 2  * 60;  // 2 min early open");
//        out.println("const GRACE_SEC      = 25 * 60;  // 25 min late window");
//        out.println("const G_LINK         = '" + gLink + "';");
//        // Server-loaded attendance — used as initial value, never goes below this on refresh
//        out.println("const SERVER_ATTENDANCE = " + attendanceCount + ";");
//
//        // Persist attendanceMarked across refreshes using sessionStorage
//        // (cleared automatically when browser tab/window closes)
//        out.println("let attendanceMarked = sessionStorage.getItem('attMarked_' + CLASS_TIME) === '1';");
//        out.println("let modalShownLive   = false;");
//        out.println("let modalShownLate   = false;");
//        out.println("let windowPhase      = 'before'; // 'before' | 'live' | 'late' | 'closed'");
//
//        /* ── Live clock ─────────────────────────────────────────────── */
//        out.println("function updateClock(){");
//        out.println("  const d=new Date();");
//        out.println("  document.getElementById('liveClock').textContent=");
//        out.println("    String(d.getHours()).padStart(2,'0')+':'");
//        out.println("    +String(d.getMinutes()).padStart(2,'0')+':'");
//        out.println("    +String(d.getSeconds()).padStart(2,'0');");
//        out.println("}");
//        out.println("setInterval(updateClock,1000); updateClock();");
//
//        /* ── Countdown formatter ─────────────────────────────────────── */
//        out.println("function fmtSec(sec){");
//        out.println("  const a=Math.abs(Math.round(sec));");
//        out.println("  const h=Math.floor(a/3600), m=Math.floor((a%3600)/60), s=a%60;");
//        out.println("  if(h>0) return h+'h '+m+'m';");
//        out.println("  if(m>0) return m+'m '+s+'s';");
//        out.println("  return s+'s';");
//        out.println("}");
//
//        /* ── updateAttendanceUI ─────────────────────────────────────── */
//        out.println("function updateAttendanceUI(count){");
//        out.println("  const c = Math.max(count, SERVER_ATTENDANCE);"); // never go below server value
//        out.println("  const ids = ['attendanceLive','attendanceStat'];");
//        out.println("  ids.forEach(id=>{ const el=document.getElementById(id); if(el) el.textContent=c; });");
//        out.println("  const pct = TOTAL_SESSIONS>0 ? Math.min(100,Math.round(c/TOTAL_SESSIONS*100)) : 0;");
//        out.println("  const pe=document.getElementById('attPctLive'); if(pe) pe.textContent=pct+'%';");
//        out.println("  const pl=document.getElementById('attPctLabel'); if(pl) pl.textContent=pct+'%';");
//        out.println("  const pf=document.getElementById('attProgressFill'); if(pf) pf.style.width=pct+'%';");
//        out.println("}");
//        // Initialize with server value on page load
//        out.println("updateAttendanceUI(SERVER_ATTENDANCE);");
//
//        /* ── getDiffSec — seconds between NOW and class start ───────── */
//        out.println("function getDiffSec(){");
//        out.println("  const now = new Date();");
//        out.println("  const parts = CLASS_TIME.split(':');");
//        out.println("  const ch = parseInt(parts[0],10);");
//        out.println("  const cm = parseInt(parts[1],10);");
//        out.println("  const classMs = new Date(");
//        out.println("    now.getFullYear(), now.getMonth(), now.getDate(),");
//        out.println("    ch, cm, 0, 0");
//        out.println("  ).getTime();");
//        out.println("  return Math.round((now.getTime() - classMs) / 1000);");
//        out.println("}");
//
//        /* ── checkClassTime — called every second ───────────────────── */
//        out.println("function checkClassTime(){");
//        out.println("  const diff = getDiffSec(); // positive = past class time, negative = before");
//        out.println("  const btn        = document.getElementById('joinBtn');");
//        out.println("  const rejoinBtn  = document.getElementById('rejoinBtn');");
//        out.println("  const dot        = document.getElementById('statusDot');");
//        out.println("  const statusText = document.getElementById('statusText');");
//        out.println("  const btnIcon    = document.getElementById('btnIcon');");
//        out.println("  const btnLabel   = document.getElementById('btnLabel');");
//        out.println("  const countdown  = document.getElementById('countdown');");
//        out.println("  const lateNotice = document.getElementById('lateNotice');");
//        out.println("");
//        // ── ZONE 1: BEFORE class opens (more than EARLY_SEC before start) ──
//        out.println("  if(diff < -EARLY_SEC){");
//        out.println("    windowPhase = 'before';");
//        out.println("    lateNotice.style.display='none';");
//        out.println("    rejoinBtn.style.display='none';");
//        out.println("    dot.className='dot dot-gray';");
//        out.println("    statusText.style.color='var(--muted)';");
//        out.println("    statusText.textContent='Class not started yet';");
//        out.println("    btn.className='join-btn waiting';");
//        out.println("    btn.disabled=true;");
//        out.println("    btnIcon.className='fa fa-clock';");
//        // countdown to when the join window opens (EARLY_SEC before class)
//        out.println("    const secsToOpen = (-diff) - EARLY_SEC;");
//        out.println("    btnLabel.textContent = 'Opens in ' + fmtSec(secsToOpen);");
//        out.println("    countdown.textContent = 'Class scheduled at ' + CLASS_TIME;");
//        out.println("    return;");
//        out.println("  }");
//        out.println("");
//        // ── ZONE 2: LIVE window (EARLY_SEC before ... class start = diff 0) ──
//        out.println("  if(diff >= -EARLY_SEC && diff <= 0){");
//        out.println("    windowPhase = 'live';");
//        out.println("    lateNotice.style.display='none';");
//        out.println("    dot.className='dot dot-green';");
//        out.println("    statusText.style.color='var(--green)';");
//        out.println("    statusText.textContent='Class is LIVE now!';");
//        out.println("    countdown.textContent='⏱ Window closes in ' + fmtSec(GRACE_SEC + (-diff));");
//        out.println("    if(attendanceMarked){");
//        out.println("      btn.className='join-btn done'; btn.disabled=true;");
//        out.println("      btnIcon.className='fa fa-circle-check';");
//        out.println("      btnLabel.textContent='Attended ✓';");
//        out.println("      rejoinBtn.style.display='block';");
//        out.println("    } else {");
//        out.println("      btn.className='join-btn active shake'; btn.disabled=false;");
//        out.println("      btnIcon.className='fa fa-video';");
//        out.println("      btnLabel.textContent='Join Class Now';");
//        out.println("      rejoinBtn.style.display='none';");
//        out.println("    }");
//        out.println("    if(!modalShownLive){");
//        out.println("      modalShownLive=true;");
//        out.println("      showModal('live','🟢 Class is Live!','Your class has started. Click Join Now to mark attendance.',true);");
//        out.println("      showToast('success','fa-video','Class is live! Click Join Class Now.');");
//        out.println("    }");
//        out.println("    return;");
//        out.println("  }");
//        out.println("");
//        // ── ZONE 3: LATE window (0 ... GRACE_SEC after class start) ──
//        out.println("  if(diff > 0 && diff <= GRACE_SEC){");
//        out.println("    windowPhase = 'late';");
//        out.println("    lateNotice.style.display='block';");
//        out.println("    dot.className='dot dot-orange';");
//        out.println("    statusText.style.color='var(--orange)';");
//        out.println("    statusText.textContent='Late join window open';");
//        out.println("    const remaining = GRACE_SEC - diff;");
//        out.println("    countdown.textContent='⏱ Late window closes in ' + fmtSec(remaining);");
//        out.println("    if(attendanceMarked){");
//        out.println("      btn.className='join-btn done'; btn.disabled=true;");
//        out.println("      btnIcon.className='fa fa-circle-check';");
//        out.println("      btnLabel.textContent='Attended ✓';");
//        out.println("      rejoinBtn.style.display='block';");
//        out.println("    } else {");
//        out.println("      btn.className='join-btn late-join shake-orange'; btn.disabled=false;");
//        out.println("      btnIcon.className='fa fa-clock-rotate-left';");
//        out.println("      btnLabel.textContent='Join Late — Attendance Counted';");
//        out.println("      rejoinBtn.style.display='none';");
//        out.println("    }");
//        out.println("    if(!modalShownLate){");
//        out.println("      modalShownLate=true;");
//        out.println("      showModal('late','⏰ Late Join Open','Class started '+fmtSec(diff)+' ago. You still have '+fmtSec(remaining)+' to join and mark attendance.',true);");
//        out.println("      showToast('warning','fa-clock-rotate-left','Late window open — attendance will still be counted!');");
//        out.println("    }");
//        out.println("    return;");
//        out.println("  }");
//        out.println("");
//        // ── ZONE 4: CLOSED (after GRACE_SEC) ──
//        out.println("  windowPhase = 'closed';");
//        out.println("  lateNotice.style.display='none';");
//        out.println("  rejoinBtn.style.display='none';");
//        out.println("  if(attendanceMarked){");
//        out.println("    btn.className='join-btn done'; btn.disabled=true;");
//        out.println("    btnIcon.className='fa fa-circle-check';");
//        out.println("    btnLabel.textContent='Attended ✓';");
//        out.println("    dot.className='dot dot-green';");
//        out.println("    statusText.style.color='var(--green)';");
//        out.println("    statusText.textContent='Attendance marked ✓';");
//        out.println("    countdown.textContent='';");
//        out.println("  } else {");
//        out.println("    btn.className='join-btn closed'; btn.disabled=true;");
//        out.println("    btnIcon.className='fa fa-ban';");
//        out.println("    btnLabel.textContent='Session Closed';");
//        out.println("    dot.className='dot dot-red';");
//        out.println("    statusText.style.color='var(--red)';");
//        out.println("    statusText.textContent='Session ended — attendance not marked';");
//        out.println("    countdown.textContent='Watch the recording in the videos section above';");
//        out.println("  }");
//        out.println("}");
//
//        /* ── joinClass — called when Join button clicked ────────────── */
//        out.println("function joinClass(){");
//        out.println("  const btn=document.getElementById('joinBtn');");
//        out.println("  if(btn.disabled || windowPhase==='before' || windowPhase==='closed') return;");
//        out.println("  if(attendanceMarked){ rejoinClass(); return; }");
//        out.println("  const isLate = windowPhase==='late';");
//        out.println("  showModal(");
//        out.println("    isLate?'late':'live',");
//        out.println("    isLate?'⏰ Joining Late':'🟢 Join Class?',");
//        out.println("    isLate");
//        out.println("      ?'You are joining late. Your attendance will still be marked for this class.'");
//        out.println("      :'Click Join Now to mark your attendance and open the class link.',");
//        out.println("    true");
//        out.println("  );");
//        out.println("}");
//
//        /* ── rejoinClass — open link without re-posting attendance ──── */
//        out.println("function rejoinClass(){");
//        out.println("  if(G_LINK && G_LINK!=='#') window.open(G_LINK,'_blank');");
//        out.println("  else showToast('info','fa-link','No class link configured.');");
//        out.println("}");
//
//        /* ── confirmJoin — AJAX POST to MarkAttendance ──────────────── */
//        out.println("function confirmJoin(){");
//        out.println("  closeModal();");
//        out.println("  if(attendanceMarked){ rejoinClass(); return; }");
//        out.println("  if(windowPhase==='before'||windowPhase==='closed'){");
//        out.println("    showToast('danger','fa-ban','Join window is not open.');");
//        out.println("    return;");
//        out.println("  }");
//        out.println("  document.getElementById('spinnerOverlay').style.display='flex';");
//        out.println("  fetch('MarkAttendance',{");
//        out.println("    method:'POST',");
//        out.println("    headers:{'Content-Type':'application/x-www-form-urlencoded'},");
//        out.println("    credentials:'same-origin'");
//        out.println("  })");
//        out.println("  .then(r=>r.json())");
//        out.println("  .then(data=>{");
//        out.println("    document.getElementById('spinnerOverlay').style.display='none';");
//        out.println("    if(data.success || data.alreadyMarked){");
//        out.println("      attendanceMarked=true;");
//        out.println("      sessionStorage.setItem('attMarked_'+CLASS_TIME,'1');");
//        // Use server-returned total if available, otherwise increment current display
//        out.println("      const total = data.totalAttendance");
//        out.println("        ? parseInt(data.totalAttendance)");
//        out.println("        : parseInt(document.getElementById('attendanceLive').textContent||'0')+1;");
//        out.println("      updateAttendanceUI(total);");
//        out.println("      document.getElementById('rejoinBtn').style.display='block';");
//        out.println("      if(data.success){");
//        out.println("        showToast('success','fa-circle-check','Attendance marked! Opening class…');");
//        out.println("      } else {");
//        out.println("        showToast('info','fa-circle-check','Already marked. Opening class…');");
//        out.println("      }");
//        out.println("      if(data.link && data.link!=='#') window.open(data.link,'_blank');");
//        out.println("    } else {");
//        out.println("      showToast('danger','fa-triangle-exclamation', data.message||'Could not mark attendance.');");
//        out.println("    }");
//        out.println("  })");
//        out.println("  .catch(err=>{");
//        out.println("    document.getElementById('spinnerOverlay').style.display='none';");
//        out.println("    showToast('danger','fa-triangle-exclamation','Network error. Please try again.');");
//        out.println("    console.error('MarkAttendance error:',err);");
//        out.println("  });");
//        out.println("}");
//
//        /* ── Toast ──────────────────────────────────────────────────── */
//        out.println("function showToast(type,icon,msg){");
//        out.println("  const t=document.getElementById('toast');");
//        out.println("  document.getElementById('toastIcon').className='fa '+icon;");
//        out.println("  document.getElementById('toastMsg').textContent=msg;");
//        out.println("  t.className='toast '+type;");
//        out.println("  t.style.display='flex';");
//        out.println("  setTimeout(()=>{ t.style.display='none'; },6000);");
//        out.println("}");
//
//        /* ── Modal ──────────────────────────────────────────────────── */
//        out.println("function showModal(type,title,body,showJoin){");
//        out.println("  const icon=document.getElementById('modalIcon');");
//        out.println("  icon.className='modal-icon '+type;");
//        out.println("  const icons={live:'fa-video',late:'fa-clock-rotate-left',closed:'fa-ban'};");
//        out.println("  const icoClass = icons[type] || 'fa-info-circle';");
//        out.println("  icon.innerHTML = '<i class=\"fa ' + icoClass + '\"></i>';");
//        out.println("  document.getElementById('modalTitle').textContent=title;");
//        out.println("  document.getElementById('modalBody').textContent=body;");
//        out.println("  document.getElementById('modalGo').style.display=showJoin?'inline-block':'none';");
//        out.println("  document.getElementById('modalOverlay').style.display='flex';");
//        out.println("}");
//        out.println("function closeModal(){document.getElementById('modalOverlay').style.display='none';}");
//
//        /* ── Start ticker ───────────────────────────────────────────── */
//        out.println("setInterval(checkClassTime,1000);");
//        out.println("checkClassTime();");
//
//        out.println("</script></body></html>");
//    }
//}

//--------------------------------------------------------new---code---------------------------------------------------------------

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import Model.Signin_fetch;

@WebServlet("/View_Videos_Data")
public class View_Videos_Data extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Model.Service n = new Model.Service();
        HttpSession session = request.getSession(false);

        Signin_fetch user = null;
        if (session != null) {
            String email = (String) session.getAttribute("EMAIL");
            if (email != null && !email.isEmpty()) {
                user = n.fetchUserForDashboard(email);
            }
        }

        Vector<Model.DataVideo> allVideos = n.fetchVideos();
        String userCourse = (user != null && user.getCourse() != null) ? user.getCourse().trim() : "";

        Vector<Model.DataVideo> list = new Vector<>();
        if (allVideos != null) {
            for (Model.DataVideo v : allVideos) {
                if (userCourse.isEmpty()) {
                    list.add(v);
                } else {
                    String vTitle = v.getTitle() != null ? v.getTitle().trim().toLowerCase() : "";
                    String cLower = userCourse.toLowerCase();
                    if (vTitle.equals(cLower)) list.add(v);
                }
            }
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String base64Photo = "";
        if (user != null && user.getPhotoImage() != null) {
            byte[] imgBytes = user.getPhotoImage();
            base64Photo = java.util.Base64.getEncoder().encodeToString(imgBytes);
        }

        String rawTime = (user != null && user.getClassTime() != null) ? user.getClassTime().trim() : "00:00";
        String classTime = "00:00";
        try {
            java.text.SimpleDateFormat sdf12 = new java.text.SimpleDateFormat("hh:mm a");
            java.text.SimpleDateFormat sdf24 = new java.text.SimpleDateFormat("HH:mm");
            sdf12.setLenient(false);
            java.util.Date parsedTime = sdf12.parse(rawTime.toUpperCase());
            classTime = sdf24.format(parsedTime);
        } catch (Exception e1) {
            try {
                String slice = rawTime.length() >= 5 ? rawTime.substring(0, 5) : rawTime;
                java.text.SimpleDateFormat sdf24check = new java.text.SimpleDateFormat("HH:mm");
                sdf24check.setLenient(false);
                sdf24check.parse(slice);
                classTime = slice;
            } catch (Exception e2) {
                classTime = "00:00";
            }
        }

        String gLinkRaw = (user != null && user.getG_link() != null) ? user.getG_link() : "#";
        String gLink    = gLinkRaw.replace("'", "\\'");
        String fullName  = (user != null) ? user.getFullName() : "Guest";
        String firstName = fullName.split(" ")[0];

        int attendanceCount = 0;
        if (user != null) {
            try { attendanceCount = user.getAttendance(); } catch (Exception ignored) {}
        }
        if (session != null) {
            Object sessAtt = session.getAttribute("ATTENDANCE_COUNT");
            if (sessAtt != null) {
                try {
                    int sessCount = Integer.parseInt(sessAtt.toString());
                    if (sessCount > attendanceCount) attendanceCount = sessCount;
                } catch (Exception ignored) {}
            }
            session.setAttribute("ATTENDANCE_COUNT", attendanceCount);
        }

        int totalSessions = 30;

        /* ================================================================
           HTML START
        ================================================================ */
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'><head><meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        out.println("<title>CodeCampus – Dashboard</title>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Syne:wght@400;600;700;800&family=DM+Sans:wght@300;400;500&family=Orbitron:wght@400;700;900&family=Playfair+Display:wght@400;700&family=Space+Grotesk:wght@300;400;500;700&family=Josefin+Sans:wght@300;400;700&display=swap' rel='stylesheet'>");
        out.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css'>");

        /* ================================================================ CSS ================================================================ */
        out.println("<style>");
        out.println("*{margin:0;padding:0;box-sizing:border-box;}");

        // ── THEME VARIABLES ──────────────────────────────────────────────────
        out.println(":root{");
        out.println("  --bg:#0c0f1a;");
        out.println("  --panel:#131726;");
        out.println("  --card:#1a1f35;");
        out.println("  --border:#252c44;");
        out.println("  --accent:#4f8ef7;");
        out.println("  --accent2:#7c3aed;");
        out.println("  --green:#22c55e;");
        out.println("  --red:#ef4444;");
        out.println("  --orange:#f97316;");
        out.println("  --text:#e2e8f0;");
        out.println("  --muted:#64748b;");
        out.println("  --font-head:'Syne',sans-serif;");
        out.println("  --font-body:'DM Sans',sans-serif;");
        out.println("  --shadow-3d:0 8px 32px rgba(0,0,0,0.5), 0 2px 8px rgba(0,0,0,0.3), inset 0 1px 0 rgba(255,255,255,0.08);");
        out.println("  --card-3d:0 20px 60px rgba(0,0,0,0.6), 0 4px 16px rgba(0,0,0,0.4), inset 0 1px 0 rgba(255,255,255,0.07);");
        out.println("}");

        // ── PINK 3D THEME ────────────────────────────────────────────────────
        out.println("[data-theme='pink']{");
        out.println("  --bg:#1a0a14;");
        out.println("  --panel:#240d1c;");
        out.println("  --card:#2e1025;");
        out.println("  --border:#4a1a38;");
        out.println("  --accent:#ff6ec7;");
        out.println("  --accent2:#c026d3;");
        out.println("  --text:#fce4f4;");
        out.println("  --muted:#9d6b8a;");
        out.println("  --shadow-3d:0 8px 32px rgba(255,110,199,0.25), 0 2px 8px rgba(0,0,0,0.4), inset 0 1px 0 rgba(255,255,255,0.12);");
        out.println("  --card-3d:0 20px 60px rgba(192,38,211,0.3), 0 4px 16px rgba(255,110,199,0.15), inset 0 1px 0 rgba(255,255,255,0.1);");
        out.println("}");

        // ── DARKCODER THEME ──────────────────────────────────────────────────
        out.println("[data-theme='darkcoder']{");
        out.println("  --bg:#020408;");
        out.println("  --panel:#050c10;");
        out.println("  --card:#091218;");
        out.println("  --border:#0d2030;");
        out.println("  --accent:#00ffc8;");
        out.println("  --accent2:#00b8ff;");
        out.println("  --text:#c8f0e8;");
        out.println("  --muted:#2a6050;");
        out.println("  --shadow-3d:0 8px 32px rgba(0,255,200,0.2), 0 2px 8px rgba(0,0,0,0.6), inset 0 1px 0 rgba(0,255,200,0.1);");
        out.println("  --card-3d:0 20px 60px rgba(0,184,255,0.2), 0 4px 16px rgba(0,255,200,0.1), inset 0 1px 0 rgba(0,255,200,0.08);");
        out.println("}");

        // ── WHITE 3D THEME ───────────────────────────────────────────────────
        out.println("[data-theme='white']{");
        out.println("  --bg:#f0f4f8;");
        out.println("  --panel:#ffffff;");
        out.println("  --card:#ffffff;");
        out.println("  --border:#dde3ee;");
        out.println("  --accent:#2563eb;");
        out.println("  --accent2:#7c3aed;");
        out.println("  --text:#1e293b;");
        out.println("  --muted:#94a3b8;");
        out.println("  --shadow-3d:0 8px 32px rgba(37,99,235,0.18), 0 2px 8px rgba(0,0,0,0.08), inset 0 1px 0 rgba(255,255,255,0.9);");
        out.println("  --card-3d:0 20px 60px rgba(37,99,235,0.12), 0 4px 16px rgba(0,0,0,0.06), inset 0 -2px 0 rgba(0,0,0,0.04);");
        out.println("}");

        out.println("body{background:var(--bg);color:var(--text);font-family:var(--font-body);min-height:100vh;display:flex;flex-direction:column;overflow-x:hidden;transition:background .4s,color .4s;}");
        out.println("body::before{content:'';position:fixed;inset:0;background-image:url(\"data:image/svg+xml,%3Csvg viewBox='0 0 512 512' xmlns='http://www.w3.org/2000/svg'%3E%3Cfilter id='n'%3E%3CfeTurbulence type='fractalNoise' baseFrequency='0.9' numOctaves='4' stitchTiles='stitch'/%3E%3C/filter%3E%3Crect width='100%25' height='100%25' filter='url(%23n)' opacity='0.04'/%3E%3C/svg%3E\");pointer-events:none;z-index:0;opacity:.5;}");

        // Header
        out.println("header{position:sticky;top:0;z-index:100;display:flex;align-items:center;justify-content:space-between;padding:0 32px;height:68px;background:rgba(13,16,30,0.85);backdrop-filter:blur(20px);border-bottom:1px solid var(--border);transition:background .4s,border-color .4s;}");
        out.println("[data-theme='white'] header{background:rgba(255,255,255,0.9);}");
        out.println(".logo{font-family:var(--font-head);font-size:22px;font-weight:800;background:linear-gradient(90deg,var(--accent),var(--accent2));-webkit-background-clip:text;-webkit-text-fill-color:transparent;}");
        out.println(".logo span{opacity:.5;font-weight:400;}");
        out.println(".header-right{display:flex;align-items:center;gap:16px;}");
        out.println(".live-clock{font-family:var(--font-head);font-size:13px;color:var(--muted);letter-spacing:.05em;}");
        out.println(".avatar-wrap{display:flex;align-items:center;gap:12px;}");
        out.println(".avatar-wrap .name{font-size:14px;font-weight:500;color:var(--text);}");
        out.println(".avatar-wrap .role{font-size:11px;color:var(--muted);}");
        out.println(".avatar{width:42px;height:42px;border-radius:50%;border:2px solid var(--accent);object-fit:cover;}");
        out.println(".avatar-placeholder{width:42px;height:42px;border-radius:50%;border:2px solid var(--accent);background:linear-gradient(135deg,var(--accent),var(--accent2));display:flex;align-items:center;justify-content:center;font-family:var(--font-head);font-weight:700;font-size:16px;color:#fff;}");

        // Settings icon in header
        out.println(".settings-icon-btn{width:40px;height:40px;border-radius:10px;background:var(--card);border:1px solid var(--border);display:flex;align-items:center;justify-content:center;cursor:pointer;color:var(--muted);font-size:16px;transition:.2s;box-shadow:var(--shadow-3d);}");
        out.println(".settings-icon-btn:hover{color:var(--accent);border-color:var(--accent);transform:rotate(45deg);}");

        // Layout
        out.println(".layout{display:flex;flex:1;gap:0;min-height:calc(100vh - 68px);}");
        out.println(".sidebar{width:300px;min-width:300px;background:var(--panel);border-right:1px solid var(--border);padding:28px 20px;display:flex;flex-direction:column;gap:28px;transition:background .4s,border-color .4s;}");
        out.println(".sidebar-section-title{font-family:var(--font-head);font-size:10px;font-weight:700;letter-spacing:.15em;color:var(--muted);text-transform:uppercase;margin-bottom:12px;}");

        // User card
        out.println(".user-card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:20px;text-align:center;box-shadow:var(--card-3d);transition:all .4s;}");
        out.println(".user-card .big-avatar{width:72px;height:72px;border-radius:50%;border:3px solid var(--accent);object-fit:cover;margin:0 auto 12px;}");
        out.println(".user-card .big-placeholder{width:72px;height:72px;border-radius:50%;border:3px solid var(--accent);background:linear-gradient(135deg,var(--accent),var(--accent2));display:flex;align-items:center;justify-content:center;font-family:var(--font-head);font-weight:800;font-size:26px;color:#fff;margin:0 auto 12px;}");
        out.println(".user-card .uc-name{font-family:var(--font-head);font-weight:700;font-size:16px;margin-bottom:4px;}");
        out.println(".user-card .uc-badge{display:inline-block;font-size:11px;padding:3px 10px;border-radius:20px;background:rgba(79,142,247,.15);color:var(--accent);border:1px solid rgba(79,142,247,.3);}");

        // Attendance
        out.println(".attendance-stats{margin-top:14px;display:flex;gap:8px;justify-content:center;}");
        out.println(".att-pill{display:flex;flex-direction:column;align-items:center;background:rgba(255,255,255,.04);border:1px solid var(--border);border-radius:10px;padding:8px 14px;flex:1;}");
        out.println(".att-pill .ap-val{font-family:var(--font-head);font-size:18px;font-weight:800;color:var(--green);}");
        out.println(".att-pill .ap-lbl{font-size:10px;color:var(--muted);margin-top:2px;}");
        out.println(".att-pill.total .ap-val{color:var(--accent);}");
        out.println(".course-badge{margin-top:10px;display:inline-flex;align-items:center;gap:6px;font-size:11px;padding:4px 12px;border-radius:20px;background:rgba(124,58,237,.12);color:#a78bfa;border:1px solid rgba(124,58,237,.3);}");

        // Class card
        out.println(".class-card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:20px;box-shadow:var(--card-3d);transition:all .4s;}");
        out.println(".class-card .class-label{font-size:12px;color:var(--muted);margin-bottom:8px;display:flex;align-items:center;gap:6px;}");
        out.println(".class-card .class-time{font-family:var(--font-head);font-size:28px;font-weight:800;letter-spacing:.05em;margin-bottom:16px;}");
        out.println(".class-card .status-row{display:flex;align-items:center;gap:8px;font-size:12px;margin-bottom:18px;}");
        out.println(".dot{width:8px;height:8px;border-radius:50%;}");
        out.println(".dot-green{background:var(--green);box-shadow:0 0 8px var(--green);}");
        out.println(".dot-orange{background:var(--orange);box-shadow:0 0 8px var(--orange);}");
        out.println(".dot-red{background:var(--red);}");
        out.println(".dot-gray{background:var(--muted);}");
        out.println(".late-notice{display:none;margin-top:10px;font-size:11px;color:var(--orange);background:rgba(249,115,22,.1);border:1px solid rgba(249,115,22,.25);border-radius:8px;padding:7px 10px;text-align:center;}");

        // Join button
        out.println(".join-btn{width:100%;padding:14px;border:none;border-radius:12px;font-family:var(--font-head);font-size:15px;font-weight:700;cursor:pointer;letter-spacing:.03em;transition:all .3s;display:flex;align-items:center;justify-content:center;gap:10px;box-shadow:var(--shadow-3d);}");
        out.println(".join-btn.active{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;box-shadow:0 8px 30px rgba(79,142,247,.4);}");
        out.println(".join-btn.late-join{background:linear-gradient(135deg,var(--orange),#ef4444);color:#fff;box-shadow:0 8px 30px rgba(249,115,22,.35);}");
        out.println(".join-btn.waiting{background:var(--border);color:var(--muted);cursor:default;}");
        out.println(".join-btn.closed{background:var(--border);color:var(--muted);cursor:not-allowed;opacity:.6;}");
        out.println(".join-btn.done{background:rgba(34,197,94,.15);color:var(--green);border:1px solid rgba(34,197,94,.3);cursor:default;}");
        out.println(".join-btn.active:hover{transform:translateY(-2px);}");
        out.println(".join-btn.late-join:hover{transform:translateY(-2px);}");
        out.println(".rejoin-btn{width:100%;padding:10px;border:1px solid var(--accent);border-radius:10px;font-family:var(--font-head);font-size:13px;font-weight:600;cursor:pointer;color:var(--accent);background:rgba(79,142,247,.08);margin-top:8px;transition:.2s;display:none;}");
        out.println(".rejoin-btn:hover{background:rgba(79,142,247,.18);}");

        // Animations
        out.println("@keyframes shake{0%,100%{transform:translateX(0);}25%{transform:translateX(-5px);}75%{transform:translateX(5px);}}");
        out.println("@keyframes pulse-glow{0%,100%{box-shadow:0 8px 30px rgba(79,142,247,.4);}50%{box-shadow:0 8px 50px rgba(79,142,247,.8),0 0 80px rgba(124,58,237,.3);}}");
        out.println("@keyframes pulse-orange{0%,100%{box-shadow:0 8px 30px rgba(249,115,22,.35);}50%{box-shadow:0 8px 50px rgba(249,115,22,.7);}}");
        out.println(".shake{animation:shake 0.6s ease-in-out infinite, pulse-glow 1.5s ease-in-out infinite !important;}");
        out.println(".shake-orange{animation:shake 0.6s ease-in-out infinite, pulse-orange 1.5s ease-in-out infinite !important;}");
        out.println(".countdown{font-size:12px;color:var(--muted);text-align:center;margin-top:10px;min-height:18px;}");
        out.println(".time-debug{font-size:10px;color:var(--muted);text-align:center;margin-top:6px;opacity:.6;}");

        // Nav
        out.println(".nav-link{display:flex;align-items:center;gap:12px;padding:11px 14px;border-radius:10px;color:var(--muted);font-size:14px;text-decoration:none;transition:.2s;cursor:pointer;border:none;background:none;width:100%;text-align:left;}");
        out.println(".nav-link:hover,.nav-link.active{background:rgba(79,142,247,.1);color:var(--accent);}");
        out.println("[data-theme='white'] .nav-link:hover,[data-theme='white'] .nav-link.active{background:rgba(37,99,235,.08);}");
        out.println(".nav-link i{width:18px;text-align:center;}");

        // Content
        out.println(".content{flex:1;padding:32px;overflow-y:auto;transition:background .4s;}");
        out.println(".section-page{display:none;}.section-page.active{display:block;}");
        out.println(".page-title{font-family:var(--font-head);font-size:26px;font-weight:800;margin-bottom:6px;}");
        out.println(".page-sub{color:var(--muted);font-size:14px;margin-bottom:28px;}");
        out.println(".stats-row{display:grid;grid-template-columns:repeat(3,1fr);gap:16px;margin-bottom:32px;}");
        out.println(".stat-card{background:var(--card);border:1px solid var(--border);border-radius:16px;padding:20px;display:flex;align-items:center;gap:16px;box-shadow:var(--card-3d);transition:all .4s;}");
        out.println(".stat-icon{width:46px;height:46px;border-radius:12px;display:flex;align-items:center;justify-content:center;font-size:20px;}");
        out.println(".stat-icon.blue{background:rgba(79,142,247,.15);color:var(--accent);}");
        out.println(".stat-icon.purple{background:rgba(124,58,237,.15);color:#a78bfa;}");
        out.println(".stat-icon.orange{background:rgba(249,115,22,.15);color:var(--orange);}");
        out.println(".stat-val{font-family:var(--font-head);font-size:22px;font-weight:800;}");
        out.println(".stat-lbl{font-size:12px;color:var(--muted);}");
        out.println(".section-header{display:flex;align-items:center;justify-content:space-between;margin-bottom:18px;}");
        out.println(".section-title{font-family:var(--font-head);font-size:18px;font-weight:700;}");
        out.println(".course-filter-badge{font-size:12px;color:#a78bfa;background:rgba(124,58,237,.1);border:1px solid rgba(124,58,237,.25);border-radius:20px;padding:4px 12px;}");

        // Video grid
        out.println(".video-grid{display:grid;grid-template-columns:repeat(auto-fill,minmax(320px,1fr));gap:20px;}");
        out.println(".video-card{background:var(--card);border:1px solid var(--border);border-radius:16px;overflow:hidden;transition:.3s;cursor:pointer;box-shadow:var(--card-3d);}");
        out.println(".video-card:hover{transform:translateY(-4px);border-color:var(--accent);box-shadow:0 16px 48px rgba(79,142,247,.25);}");
        out.println(".video-thumb-img{width:100%;aspect-ratio:16/9;background:linear-gradient(135deg,var(--card),var(--border));display:flex;align-items:center;justify-content:center;position:relative;overflow:hidden;}");
        out.println(".video-thumb-img::after{content:'';position:absolute;inset:0;background:rgba(0,0,0,.3);}");
        out.println(".play-icon-circle{width:56px;height:56px;border-radius:50%;background:rgba(255,255,255,.15);backdrop-filter:blur(10px);border:2px solid rgba(255,255,255,.3);display:flex;align-items:center;justify-content:center;font-size:22px;color:#fff;z-index:1;transition:.3s;}");
        out.println(".video-card:hover .play-icon-circle{background:var(--accent);border-color:var(--accent);transform:scale(1.15);box-shadow:0 0 30px rgba(79,142,247,.6);}");
        out.println(".video-info{padding:16px 18px 18px;}");
        out.println(".video-title{font-family:var(--font-head);font-size:15px;font-weight:700;margin-bottom:6px;}");
        out.println(".video-desc{font-size:13px;color:var(--muted);line-height:1.5;}");
        out.println(".video-footer{display:flex;align-items:center;gap:8px;margin-top:12px;}");
        out.println(".tag{font-size:11px;padding:3px 10px;border-radius:20px;background:rgba(79,142,247,.12);color:var(--accent);border:1px solid rgba(79,142,247,.2);}");
        out.println(".tag.course{background:rgba(124,58,237,.12);color:#a78bfa;border-color:rgba(124,58,237,.2);}");

        // ── VIDEO PLAYER MODAL ───────────────────────────────────────────────
        out.println(".vmodal-overlay{position:fixed;inset:0;background:rgba(0,0,0,.96);z-index:600;display:none;align-items:center;justify-content:center;flex-direction:column;gap:16px;backdrop-filter:blur(12px);}");
        out.println(".vmodal-overlay.open{display:flex;}");
        out.println(".vmodal-box{width:min(90vw,1000px);background:var(--panel);border-radius:20px;border:1px solid var(--border);overflow:hidden;box-shadow:0 40px 120px rgba(0,0,0,.9);animation:popIn .35s cubic-bezier(.34,1.56,.64,1);}");
        out.println("@keyframes popIn{from{transform:scale(.85) translateY(30px);opacity:0;}to{transform:scale(1) translateY(0);opacity:1;}}");
        out.println(".vmodal-header{padding:16px 20px;display:flex;align-items:center;justify-content:space-between;border-bottom:1px solid var(--border);}");
        out.println(".vmodal-title{font-family:var(--font-head);font-size:16px;font-weight:700;}");
        out.println(".vmodal-close{width:34px;height:34px;border-radius:8px;border:1px solid var(--border);background:var(--card);color:var(--muted);font-size:16px;cursor:pointer;display:flex;align-items:center;justify-content:center;transition:.2s;}");
        out.println(".vmodal-close:hover{color:var(--text);border-color:var(--accent);}");
        out.println(".vmodal-player{width:100%;aspect-ratio:16/9;background:#000;}");
        out.println(".vmodal-player video{width:100%;height:100%;display:block;}");

        // ── SETTINGS PANEL ───────────────────────────────────────────────────
        out.println(".settings-overlay{position:fixed;inset:0;background:rgba(0,0,0,.7);z-index:500;display:none;align-items:center;justify-content:center;backdrop-filter:blur(8px);}");
        out.println(".settings-overlay.open{display:flex;}");
        out.println(".settings-box{width:min(94vw,520px);background:var(--panel);border-radius:24px;border:1px solid var(--border);padding:32px;box-shadow:var(--card-3d);animation:popIn .35s cubic-bezier(.34,1.56,.64,1);}");
        out.println(".settings-box h2{font-family:var(--font-head);font-size:20px;font-weight:800;margin-bottom:6px;display:flex;align-items:center;gap:10px;}");
        out.println(".settings-box h2 i{color:var(--accent);}");
        out.println(".settings-sub{font-size:13px;color:var(--muted);margin-bottom:28px;}");
        out.println(".settings-section{margin-bottom:28px;}");
        out.println(".settings-section-label{font-family:var(--font-head);font-size:11px;font-weight:700;letter-spacing:.12em;text-transform:uppercase;color:var(--muted);margin-bottom:14px;display:flex;align-items:center;gap:8px;}");
        out.println(".settings-section-label i{color:var(--accent);}");

        // Theme swatches
        out.println(".theme-options{display:grid;grid-template-columns:repeat(3,1fr);gap:12px;}");
        out.println(".theme-swatch{border-radius:16px;padding:16px 12px;cursor:pointer;border:2px solid transparent;transition:.25s;text-align:center;position:relative;overflow:hidden;}");
        out.println(".theme-swatch:hover{transform:translateY(-3px);box-shadow:0 12px 30px rgba(0,0,0,.4);}");
        out.println(".theme-swatch.selected{border-color:white;box-shadow:0 0 0 4px rgba(255,255,255,.2);}");
        out.println(".theme-swatch .sw-name{font-family:var(--font-head);font-size:12px;font-weight:700;margin-top:8px;}");
        out.println(".theme-swatch .sw-dot{width:28px;height:28px;border-radius:50%;margin:0 auto;border:2px solid rgba(255,255,255,.3);}");

        // Pink swatch
        out.println(".sw-pink{background:linear-gradient(135deg,#3d0a2e,#6b1150);border-color:#ff6ec7;}");
        out.println(".sw-pink .sw-dot{background:linear-gradient(135deg,#ff6ec7,#c026d3);}");
        out.println(".sw-pink .sw-name{color:#ff9ee0;}");

        // Darkcoder swatch
        out.println(".sw-dark{background:linear-gradient(135deg,#020408,#040d14);border-color:#00ffc8;}");
        out.println(".sw-dark .sw-dot{background:linear-gradient(135deg,#00ffc8,#00b8ff);}");
        out.println(".sw-dark .sw-name{color:#00ffc8;}");

        // White swatch
        out.println(".sw-white{background:linear-gradient(135deg,#e8edf8,#ffffff);border-color:#2563eb;}");
        out.println(".sw-white .sw-dot{background:linear-gradient(135deg,#2563eb,#7c3aed);}");
        out.println(".sw-white .sw-name{color:#1e40af;}");

        // Font options
        out.println(".font-options{display:grid;grid-template-columns:repeat(2,1fr);gap:10px;}");
        out.println(".font-opt{background:var(--card);border:2px solid var(--border);border-radius:12px;padding:14px 16px;cursor:pointer;transition:.25s;}");
        out.println(".font-opt:hover{border-color:var(--accent);transform:translateY(-2px);box-shadow:0 8px 20px rgba(0,0,0,.3);}");
        out.println(".font-opt.selected{border-color:var(--accent);background:rgba(79,142,247,.08);}");
        out.println(".font-opt .fo-name{font-size:18px;font-weight:700;color:var(--text);margin-bottom:3px;}");
        out.println(".font-opt .fo-label{font-size:11px;color:var(--muted);}");

        out.println(".settings-close-btn{width:100%;padding:13px;border:none;border-radius:12px;background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;font-family:var(--font-head);font-size:15px;font-weight:700;cursor:pointer;transition:.2s;margin-top:4px;box-shadow:var(--shadow-3d);}");
        out.println(".settings-close-btn:hover{opacity:.88;transform:translateY(-1px);}");

        // ── NOTES SECTION ────────────────────────────────────────────────────
        out.println(".notes-area{width:100%;min-height:340px;padding:18px;background:var(--card);border:1px solid var(--border);border-radius:16px;color:var(--text);font-family:var(--font-body);font-size:15px;line-height:1.7;resize:vertical;outline:none;transition:.2s;box-shadow:var(--card-3d);}");
        out.println(".notes-area:focus{border-color:var(--accent);box-shadow:0 0 0 3px rgba(79,142,247,.12);}");
        out.println(".notes-toolbar{display:flex;gap:10px;margin-bottom:16px;flex-wrap:wrap;}");
        out.println(".notes-btn{padding:9px 18px;border-radius:10px;border:1px solid var(--border);background:var(--card);color:var(--muted);font-family:var(--font-head);font-size:12px;font-weight:600;cursor:pointer;transition:.2s;display:flex;align-items:center;gap:7px;box-shadow:var(--shadow-3d);}");
        out.println(".notes-btn:hover{border-color:var(--accent);color:var(--accent);}");
        out.println(".notes-btn.save{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;border-color:transparent;}");
        out.println(".notes-btn.save:hover{opacity:.88;}");
        out.println(".notes-saved{font-size:12px;color:var(--green);display:none;align-items:center;gap:6px;padding:8px 14px;background:rgba(34,197,94,.1);border:1px solid rgba(34,197,94,.25);border-radius:8px;}");

        // ── CHATBOT SECTION ──────────────────────────────────────────────────
        out.println(".chat-container{display:flex;flex-direction:column;height:560px;background:var(--card);border:1px solid var(--border);border-radius:20px;overflow:hidden;box-shadow:var(--card-3d);}");
        out.println(".chat-header{padding:16px 20px;background:var(--panel);border-bottom:1px solid var(--border);display:flex;align-items:center;gap:12px;}");
        out.println(".chat-bot-avatar{width:38px;height:38px;border-radius:50%;background:linear-gradient(135deg,var(--accent),var(--accent2));display:flex;align-items:center;justify-content:center;font-size:18px;color:#fff;flex-shrink:0;}");
        out.println(".chat-bot-info .bot-name{font-family:var(--font-head);font-size:14px;font-weight:700;}");
        out.println(".chat-bot-info .bot-status{font-size:11px;color:var(--green);display:flex;align-items:center;gap:5px;}");
        out.println(".chat-messages{flex:1;overflow-y:auto;padding:20px;display:flex;flex-direction:column;gap:14px;}");
        out.println(".chat-messages::-webkit-scrollbar{width:4px;} .chat-messages::-webkit-scrollbar-track{background:transparent;} .chat-messages::-webkit-scrollbar-thumb{background:var(--border);border-radius:4px;}");
        out.println(".msg{max-width:75%;padding:12px 16px;border-radius:16px;font-size:14px;line-height:1.6;animation:msgIn .3s ease;}");
        out.println("@keyframes msgIn{from{opacity:0;transform:translateY(10px);}to{opacity:1;transform:translateY(0);}}");
        out.println(".msg.bot{background:var(--panel);border:1px solid var(--border);align-self:flex-start;border-bottom-left-radius:4px;}");
        out.println(".msg.user{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;align-self:flex-end;border-bottom-right-radius:4px;}");
        out.println(".msg.typing{background:var(--panel);border:1px solid var(--border);align-self:flex-start;border-bottom-left-radius:4px;padding:14px 18px;}");
        out.println(".typing-dots{display:flex;gap:5px;} .typing-dots span{width:7px;height:7px;border-radius:50%;background:var(--muted);animation:blink 1.2s infinite;} .typing-dots span:nth-child(2){animation-delay:.2s;} .typing-dots span:nth-child(3){animation-delay:.4s;}");
        out.println("@keyframes blink{0%,100%{opacity:.3;}50%{opacity:1;}}");
        out.println(".chat-input-row{padding:16px;border-top:1px solid var(--border);display:flex;gap:10px;background:var(--panel);}");
        out.println(".chat-input{flex:1;padding:12px 16px;background:var(--card);border:1px solid var(--border);border-radius:12px;color:var(--text);font-family:var(--font-body);font-size:14px;outline:none;transition:.2s;}");
        out.println(".chat-input:focus{border-color:var(--accent);box-shadow:0 0 0 3px rgba(79,142,247,.1);}");
        out.println(".chat-send-btn{width:44px;height:44px;border-radius:12px;background:linear-gradient(135deg,var(--accent),var(--accent2));border:none;color:#fff;font-size:16px;cursor:pointer;display:flex;align-items:center;justify-content:center;transition:.2s;flex-shrink:0;box-shadow:var(--shadow-3d);}");
        out.println(".chat-send-btn:hover{transform:scale(1.08);}");

        // Toast
        out.println(".toast{position:fixed;bottom:28px;right:28px;z-index:999;padding:16px 22px;border-radius:14px;font-size:14px;font-weight:500;display:none;align-items:center;gap:12px;backdrop-filter:blur(20px);border:1px solid;animation:slideUp .4s ease;}");
        out.println("@keyframes slideUp{from{transform:translateY(30px);opacity:0;}to{transform:translateY(0);opacity:1;}}");
        out.println(".toast.success{background:rgba(34,197,94,.15);border-color:rgba(34,197,94,.4);color:#4ade80;}");
        out.println(".toast.warning{background:rgba(249,115,22,.15);border-color:rgba(249,115,22,.4);color:#fb923c;}");
        out.println(".toast.danger{background:rgba(239,68,68,.15);border-color:rgba(239,68,68,.4);color:#f87171;}");
        out.println(".toast.info{background:rgba(79,142,247,.15);border-color:rgba(79,142,247,.4);color:#93c5fd;}");

        // Modal (join class)
        out.println(".modal-overlay{position:fixed;inset:0;background:rgba(0,0,0,.7);backdrop-filter:blur(8px);z-index:200;display:none;align-items:center;justify-content:center;}");
        out.println(".modal{background:var(--panel);border:1px solid var(--border);border-radius:20px;padding:36px;max-width:420px;width:90%;text-align:center;box-shadow:var(--card-3d);}");
        out.println(".modal-icon{width:64px;height:64px;border-radius:50%;margin:0 auto 20px;display:flex;align-items:center;justify-content:center;font-size:28px;}");
        out.println(".modal-icon.live{background:rgba(34,197,94,.15);color:var(--green);}");
        out.println(".modal-icon.late{background:rgba(249,115,22,.15);color:var(--orange);}");
        out.println(".modal-icon.closed{background:rgba(100,116,139,.15);color:var(--muted);}");
        out.println(".modal h2{font-family:var(--font-head);font-size:22px;font-weight:800;margin-bottom:10px;}");
        out.println(".modal p{color:var(--muted);font-size:14px;line-height:1.6;margin-bottom:24px;}");
        out.println(".modal-btn{padding:13px 28px;border-radius:10px;border:none;font-family:var(--font-head);font-size:14px;font-weight:700;cursor:pointer;transition:.2s;}");
        out.println(".modal-btn.go{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;margin-right:10px;}");
        out.println(".modal-btn.go:hover{opacity:.85;}");
        out.println(".modal-btn.dismiss{background:var(--border);color:var(--muted);}");
        out.println(".modal-btn.dismiss:hover{color:var(--text);}");

        // Spinner
        out.println(".spinner-overlay{position:fixed;inset:0;background:rgba(0,0,0,.6);z-index:300;display:none;align-items:center;justify-content:center;flex-direction:column;gap:16px;}");
        out.println(".spinner{width:48px;height:48px;border:4px solid var(--border);border-top-color:var(--accent);border-radius:50%;animation:spin .8s linear infinite;}");
        out.println("@keyframes spin{to{transform:rotate(360deg);}}");
        out.println(".spinner-overlay p{color:var(--text);font-family:var(--font-head);font-size:14px;}");

        out.println("</style></head><body>");

        /* ================================================================ HEADER ================================================================ */
        out.println("<header>");
        out.println("<div class='logo'>Code<span>Campus</span></div>");
        out.println("<div class='header-right'>");
        out.println("<div class='live-clock' id='liveClock'></div>");
        out.println("<div class='settings-icon-btn' onclick='openSettings()' title='Settings'><i class='fa fa-gear'></i></div>");
        out.println("<div class='avatar-wrap'>");
        out.println("<div><div class='name'>" + fullName + "</div><div class='role'>Student</div></div>");
        if (!base64Photo.isEmpty()) {
            out.println("<img class='avatar' src='data:image/jpeg;base64," + base64Photo + "' alt='avatar'>");
        } else {
            String initials = fullName.length() >= 1 ? fullName.substring(0, 1).toUpperCase() : "U";
            out.println("<div class='avatar-placeholder'>" + initials + "</div>");
        }
        out.println("</div></div></header>");

        /* ================================================================ LAYOUT ================================================================ */
        out.println("<div class='layout'>");

        /* ── SIDEBAR ──────────────────────────────────────────────────── */
        out.println("<aside class='sidebar'>");

        // User card
        out.println("<div class='user-card'>");
        if (!base64Photo.isEmpty()) {
            out.println("<img class='big-avatar' src='data:image/jpeg;base64," + base64Photo + "' alt='profile'>");
        } else {
            String initials = fullName.length() >= 1 ? fullName.substring(0, 1).toUpperCase() : "U";
            out.println("<div class='big-placeholder'>" + initials + "</div>");
        }
        out.println("<div class='uc-name'>" + fullName + "</div>");
        out.println("<div class='uc-badge'><i class='fa fa-graduation-cap' style='margin-right:5px;'></i>Active Student</div>");
        if (!userCourse.isEmpty()) {
            out.println("<div class='course-badge'><i class='fa fa-book'></i>" + userCourse + "</div>");
        }
        int attPct = totalSessions > 0 ? Math.round((float) attendanceCount / totalSessions * 100) : 0;
        out.println("<div class='attendance-stats'>");
        out.println("  <div class='att-pill'><div class='ap-val' id='attendanceLive'>" + attendanceCount + "</div><div class='ap-lbl'>Attended</div></div>");
        out.println("  <div class='att-pill total'><div class='ap-val'>" + totalSessions + "</div><div class='ap-lbl'>Total</div></div>");
        out.println("  <div class='att-pill'><div class='ap-val' id='attPctLive' style='color:var(--orange);'>" + attPct + "%</div><div class='ap-lbl'>Rate</div></div>");
        out.println("</div></div>");

        // Class card
        out.println("<div>");
        out.println("<div class='sidebar-section-title'><i class='fa fa-video' style='margin-right:6px;'></i>Online Class</div>");
        out.println("<div class='class-card'>");
        out.println("<div class='class-label'><i class='fa fa-clock'></i>Scheduled Time</div>");
        out.println("<div class='class-time'>" + classTime + "</div>");
        out.println("<div class='time-debug'>DB value: " + rawTime + "</div>");
        out.println("<div class='status-row'><div class='dot dot-gray' id='statusDot'></div><span id='statusText' style='color:var(--muted);'>Checking schedule…</span></div>");
        out.println("<div class='late-notice' id='lateNotice'><i class='fa fa-clock-rotate-left'></i> Late join window — attendance will still be marked</div>");
        out.println("<button id='joinBtn' class='join-btn waiting' onclick='joinClass()'><i class='fa fa-clock' id='btnIcon'></i><span id='btnLabel'>Loading…</span></button>");
        out.println("<button id='rejoinBtn' class='rejoin-btn' onclick='rejoinClass()'><i class='fa fa-rotate-right'></i> Rejoin Class</button>");
        out.println("<div class='countdown' id='countdown'></div>");
        out.println("</div></div>");

        // Nav links
        out.println("<div>");
        out.println("<div class='sidebar-section-title'>Navigation</div>");
        out.println("<button class='nav-link active' id='nav-dashboard' onclick=\"showSection('dashboard')\"><i class='fa fa-house'></i>Dashboard</button>");
        out.println("<button class='nav-link' id='nav-videos' onclick=\"showSection('videos')\"><i class='fa fa-film'></i>My Videos</button>");
        out.println("<button class='nav-link' id='nav-chatbot' onclick=\"showSection('chatbot')\"><i class='fa fa-robot'></i>Chat Bot</button>");
        out.println("<button class='nav-link' id='nav-notes' onclick=\"showSection('notes')\"><i class='fa fa-note-sticky'></i>Notes</button>");
        out.println("<button class='nav-link' id='nav-settings' onclick='openSettings()'><i class='fa fa-gear'></i>Settings</button>");
        out.println("</div>");
        out.println("</aside>");

        /* ── CONTENT AREA ─────────────────────────────────────────────── */
        out.println("<main class='content'>");

        /* ── DASHBOARD SECTION ──────────────────────────────────────── */
        out.println("<div class='section-page active' id='section-dashboard'>");
        out.println("<div class='page-title'>Welcome back, " + firstName + " 👋</div>");
        out.println("<div class='page-sub'>Here's what's happening in your learning journey today.</div>");
        int videoCount = (list != null) ? list.size() : 0;
        out.println("<div class='stats-row'>");
        out.println("<div class='stat-card'><div class='stat-icon blue'><i class='fa fa-film'></i></div><div><div class='stat-val'>" + videoCount + "</div><div class='stat-lbl'>Videos Available</div></div></div>");
        out.println("<div class='stat-card'><div class='stat-icon purple'><i class='fa fa-star'></i></div><div><div class='stat-val'>12</div><div class='stat-lbl'>Lessons Completed</div></div></div>");
        out.println("<div class='stat-card'><div class='stat-icon orange'><i class='fa fa-calendar-check'></i></div><div><div class='stat-val'><span id='attendanceStat'>" + attendanceCount + "</span><span style='font-size:14px;color:var(--muted);font-family:var(--font-body);'>/" + totalSessions + "</span></div><div class='stat-lbl'>Classes Attended</div></div></div>");
        out.println("</div>");
        out.println("<div class='section-header'><div class='section-title'><i class='fa fa-play-circle' style='color:var(--accent);margin-right:10px;'></i>Recent Videos</div></div>");
        // Show first 3 videos as preview
        out.println("<div class='video-grid'>");
        if (list != null && !list.isEmpty()) {
            int previewMax = Math.min(3, list.size());
            for (int i = 0; i < previewMax; i++) {
                Model.DataVideo v = list.get(i);
                out.println("<div class='video-card' onclick=\"openVideo('" + v.getTitle().replace("'", "\\'") + "','StreamVideo?title=" + v.getTitle() + "')\">");
                out.println("<div class='video-thumb-img'><div class='play-icon-circle'><i class='fa fa-play'></i></div></div>");
                out.println("<div class='video-info'><div class='video-title'>" + v.getTitle() + "</div>");
                out.println("<div class='video-desc'>" + v.getDescription() + "</div>");
                out.println("<div class='video-footer'><span class='tag'><i class='fa fa-play' style='margin-right:4px;font-size:10px;'></i>Lesson " + (i+1) + "</span></div></div></div>");
            }
        }
        out.println("</div></div>");

        /* ── MY VIDEOS SECTION ──────────────────────────────────────── */
        out.println("<div class='section-page' id='section-videos'>");
        out.println("<div class='page-title'>My Videos</div>");
        out.println("<div class='page-sub'>All course videos for your enrolled program.</div>");
        out.println("<div class='section-header'>");
        if (!userCourse.isEmpty()) out.println("<span class='course-filter-badge'><i class='fa fa-filter' style='margin-right:5px;'></i>" + userCourse + "</span>");
        out.println("</div>");
        out.println("<div class='video-grid'>");
        if (list != null && !list.isEmpty()) {
            int idx = 0;
            for (Model.DataVideo v : list) {
                idx++;
                out.println("<div class='video-card' onclick=\"openVideo('" + v.getTitle().replace("'", "\\'") + "','StreamVideo?title=" + v.getTitle() + "')\">");
                out.println("<div class='video-thumb-img'><div class='play-icon-circle'><i class='fa fa-play'></i></div></div>");
                out.println("<div class='video-info'><div class='video-title'>" + v.getTitle() + "</div>");
                out.println("<div class='video-desc'>" + v.getDescription() + "</div>");
                out.println("<div class='video-footer'><span class='tag'><i class='fa fa-play' style='margin-right:4px;font-size:10px;'></i>Lesson " + idx + "</span>");
                if (!userCourse.isEmpty()) out.println("<span class='tag course'><i class='fa fa-book' style='margin-right:4px;font-size:10px;'></i>" + userCourse + "</span>");
                out.println("</div></div></div>");
            }
        } else {
            String courseLabel = userCourse.isEmpty() ? "your course" : userCourse;
            out.println("<div style='grid-column:1/-1;display:flex;flex-direction:column;align-items:center;padding:70px 20px;text-align:center;'>");
            out.println("<div style='width:88px;height:88px;border-radius:22px;background:rgba(79,142,247,.07);border:1px solid var(--border);display:flex;align-items:center;justify-content:center;margin-bottom:22px;'><i class='fa fa-film' style='font-size:34px;color:var(--muted);opacity:.6;'></i></div>");
            out.println("<div style='font-family:var(--font-head);font-size:20px;font-weight:800;margin-bottom:10px;'>No Videos Uploaded Yet</div>");
            out.println("<div style='color:var(--muted);font-size:14px;'>No videos for <span style=\"color:var(--accent);font-weight:600;\">" + courseLabel + "</span> yet.</div>");
            out.println("</div>");
        }
        out.println("</div></div>");

        /* ── NOTES SECTION ──────────────────────────────────────────── */
        out.println("<div class='section-page' id='section-notes'>");
        out.println("<div class='page-title'>My Notes</div>");
        out.println("<div class='page-sub'>Write and save your personal study notes. They're saved in your browser.</div>");
        out.println("<div class='notes-toolbar'>");
        out.println("<button class='notes-btn save' onclick='saveNotes()'><i class='fa fa-floppy-disk'></i>Save Notes</button>");
        out.println("<button class='notes-btn' onclick='clearNotes()'><i class='fa fa-trash'></i>Clear</button>");
        out.println("<button class='notes-btn' onclick='downloadNotes()'><i class='fa fa-download'></i>Download</button>");
        out.println("<div class='notes-saved' id='notesSaved'><i class='fa fa-circle-check'></i>Notes saved!</div>");
        out.println("</div>");
        out.println("<textarea class='notes-area' id='notesArea' placeholder='Start typing your notes here… Use this space for class notes, important points, homework reminders, or anything you want to remember.'></textarea>");
        out.println("</div>");

        /* ── CHATBOT SECTION ────────────────────────────────────────── */
        out.println("<div class='section-page' id='section-chatbot'>");
        out.println("<div class='page-title'>AI Chat Bot</div>");
        out.println("<div class='page-sub'>Ask me anything about your course, coding, or studies.</div>");
        out.println("<div class='chat-container'>");
        out.println("<div class='chat-header'>");
        out.println("<div class='chat-bot-avatar'><i class='fa fa-robot'></i></div>");
        out.println("<div class='chat-bot-info'><div class='bot-name'>CodeCampus AI</div><div class='bot-status'><span style='width:7px;height:7px;background:var(--green);border-radius:50%;display:inline-block;'></span>Online</div></div>");
        out.println("</div>");
        out.println("<div class='chat-messages' id='chatMessages'>");
        out.println("<div class='msg bot'>👋 Hi <strong>" + firstName + "</strong>! I'm your CodeCampus AI assistant. Ask me anything about your course, programming concepts, or studies!</div>");
        out.println("</div>");
        out.println("<div class='chat-input-row'>");
        out.println("<input class='chat-input' id='chatInput' type='text' placeholder='Ask me anything…' onkeydown='if(event.key===\"Enter\")sendChat()'>");
        out.println("<button class='chat-send-btn' onclick='sendChat()'><i class='fa fa-paper-plane'></i></button>");
        out.println("</div></div></div>");

        out.println("</main>");
        out.println("</div>"); // layout

        /* ================================================================ VIDEO MODAL ================================================================ */
        out.println("<div class='vmodal-overlay' id='vmodalOverlay' onclick='closeVideoIfBg(event)'>");
        out.println("<div class='vmodal-box'>");
        out.println("<div class='vmodal-header'>");
        out.println("<div class='vmodal-title' id='vmodalTitle'>Video</div>");
        out.println("<button class='vmodal-close' onclick='closeVideo()'><i class='fa fa-xmark'></i></button>");
        out.println("</div>");
        out.println("<div class='vmodal-player'><video id='vmodalVideo' controls autoplay><source id='vmodalSource' src='' type='video/mp4'>Your browser does not support video.</video></div>");
        out.println("</div></div>");

        /* ================================================================ SETTINGS PANEL ================================================================ */
        out.println("<div class='settings-overlay' id='settingsOverlay' onclick='closeSettingsIfBg(event)'>");
        out.println("<div class='settings-box'>");
        out.println("<h2><i class='fa fa-gear'></i>Settings</h2>");
        out.println("<p class='settings-sub'>Customize your dashboard appearance.</p>");

        // Option 1: Theme
        out.println("<div class='settings-section'>");
        out.println("<div class='settings-section-label'><i class='fa fa-palette'></i>Dashboard Color</div>");
        out.println("<div class='theme-options'>");
        out.println("<div class='theme-swatch sw-pink' id='sw-pink' onclick=\"applyTheme('pink')\"><div class='sw-dot'></div><div class='sw-name'>Pink 3D</div></div>");
        out.println("<div class='theme-swatch sw-dark selected' id='sw-darkcoder' onclick=\"applyTheme('darkcoder')\"><div class='sw-dot'></div><div class='sw-name'>DarkCoder</div></div>");
        out.println("<div class='theme-swatch sw-white' id='sw-white' onclick=\"applyTheme('white')\"><div class='sw-dot'></div><div class='sw-name'>White 3D</div></div>");
        out.println("</div></div>");

        // Option 2: Font
        out.println("<div class='settings-section'>");
        out.println("<div class='settings-section-label'><i class='fa fa-font'></i>Font Style</div>");
        out.println("<div class='font-options'>");
        out.println("<div class='font-opt selected' id='font-syne' onclick=\"applyFont('syne','Syne')\"><div class='fo-name' style='font-family:Syne;'>Syne</div><div class='fo-label'>Modern & Bold</div></div>");
        out.println("<div class='font-opt' id='font-orbitron' onclick=\"applyFont('orbitron','Orbitron')\"><div class='fo-name' style='font-family:Orbitron;'>Orbitron</div><div class='fo-label'>Futuristic</div></div>");
        out.println("<div class='font-opt' id='font-playfair' onclick=\"applyFont('playfair','Playfair Display')\"><div class='fo-name' style='font-family:\"Playfair Display\";'>Playfair</div><div class='fo-label'>Elegant Serif</div></div>");
        out.println("<div class='font-opt' id='font-josefin' onclick=\"applyFont('josefin','Josefin Sans')\"><div class='fo-name' style='font-family:\"Josefin Sans\";'>Josefin</div><div class='fo-label'>Clean & Minimal</div></div>");
        out.println("</div></div>");

        out.println("<button class='settings-close-btn' onclick='closeSettings()'>Done</button>");
        out.println("</div></div>");

        /* ================================================================ TOAST / MODAL / SPINNER ================================================================ */
        out.println("<div class='toast' id='toast'><i class='fa' id='toastIcon'></i><span id='toastMsg'></span></div>");
        out.println("<div class='modal-overlay' id='modalOverlay'>");
        out.println("<div class='modal'><div class='modal-icon' id='modalIcon'></div><h2 id='modalTitle'></h2><p id='modalBody'></p>");
        out.println("<button class='modal-btn go' id='modalGo' onclick='confirmJoin()'>Join Now</button>");
        out.println("<button class='modal-btn dismiss' onclick='closeModal()'>Dismiss</button></div></div>");
        out.println("<div class='spinner-overlay' id='spinnerOverlay'><div class='spinner'></div><p>Marking attendance…</p></div>");

        /* ================================================================ JAVASCRIPT ================================================================ */
        out.println("<script>");

        // Server values
        out.println("const CLASS_TIME     = '" + classTime + "';");
        out.println("const TOTAL_SESSIONS = " + totalSessions + ";");
        out.println("const EARLY_SEC      = 2  * 60;");
        out.println("const GRACE_SEC      = 25 * 60;");
        out.println("const G_LINK         = '" + gLink + "';");
        out.println("const SERVER_ATTENDANCE = " + attendanceCount + ";");

        out.println("let attendanceMarked = sessionStorage.getItem('attMarked_' + CLASS_TIME) === '1';");
        out.println("let modalShownLive = false, modalShownLate = false, windowPhase = 'before';");

        // ── Section navigation ───────────────────────────────────────────────
        out.println("function showSection(name){");
        out.println("  document.querySelectorAll('.section-page').forEach(s=>s.classList.remove('active'));");
        out.println("  document.querySelectorAll('.nav-link').forEach(n=>n.classList.remove('active'));");
        out.println("  const sec = document.getElementById('section-'+name);");
        out.println("  if(sec) sec.classList.add('active');");
        out.println("  const nav = document.getElementById('nav-'+name);");
        out.println("  if(nav) nav.classList.add('active');");
        out.println("  if(name==='notes') loadNotes();");
        out.println("}");

        // ── Video modal ──────────────────────────────────────────────────────
        out.println("function openVideo(title, src){");
        out.println("  document.getElementById('vmodalTitle').textContent = title;");
        out.println("  document.getElementById('vmodalSource').src = src;");
        out.println("  const vid = document.getElementById('vmodalVideo');");
        out.println("  vid.load(); vid.play();");
        out.println("  document.getElementById('vmodalOverlay').classList.add('open');");
        out.println("  document.body.style.overflow='hidden';");
        out.println("}");
        out.println("function closeVideo(){");
        out.println("  const vid = document.getElementById('vmodalVideo');");
        out.println("  vid.pause(); vid.src='';");
        out.println("  document.getElementById('vmodalSource').src='';");
        out.println("  document.getElementById('vmodalOverlay').classList.remove('open');");
        out.println("  document.body.style.overflow='';");
        out.println("}");
        out.println("function closeVideoIfBg(e){ if(e.target===document.getElementById('vmodalOverlay')) closeVideo(); }");
        out.println("document.addEventListener('keydown', e=>{ if(e.key==='Escape'){ closeVideo(); closeSettings(); } });");

        // ── Settings ─────────────────────────────────────────────────────────
        out.println("function openSettings(){ document.getElementById('settingsOverlay').classList.add('open'); loadSettingsState(); }");
        out.println("function closeSettings(){ document.getElementById('settingsOverlay').classList.remove('open'); }");
        out.println("function closeSettingsIfBg(e){ if(e.target===document.getElementById('settingsOverlay')) closeSettings(); }");

        out.println("function applyTheme(theme){");
        out.println("  const body = document.body;");
        out.println("  const themes = ['pink','darkcoder','white'];");
        out.println("  themes.forEach(t=>body.removeAttribute('data-theme'));");
        out.println("  if(theme !== 'default') body.setAttribute('data-theme', theme);");
        out.println("  localStorage.setItem('cc_theme', theme);");
        out.println("  document.querySelectorAll('.theme-swatch').forEach(s=>s.classList.remove('selected'));");
        out.println("  const sel = document.getElementById('sw-'+theme);");
        out.println("  if(sel) sel.classList.add('selected');");
        out.println("}");

        out.println("function applyFont(key, name){");
        out.println("  document.documentElement.style.setProperty('--font-head', '\"'+name+'\",sans-serif');");
        out.println("  document.documentElement.style.setProperty('--font-body', '\"'+name+'\",sans-serif');");
        out.println("  localStorage.setItem('cc_font', key);");
        out.println("  localStorage.setItem('cc_font_name', name);");
        out.println("  document.querySelectorAll('.font-opt').forEach(f=>f.classList.remove('selected'));");
        out.println("  const sel = document.getElementById('font-'+key);");
        out.println("  if(sel) sel.classList.add('selected');");
        out.println("}");

        out.println("function loadSettingsState(){");
        out.println("  const t = localStorage.getItem('cc_theme') || 'darkcoder';");
        out.println("  document.querySelectorAll('.theme-swatch').forEach(s=>s.classList.remove('selected'));");
        out.println("  const sw = document.getElementById('sw-'+t); if(sw) sw.classList.add('selected');");
        out.println("  const fk = localStorage.getItem('cc_font') || 'syne';");
        out.println("  document.querySelectorAll('.font-opt').forEach(f=>f.classList.remove('selected'));");
        out.println("  const fo = document.getElementById('font-'+fk); if(fo) fo.classList.add('selected');");
        out.println("}");

        // Apply saved settings on load
        out.println("(function(){");
        out.println("  const t = localStorage.getItem('cc_theme');");
        out.println("  if(t && t!=='default') document.body.setAttribute('data-theme',t);");
        out.println("  const fn = localStorage.getItem('cc_font_name');");
        out.println("  if(fn){");
        out.println("    document.documentElement.style.setProperty('--font-head','\"'+fn+'\",sans-serif');");
        out.println("    document.documentElement.style.setProperty('--font-body','\"'+fn+'\",sans-serif');");
        out.println("  }");
        out.println("})();");

        // ── Notes ────────────────────────────────────────────────────────────
        out.println("function loadNotes(){ const saved=localStorage.getItem('cc_notes_" + fullName.replaceAll("[^a-zA-Z0-9]","") + "'); if(saved) document.getElementById('notesArea').value=saved; }");
        out.println("function saveNotes(){");
        out.println("  localStorage.setItem('cc_notes_" + fullName.replaceAll("[^a-zA-Z0-9]","") + "', document.getElementById('notesArea').value);");
        out.println("  const s=document.getElementById('notesSaved'); s.style.display='flex';");
        out.println("  setTimeout(()=>s.style.display='none',2500);");
        out.println("}");
        out.println("function clearNotes(){ if(confirm('Clear all notes?')){ document.getElementById('notesArea').value=''; localStorage.removeItem('cc_notes_" + fullName.replaceAll("[^a-zA-Z0-9]","") + "'); } }");
        out.println("function downloadNotes(){");
        out.println("  const txt=document.getElementById('notesArea').value;");
        out.println("  const a=document.createElement('a'); a.href='data:text/plain;charset=utf-8,'+encodeURIComponent(txt);");
        out.println("  a.download='CodeCampus_Notes_" + firstName + ".txt'; a.click();");
        out.println("}");
        out.println("loadNotes();");

        // ── Chatbot ──────────────────────────────────────────────────────────
        out.println("function sendChat(){");
        out.println("  const input = document.getElementById('chatInput');");
        out.println("  const msg = input.value.trim();");
        out.println("  if(!msg) return;");
        out.println("  input.value='';");
        out.println("  const box = document.getElementById('chatMessages');");
        out.println("  box.innerHTML += '<div class=\"msg user\">'+escHtml(msg)+'</div>';");
        out.println("  const typingId = 'typing_'+Date.now();");
        out.println("  box.innerHTML += '<div class=\"msg typing\" id=\"'+typingId+'\"><div class=\"typing-dots\"><span></span><span></span><span></span></div></div>';");
        out.println("  box.scrollTop = box.scrollHeight;");
        out.println("  fetch('https://api.anthropic.com/v1/messages',{");
        out.println("    method:'POST',");
        out.println("    headers:{'Content-Type':'application/json'},");
        out.println("    body: JSON.stringify({");
        out.println("      model:'claude-sonnet-4-20250514',max_tokens:1000,");
        out.println("      messages:[{role:'user',content: 'You are a helpful coding tutor for CodeCampus students. The student is enrolled in: " + userCourse + ". Answer helpfully and concisely. Student says: '+msg}]");
        out.println("    })");
        out.println("  })");
        out.println("  .then(r=>r.json())");
        out.println("  .then(data=>{");
        out.println("    const el = document.getElementById(typingId);");
        out.println("    if(el) el.remove();");
        out.println("    const reply = data.content && data.content[0] ? data.content[0].text : 'Sorry, I could not get a response.';");
        out.println("    box.innerHTML += '<div class=\"msg bot\">'+escHtml(reply)+'</div>';");
        out.println("    box.scrollTop = box.scrollHeight;");
        out.println("  })");
        out.println("  .catch(()=>{");
        out.println("    const el = document.getElementById(typingId);");
        out.println("    if(el) el.remove();");
        out.println("    box.innerHTML += '<div class=\"msg bot\">⚠️ Could not connect. Please check your internet connection.</div>';");
        out.println("    box.scrollTop = box.scrollHeight;");
        out.println("  });");
        out.println("}");
        out.println("function escHtml(t){ return t.replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;'); }");

        // ── Live clock ───────────────────────────────────────────────────────
        out.println("function updateClock(){ const d=new Date(); document.getElementById('liveClock').textContent=String(d.getHours()).padStart(2,'0')+':'+String(d.getMinutes()).padStart(2,'0')+':'+String(d.getSeconds()).padStart(2,'0'); }");
        out.println("setInterval(updateClock,1000); updateClock();");

        // ── Attendance UI ────────────────────────────────────────────────────
        out.println("function updateAttendanceUI(count){");
        out.println("  const c=Math.max(count,SERVER_ATTENDANCE);");
        out.println("  ['attendanceLive','attendanceStat'].forEach(id=>{const el=document.getElementById(id);if(el)el.textContent=c;});");
        out.println("  const pct=TOTAL_SESSIONS>0?Math.min(100,Math.round(c/TOTAL_SESSIONS*100)):0;");
        out.println("  const pe=document.getElementById('attPctLive');if(pe)pe.textContent=pct+'%';");
        out.println("}");
        out.println("updateAttendanceUI(SERVER_ATTENDANCE);");

        // ── Class time logic ─────────────────────────────────────────────────
        out.println("function fmtSec(sec){const a=Math.abs(Math.round(sec));const h=Math.floor(a/3600),m=Math.floor((a%3600)/60),s=a%60;if(h>0)return h+'h '+m+'m';if(m>0)return m+'m '+s+'s';return s+'s';}");
        out.println("function getDiffSec(){const now=new Date();const parts=CLASS_TIME.split(':');const classMs=new Date(now.getFullYear(),now.getMonth(),now.getDate(),parseInt(parts[0],10),parseInt(parts[1],10),0,0).getTime();return Math.round((now.getTime()-classMs)/1000);}");

        out.println("function checkClassTime(){");
        out.println("  const diff=getDiffSec();");
        out.println("  const btn=document.getElementById('joinBtn'),rejoinBtn=document.getElementById('rejoinBtn'),dot=document.getElementById('statusDot'),statusText=document.getElementById('statusText'),btnIcon=document.getElementById('btnIcon'),btnLabel=document.getElementById('btnLabel'),countdown=document.getElementById('countdown'),lateNotice=document.getElementById('lateNotice');");
        out.println("  if(diff < -EARLY_SEC){windowPhase='before';lateNotice.style.display='none';rejoinBtn.style.display='none';dot.className='dot dot-gray';statusText.style.color='var(--muted)';statusText.textContent='Class not started yet';btn.className='join-btn waiting';btn.disabled=true;btnIcon.className='fa fa-clock';btnLabel.textContent='Opens in '+fmtSec((-diff)-EARLY_SEC);countdown.textContent='Class scheduled at '+CLASS_TIME;return;}");
        out.println("  if(diff>=-EARLY_SEC&&diff<=0){windowPhase='live';lateNotice.style.display='none';dot.className='dot dot-green';statusText.style.color='var(--green)';statusText.textContent='Class is LIVE now!';countdown.textContent='⏱ Window closes in '+fmtSec(GRACE_SEC+(-diff));if(attendanceMarked){btn.className='join-btn done';btn.disabled=true;btnIcon.className='fa fa-circle-check';btnLabel.textContent='Attended ✓';rejoinBtn.style.display='block';}else{btn.className='join-btn active shake';btn.disabled=false;btnIcon.className='fa fa-video';btnLabel.textContent='Join Class Now';rejoinBtn.style.display='none';}if(!modalShownLive){modalShownLive=true;showModal('live','🟢 Class is Live!','Your class has started. Click Join Now to mark attendance.',true);showToast('success','fa-video','Class is live!');}return;}");
        out.println("  if(diff>0&&diff<=GRACE_SEC){windowPhase='late';lateNotice.style.display='block';dot.className='dot dot-orange';statusText.style.color='var(--orange)';statusText.textContent='Late join window open';const remaining=GRACE_SEC-diff;countdown.textContent='⏱ Late window closes in '+fmtSec(remaining);if(attendanceMarked){btn.className='join-btn done';btn.disabled=true;btnIcon.className='fa fa-circle-check';btnLabel.textContent='Attended ✓';rejoinBtn.style.display='block';}else{btn.className='join-btn late-join shake-orange';btn.disabled=false;btnIcon.className='fa fa-clock-rotate-left';btnLabel.textContent='Join Late — Attendance Counted';rejoinBtn.style.display='none';}if(!modalShownLate){modalShownLate=true;showModal('late','⏰ Late Join Open','Class started '+fmtSec(diff)+' ago. '+fmtSec(remaining)+' left to join.',true);showToast('warning','fa-clock-rotate-left','Late window open!');}return;}");
        out.println("  windowPhase='closed';lateNotice.style.display='none';rejoinBtn.style.display='none';if(attendanceMarked){btn.className='join-btn done';btn.disabled=true;btnIcon.className='fa fa-circle-check';btnLabel.textContent='Attended ✓';dot.className='dot dot-green';statusText.style.color='var(--green)';statusText.textContent='Attendance marked ✓';countdown.textContent='';}else{btn.className='join-btn closed';btn.disabled=true;btnIcon.className='fa fa-ban';btnLabel.textContent='Session Closed';dot.className='dot dot-red';statusText.style.color='var(--red)';statusText.textContent='Session ended';countdown.textContent='Watch recording in My Videos';}");
        out.println("}");

        out.println("function joinClass(){const btn=document.getElementById('joinBtn');if(btn.disabled||windowPhase==='before'||windowPhase==='closed')return;if(attendanceMarked){rejoinClass();return;}const isLate=windowPhase==='late';showModal(isLate?'late':'live',isLate?'⏰ Joining Late':'🟢 Join Class?',isLate?'You are joining late. Attendance will still be marked.':'Click Join Now to mark your attendance.',true);}");
        out.println("function rejoinClass(){if(G_LINK&&G_LINK!=='#')window.open(G_LINK,'_blank');else showToast('info','fa-link','No class link configured.');}");

        out.println("function confirmJoin(){closeModal();if(attendanceMarked){rejoinClass();return;}if(windowPhase==='before'||windowPhase==='closed'){showToast('danger','fa-ban','Join window is not open.');return;}document.getElementById('spinnerOverlay').style.display='flex';fetch('MarkAttendance',{method:'POST',headers:{'Content-Type':'application/x-www-form-urlencoded'},credentials:'same-origin'}).then(r=>r.json()).then(data=>{document.getElementById('spinnerOverlay').style.display='none';if(data.success||data.alreadyMarked){attendanceMarked=true;sessionStorage.setItem('attMarked_'+CLASS_TIME,'1');const total=data.totalAttendance?parseInt(data.totalAttendance):parseInt(document.getElementById('attendanceLive').textContent||'0')+1;updateAttendanceUI(total);document.getElementById('rejoinBtn').style.display='block';showToast(data.success?'success':'info','fa-circle-check',data.success?'Attendance marked!':'Already marked.');if(data.link&&data.link!=='#')window.open(data.link,'_blank');}else{showToast('danger','fa-triangle-exclamation',data.message||'Could not mark attendance.');}}).catch(err=>{document.getElementById('spinnerOverlay').style.display='none';showToast('danger','fa-triangle-exclamation','Network error.');});}");

        out.println("function showToast(type,icon,msg){const t=document.getElementById('toast');document.getElementById('toastIcon').className='fa '+icon;document.getElementById('toastMsg').textContent=msg;t.className='toast '+type;t.style.display='flex';setTimeout(()=>{t.style.display='none';},6000);}");
        out.println("function showModal(type,title,body,showJoin){const icon=document.getElementById('modalIcon');icon.className='modal-icon '+type;icon.innerHTML='<i class=\"fa '+(({live:'fa-video',late:'fa-clock-rotate-left',closed:'fa-ban'})[type]||'fa-info-circle')+'\">';document.getElementById('modalTitle').textContent=title;document.getElementById('modalBody').textContent=body;document.getElementById('modalGo').style.display=showJoin?'inline-block':'none';document.getElementById('modalOverlay').style.display='flex';}");
        out.println("function closeModal(){document.getElementById('modalOverlay').style.display='none';}");

        out.println("setInterval(checkClassTime,1000); checkClassTime();");

        out.println("</script></body></html>");
    }
}
