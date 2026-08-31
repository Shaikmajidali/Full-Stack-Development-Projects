//import java.io.IOException;
//import java.io.PrintWriter;
//import java.sql.Connection;
//import java.sql.Date;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.Timestamp;
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.List;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/Admin_Dashboot_Backend")
//public class Admin_Dashboot_Backend extends HttpServlet {
//
//    Model.Service dao = new Model.Service();
//
//    // =========================================================
//    //  GET  →  Render the full dashboard table
//    // =========================================================
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        response.setContentType("text/html;charset=UTF-8");
//        PrintWriter out = response.getWriter();
//
//        String deleted  = request.getParameter("deleted");
//        String errorMsg = request.getParameter("error");
//
//        try {
//
//            // ── 1. Fetch data, drain ResultSet into a List immediately ──
//            List<String[]> rows = new ArrayList<>();
//            ResultSet rs = dao.viewRegisterDetails();
//
//            if (rs != null) {
//                while (rs.next()) {
//
//                    String fullName   = nullSafe( rs.getString("FULL_NAME") );
//                    String email      = nullSafe( rs.getString("EMAIL") );
//                    String bookName   = nullSafe( rs.getString("BOOK_NAME") );
//
//                    // CREATED_AT → TIMESTAMP(6) in Oracle
//                    Timestamp ts = rs.getTimestamp("CREATED_AT");
//                    String createdAt  = (ts == null) ? "" : ts.toString();
//
//                    // RETURN_DATE → DATE in Oracle
//                    Date rd = rs.getDate("RETURN_DATE");
//                    String returnDate = (rd == null) ? "" : rd.toString();   // "yyyy-MM-dd"
//
//                    // EMAIL_SENT → NUMBER(1) in Oracle  ← must read as int, NOT as String
//                    int sentInt      = rs.getInt("EMAIL_SENT");              // safely returns 0 when NULL
//                    String emailSent = String.valueOf(sentInt);              // "1" or "0"
//
//                    rows.add(new String[]{ fullName, email, bookName, createdAt, returnDate, emailSent });
//                }
//                rs.close();
//            }
//
//            // ── 2. Compute summary counts ──
//            int  total        = rows.size();
//            long sentCount    = rows.stream().filter(r -> "1".equals(r[5])).count();
//            long overdueCount = rows.stream().filter(r -> isOverdue(r[4])).count();
//            long pendingCount = total - sentCount;
//
//            // =========================================================
//            //  HTML HEAD
//            // =========================================================
//            out.println("<!DOCTYPE html>");
//            out.println("<html lang='en'>");
//            out.println("<head>");
//            out.println("<meta charset='UTF-8'>");
//            out.println("<meta name='viewport' content='width=device-width,initial-scale=1'>");
//            out.println("<title>Admin Dashboard – BookStack</title>");
//            out.println("<link href='https://fonts.googleapis.com/css2?family=Inter:wght@300;400;500;600;700&display=swap' rel='stylesheet'>");
//
//            // =========================================================
//            //  CSS
//            // =========================================================
//            out.println("<style>");
//            out.println("*{box-sizing:border-box;margin:0;padding:0;}");
//            out.println("body{font-family:'Inter',Arial,sans-serif;background:#f0f4ff;color:#1e293b;min-height:100vh;}");
//
//            // navbar
//            out.println(".navbar{background:linear-gradient(135deg,#1e3a5f,#2d5986);padding:0 32px;height:64px;display:flex;align-items:center;justify-content:space-between;box-shadow:0 2px 16px rgba(30,58,95,0.3);}");
//            out.println(".navbar-brand{display:flex;align-items:center;gap:10px;color:#fff;font-size:1.2rem;font-weight:700;}");
//            out.println(".navbar-brand .ico{background:rgba(255,255,255,0.15);border-radius:8px;padding:5px 9px;}");
//            out.println(".navbar-sub{color:rgba(255,255,255,0.65);font-size:0.82rem;}");
//
//            // wrapper
//            out.println(".wrapper{max-width:1320px;margin:0 auto;padding:30px 22px;}");
//
//            // page header
//            out.println(".ph{display:flex;align-items:flex-end;justify-content:space-between;margin-bottom:26px;flex-wrap:wrap;gap:14px;}");
//            out.println(".ph h1{font-size:1.55rem;font-weight:700;color:#1e3a5f;}");
//            out.println(".ph p{font-size:0.85rem;color:#64748b;margin-top:3px;}");
//
//            // stats
//            out.println(".stats{display:grid;grid-template-columns:repeat(auto-fit,minmax(160px,1fr));gap:14px;margin-bottom:26px;}");
//            out.println(".sc{background:#fff;border-radius:14px;padding:18px 20px;box-shadow:0 1px 8px rgba(30,58,95,0.08);border-left:4px solid #e2e8f0;}");
//            out.println(".sc.blue{border-color:#3b82f6;} .sc.green{border-color:#22c55e;} .sc.red{border-color:#ef4444;} .sc.amber{border-color:#f59e0b;}");
//            out.println(".sn{font-size:1.85rem;font-weight:700;color:#1e3a5f;line-height:1;}");
//            out.println(".sl{font-size:0.76rem;color:#64748b;margin-top:5px;font-weight:500;text-transform:uppercase;letter-spacing:.04em;}");
//
//            // alerts
//            out.println(".alert{padding:11px 16px;border-radius:10px;margin-bottom:18px;font-size:0.87rem;font-weight:500;display:flex;align-items:center;gap:8px;}");
//            out.println(".alert-ok{background:#dcfce7;color:#166534;border:1px solid #bbf7d0;}");
//            out.println(".alert-err{background:#fee2e2;color:#991b1b;border:1px solid #fecaca;}");
//
//            // toolbar
//            out.println(".toolbar{display:flex;align-items:center;gap:12px;margin-bottom:16px;flex-wrap:wrap;}");
//            out.println(".sw{position:relative;flex:1;min-width:210px;}");
//            out.println(".sw svg{position:absolute;left:11px;top:50%;transform:translateY(-50%);opacity:.45;}");
//            out.println(".sb{width:100%;padding:9px 12px 9px 36px;border:1.5px solid #e2e8f0;border-radius:10px;font-size:0.88rem;font-family:inherit;background:#fff;color:#1e293b;transition:border-color .2s,box-shadow .2s;}");
//            out.println(".sb:focus{outline:none;border-color:#3b82f6;box-shadow:0 0 0 3px rgba(59,130,246,.12);}");
//            out.println(".rc{background:#1e3a5f;color:#fff;padding:6px 13px;border-radius:8px;font-size:0.8rem;font-weight:600;white-space:nowrap;}");
//
//            // table card
//            out.println(".tc{background:#fff;border-radius:16px;box-shadow:0 2px 16px rgba(30,58,95,0.09);overflow:hidden;}");
//            out.println(".tch{padding:16px 22px;border-bottom:1px solid #f1f5f9;display:flex;align-items:center;gap:8px;}");
//            out.println(".tch h3{font-size:0.92rem;font-weight:600;color:#1e3a5f;}");
//            out.println(".tscroll{overflow-x:auto;}");
//            out.println("table{width:100%;border-collapse:collapse;font-size:0.86rem;}");
//            out.println("thead th{background:#f8fafc;padding:12px 15px;text-align:left;font-size:0.73rem;font-weight:600;color:#64748b;text-transform:uppercase;letter-spacing:.06em;white-space:nowrap;border-bottom:1px solid #e2e8f0;}");
//            out.println("tbody td{padding:12px 15px;border-bottom:1px solid #f1f5f9;color:#334155;vertical-align:middle;}");
//            out.println("tbody tr:last-child td{border-bottom:none;}");
//            out.println("tbody tr:hover{background:#f8fafd;}");
//            out.println(".hide{display:none;}");
//
//            // avatar
//            out.println(".av{width:33px;height:33px;border-radius:50%;background:linear-gradient(135deg,#3b82f6,#1e3a5f);color:#fff;display:inline-flex;align-items:center;justify-content:center;font-weight:700;font-size:0.78rem;margin-right:9px;flex-shrink:0;}");
//            out.println(".nc{display:flex;align-items:center;}");
//
//            // badges
//            out.println(".badge{display:inline-flex;align-items:center;gap:4px;padding:3px 9px;border-radius:20px;font-size:0.73rem;font-weight:600;}");
//            out.println(".by{background:#dcfce7;color:#166534;} .bn{background:#fee2e2;color:#991b1b;}");
//            out.println(".dot{width:6px;height:6px;border-radius:50%;display:inline-block;}");
//            out.println(".dy{background:#22c55e;} .dn{background:#ef4444;}");
//
//            // chips / dates
//            out.println(".bk{background:#eff6ff;color:#1d4ed8;padding:3px 9px;border-radius:6px;font-size:0.78rem;font-weight:500;}");
//            out.println(".dt{color:#475569;font-size:0.8rem;}");
//            out.println(".ov{color:#ef4444;font-weight:600;font-size:0.8rem;}");
//
//            // delete button
//            out.println(".del{background:#fff0f0;color:#dc2626;border:1.5px solid #fecaca;padding:5px 13px;border-radius:8px;font-size:0.78rem;font-weight:600;cursor:pointer;font-family:inherit;transition:background .2s,transform .15s;display:inline-flex;align-items:center;gap:4px;white-space:nowrap;}");
//            out.println(".del:hover{background:#fee2e2;border-color:#f87171;transform:scale(1.04);}");
//            out.println(".del:active{transform:scale(0.97);}");
//
//            // empty state
//            out.println(".empty{text-align:center;padding:55px 20px;color:#94a3b8;}");
//            out.println(".empty p{margin-top:8px;font-size:0.88rem;}");
//
//            // footer
//            out.println(".foot{text-align:center;padding:22px;font-size:0.76rem;color:#94a3b8;}");
//
//            // modal
//            out.println(".mo{display:none;position:fixed;inset:0;background:rgba(15,23,42,.5);z-index:999;align-items:center;justify-content:center;backdrop-filter:blur(3px);}");
//            out.println(".mo.on{display:flex;}");
//            out.println(".mb{background:#fff;border-radius:16px;padding:26px;max-width:370px;width:90%;box-shadow:0 20px 60px rgba(0,0,0,.2);}");
//            out.println(".mb h3{font-size:1.05rem;font-weight:700;color:#1e293b;margin-bottom:7px;}");
//            out.println(".mbp{font-size:0.86rem;color:#64748b;line-height:1.6;margin-bottom:18px;}");
//            out.println(".mr{background:#f8fafc;border-radius:8px;padding:9px 13px;font-size:0.82rem;color:#334155;margin-bottom:18px;border-left:3px solid #ef4444;}");
//            out.println(".mbtns{display:flex;gap:9px;justify-content:flex-end;}");
//            out.println(".mc{padding:8px 18px;border-radius:8px;border:1.5px solid #e2e8f0;background:#fff;color:#64748b;font-size:0.86rem;font-weight:600;cursor:pointer;font-family:inherit;}");
//            out.println(".mc:hover{background:#f8fafc;}");
//            out.println(".mcd{padding:8px 18px;border-radius:8px;border:none;background:#dc2626;color:#fff;font-size:0.86rem;font-weight:600;cursor:pointer;font-family:inherit;}");
//            out.println(".mcd:hover{background:#b91c1c;}");
//            out.println("</style>");
//
//            // =========================================================
//            //  JS  (inline, runs after DOM is ready)
//            // =========================================================
//            out.println("<script>");
//
//            // live search
//            out.println("function doSearch(){");
//            out.println("  var q=document.getElementById('q').value.toLowerCase();");
//            out.println("  var trs=document.querySelectorAll('tbody tr');");
//            out.println("  var v=0;");
//            out.println("  trs.forEach(function(r){");
//            out.println("    var m=(r.getAttribute('data-s')||'').includes(q);");
//            out.println("    r.classList.toggle('hide',!m);");
//            out.println("    if(m)v++;");
//            out.println("  });");
//            out.println("  document.getElementById('rc').textContent=v+' record'+(v!==1?'s':'');");
//            out.println("}");
//
//            // open confirm modal
//            out.println("function askDel(n,b){");
//            out.println("  document.getElementById('mn').textContent=n;");
//            out.println("  document.getElementById('mbb').textContent=b;");
//            out.println("  document.getElementById('fn').value=n;");
//            out.println("  document.getElementById('bn').value=b;");
//            out.println("  document.getElementById('modal').classList.add('on');");
//            out.println("}");
//
//            // close modal
//            out.println("function closeMo(){document.getElementById('modal').classList.remove('on');}");
//
//            // close on overlay click
//            out.println("window.addEventListener('DOMContentLoaded',function(){");
//            out.println("  document.getElementById('modal').addEventListener('click',function(e){if(e.target===this)closeMo();});");
//            out.println("});");
//
//            out.println("</script>");
//            out.println("</head><body>");
//
//            // =========================================================
//            //  NAVBAR
//            // =========================================================
//            out.println("<nav class='navbar'>");
//            out.println("  <div class='navbar-brand'><span class='ico'>&#128218;</span> BookStack Admin</div>");
//            out.println("  <div class='navbar-sub'>Library Management System</div>");
//            out.println("</nav>");
//
//            out.println("<div class='wrapper'>");
//
//            // ── Page header ──
//            out.println("<div class='ph'><div><h1>Registered Records</h1><p>View and manage all borrower registrations</p></div></div>");
//
//            // ── Alert banners ──
//            if ("true".equals(deleted)) {
//                out.println("<div class='alert alert-ok'>&#10003; Record deleted successfully.</div>");
//            }
//            if (errorMsg != null && !errorMsg.isEmpty()) {
//                out.println("<div class='alert alert-err'>&#9888; Error: " + escHtml(errorMsg) + "</div>");
//            }
//
//            // ── Stats cards ──
//            out.println("<div class='stats'>");
//            out.println("  <div class='sc blue'><div class='sn'>"  + total        + "</div><div class='sl'>Total Records</div></div>");
//            out.println("  <div class='sc green'><div class='sn'>" + sentCount    + "</div><div class='sl'>Emails Sent</div></div>");
//            out.println("  <div class='sc red'><div class='sn'>"   + overdueCount + "</div><div class='sl'>Overdue Returns</div></div>");
//            out.println("  <div class='sc amber'><div class='sn'>" + pendingCount + "</div><div class='sl'>Emails Pending</div></div>");
//            out.println("</div>");
//
//            // ── Toolbar ──
//            out.println("<div class='toolbar'>");
//            out.println("  <div class='sw'>");
//            out.println("    <svg width='15' height='15' fill='none' stroke='#1e293b' stroke-width='2' viewBox='0 0 24 24'><circle cx='11' cy='11' r='8'/><path d='m21 21-4.35-4.35'/></svg>");
//            out.println("    <input id='q' class='sb' oninput='doSearch()' placeholder='Search name, book, email…'>");
//            out.println("  </div>");
//            out.println("  <div class='rc' id='rc'>" + total + " record" + (total != 1 ? "s" : "") + "</div>");
//            out.println("</div>");
//
//            // ── Table card ──
//            out.println("<div class='tc'>");
//            out.println("  <div class='tch'>");
//            out.println("    <svg width='15' height='15' fill='none' stroke='#1e3a5f' stroke-width='2' viewBox='0 0 24 24'><rect x='3' y='3' width='18' height='18' rx='2'/><path d='M3 9h18M9 21V9'/></svg>");
//            out.println("    <h3>Borrower Registry</h3>");
//            out.println("  </div>");
//            out.println("  <div class='tscroll'><table>");
//            out.println("    <thead><tr>");
//            out.println("      <th>#</th>");
//            out.println("      <th>Full Name</th>");
//            out.println("      <th>Email</th>");
//            out.println("      <th>Book Name</th>");
//            out.println("      <th>Registered On</th>");
//            out.println("      <th>Return Date</th>");
//            out.println("      <th>Email Sent</th>");
//            out.println("      <th>Action</th>");
//            out.println("    </tr></thead>");
//            out.println("    <tbody>");
//
//            if (rows.isEmpty()) {
//                out.println("<tr><td colspan='8'><div class='empty'>&#128218;<p>No records found.</p></div></td></tr>");
//            } else {
//                int i = 1;
//                for (String[] row : rows) {
//                    // row index: 0=fullName  1=email  2=bookName  3=createdAt  4=returnDate  5=emailSent
//                    String fullName   = row[0];
//                    String email      = row[1];
//                    String bookName   = row[2];
//                    String createdAt  = row[3];
//                    String returnDate = row[4];
//                    String emailSent  = row[5];   // "1" or "0"
//
//                    boolean sent    = "1".equals(emailSent);
//                    boolean overdue = isOverdue(returnDate);
//
//                    String badgeCls = sent    ? "badge by" : "badge bn";
//                    String dotCls   = sent    ? "dot dy"   : "dot dn";
//                    String badgeTxt = sent    ? "Yes"      : "No";
//                    String dateCls  = overdue ? "ov"       : "dt";
//
//                    String ini = initials(fullName);
//
//                    // data-s: lowercase search string, strip single-quotes to avoid breaking HTML attr
//                    String ds = (fullName + " " + email + " " + bookName + " " + badgeTxt)
//                                    .toLowerCase().replace("'", "");
//
//                    // safe for JS single-quoted onclick
//                    String jsName = fullName.replace("\\","\\\\").replace("'","\\'");
//                    String jsBook = bookName.replace("\\","\\\\").replace("'","\\'");
//
//                    out.println("<tr data-s='" + ds + "'>");
//                    out.println("  <td style='color:#94a3b8;font-size:0.78rem;'>" + i + "</td>");
//                    out.println("  <td><div class='nc'><div class='av'>" + ini + "</div>" + escHtml(fullName) + "</div></td>");
//                    out.println("  <td class='dt'>" + escHtml(email) + "</td>");
//                    out.println("  <td><span class='bk'>" + escHtml(bookName) + "</span></td>");
//                    out.println("  <td class='dt'>" + fmtDate(createdAt)  + "</td>");
//                    out.println("  <td class='" + dateCls + "'>" + fmtDate(returnDate) + (overdue ? " &#9888;" : "") + "</td>");
//                    out.println("  <td><span class='" + badgeCls + "'><span class='" + dotCls + "'></span> " + badgeTxt + "</span></td>");
//                    out.println("  <td><button class='del' onclick=\"askDel('" + jsName + "','" + jsBook + "')\">&#128465; Delete</button></td>");
//                    out.println("</tr>");
//                    i++;
//                }
//            }
//
//            out.println("    </tbody></table></div></div>"); // tbody / table / tscroll / tc
//
//            out.println("<div class='foot'>BookStack Library &mdash; Admin Panel</div>");
//            out.println("</div>"); // wrapper
//
//            // =========================================================
//            //  CONFIRM DELETE MODAL
//            // =========================================================
//            out.println("<div class='mo' id='modal'>");
//            out.println("  <div class='mb'>");
//            out.println("    <h3>&#128465; Confirm Delete</h3>");
//            out.println("    <p class='mbp'>This will permanently remove the record. This action cannot be undone.</p>");
//            out.println("    <div class='mr'>");
//            out.println("      <strong>Name:</strong> <span id='mn'></span><br>");
//            out.println("      <strong>Book:</strong> <span id='mbb'></span>");
//            out.println("    </div>");
//            out.println("    <form method='POST' action='Admin_Dashboot_Backend'>");
//            out.println("      <input type='hidden' name='fullName' id='fn'>");
//            out.println("      <input type='hidden' name='bookName' id='bn'>");
//            out.println("      <div class='mbtns'>");
//            out.println("        <button type='button' class='mc' onclick='closeMo()'>Cancel</button>");
//            out.println("        <button type='submit' class='mcd'>Yes, Delete</button>");
//            out.println("      </div>");
//            out.println("    </form>");
//            out.println("  </div>");
//            out.println("</div>");
//
//            out.println("</body></html>");
//
//        } catch (Exception e) {
//            e.printStackTrace(System.err);
//            out.println("<!DOCTYPE html><html><body style='font-family:monospace;padding:30px;background:#fff8f8'>");
//            out.println("<h2 style='color:#dc2626'>&#9888; Servlet Error</h2>");
//            out.println("<pre style='margin-top:12px;background:#fee2e2;padding:16px;border-radius:8px;'>" + escHtml(e.toString()) + "</pre>");
//            out.println("</body></html>");
//        }
//    }
//
//    // =========================================================
//    //  POST  →  Delete record then redirect to GET
//    // =========================================================
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        String fullName = request.getParameter("fullName");
//        String bookName = request.getParameter("bookName");
//
//        try {
//            Connection con = dao.DBConnection();
//
//            if (con == null) {
//                response.sendRedirect("Admin_Dashboot_Backend?error=Database+connection+failed");
//                return;
//            }
//
//            String sql = "DELETE FROM BOOKSTACK_LIBRARY WHERE FULL_NAME = ? AND BOOK_NAME = ?";
//            PreparedStatement ps = con.prepareStatement(sql);
//            ps.setString(1, fullName);
//            ps.setString(2, bookName);
//            ps.executeUpdate();
//            ps.close();
//            con.close();
//
//            response.sendRedirect("Admin_Dashboot_Backend?deleted=true");
//
//        } catch (Exception e) {
//            e.printStackTrace(System.err);
//            try {
//                String msg = (e.getMessage() != null) ? e.getMessage() : "Unknown error";
//                response.sendRedirect("Admin_Dashboot_Backend?error="
//                        + java.net.URLEncoder.encode(msg, "UTF-8"));
//            } catch (Exception ignore) { /* nothing more we can do */ }
//        }
//    }
//
//    // =========================================================
//    //  Private helpers  (no DB calls, no exceptions thrown)
//    // =========================================================
//
//    /** Up to 2 uppercase initials from a full name; "?" if blank. */
//    private String initials(String name) {
//        if (name == null || name.trim().isEmpty()) return "?";
//        String[] p = name.trim().split("\\s+");
//        if (p.length == 1) return p[0].substring(0, 1).toUpperCase();
//        return (p[0].substring(0, 1) + p[1].substring(0, 1)).toUpperCase();
//    }
//
//    /**
//     * Returns true when returnDate ("yyyy-MM-dd") is strictly before today.
//     * Returns false for blank / null / unparseable — never throws.
//     */
//    private boolean isOverdue(String returnDate) {
//        if (returnDate == null || returnDate.trim().isEmpty()) return false;
//        try {
//            return LocalDate.parse(returnDate.substring(0, 10)).isBefore(LocalDate.now());
//        } catch (Exception e) {
//            return false;
//        }
//    }
//
//    /** Display-format a raw date/timestamp string. Blank/null → "—". */
//    private String fmtDate(String raw) {
//        if (raw == null || raw.trim().isEmpty()) return "—";
//        return raw.length() > 16 ? raw.substring(0, 16) : raw;
//    }
//
//    /** Replaces Java null with empty string — avoids NPE in concatenation. */
//    private String nullSafe(String s) {
//        return (s == null) ? "" : s;
//    }
//
//    /** Escapes HTML special chars — prevents XSS in rendered output. */
//    private String escHtml(String s) {
//        if (s == null) return "";
//        return s.replace("&", "&amp;")
//                .replace("<", "&lt;")
//                .replace(">", "&gt;")
//                .replace("\"", "&quot;")
//                .replace("'", "&#39;");
//    }
//
//} // close of class

//---------------------------------------------------------------------------------------------------

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Admin_Dashboot_Backend")
public class Admin_Dashboot_Backend extends HttpServlet {

    Model.Service dao = new Model.Service();

    // =========================================================
    // GET
    // =========================================================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String deleted = request.getParameter("deleted");
        String errorMsg = request.getParameter("error");

        try {

            List<String[]> rows = new ArrayList<>();

            Connection con = dao.DBConnection();

            String sql = "SELECT ID, FULL_NAME, EMAIL, CREATED_AT, RETURN_DATE, BOOK_NAME, EMAIL_SENT "
                       + "FROM BOOKSTACK_LIBRARY";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                rows.add(new String[]{
                        rs.getString("ID"),
                        rs.getString("FULL_NAME"),
                        rs.getString("EMAIL"),
                        rs.getString("BOOK_NAME"),
                        String.valueOf(rs.getTimestamp("CREATED_AT")),
                        String.valueOf(rs.getDate("RETURN_DATE")),
                        String.valueOf(rs.getInt("EMAIL_SENT"))
                });
            }

            rs.close();
            ps.close();
            con.close();

            // ================= HTML =================
            out.println("<!DOCTYPE html><html><head><title>Admin Dashboard</title>");

            // ================= PROFESSIONAL CSS =================
            out.println("<style>");
            out.println("body{font-family:Arial;background:#eef2ff;margin:0;padding:0;}");
            out.println(".topbar{background:#1e3a5f;color:#fff;padding:15px 25px;font-size:20px;font-weight:bold;}");
            out.println(".container{padding:25px;}");
            out.println(".card{background:#fff;border-radius:12px;padding:15px;box-shadow:0 5px 15px rgba(0,0,0,0.1);}");

            out.println("table{width:100%;border-collapse:collapse;margin-top:15px;}");
            out.println("th{background:#1e3a5f;color:#fff;padding:12px;}");
            out.println("td{padding:10px;text-align:center;border-bottom:1px solid #ddd;}");
            out.println("tr:hover{background:#f1f5ff;}");

            out.println(".btn{padding:7px 12px;border:none;border-radius:6px;cursor:pointer;}");
            out.println(".delete{background:#dc2626;color:#fff;}");
            out.println(".delete:hover{background:#b91c1c;}");

            out.println(".success{background:#dcfce7;color:#166534;padding:10px;border-radius:6px;margin-bottom:10px;}");
            out.println(".error{background:#fee2e2;color:#991b1b;padding:10px;border-radius:6px;margin-bottom:10px;}");

            // MODAL
            out.println(".modal{display:none;position:fixed;top:0;left:0;width:100%;height:100%;background:rgba(0,0,0,0.5);}");
            out.println(".box{background:#fff;width:350px;margin:15% auto;padding:20px;border-radius:10px;text-align:center;}");
            out.println(".btnrow{margin-top:15px;display:flex;justify-content:space-between;}");
            out.println("</style>");

            // ================= JS =================
            out.println("<script>");

            out.println("function openDelete(id){");
            out.println(" document.getElementById('delId').value=id;");
            out.println(" document.getElementById('modal').style.display='block';");
            out.println("}");

            out.println("function closeModal(){");
            out.println(" document.getElementById('modal').style.display='none';");
            out.println("}");

            out.println("</script>");

            out.println("</head><body>");

            // TOPBAR
            out.println("<div class='topbar'>📚 Admin Dashboard</div>");

            out.println("<div class='container'>");

            if ("true".equals(deleted)) {
                out.println("<div class='success'>✔ Record Deleted Successfully</div>");
            }
            if (errorMsg != null) {
                out.println("<div class='error'>❌ " + errorMsg + "</div>");
            }

            out.println("<div class='card'>");

            out.println("<table>");
            out.println("<tr><th>ID</th><th>Name</th><th>Email</th><th>Book</th><th>Created</th><th>Return</th><th>Sent</th><th>Action</th></tr>");

            for (String[] r : rows) {

                out.println("<tr>");
                out.println("<td>" + r[0] + "</td>");
                out.println("<td>" + r[1] + "</td>");
                out.println("<td>" + r[2] + "</td>");
                out.println("<td>" + r[3] + "</td>");
                out.println("<td>" + r[4] + "</td>");
                out.println("<td>" + r[5] + "</td>");
                out.println("<td>" + ("1".equals(r[6]) ? "Yes" : "No") + "</td>");

                // 🔥 FIXED DELETE BUTTON
                out.println("<td><button class='btn delete' onclick='openDelete(" + r[0] + ")'>Delete</button></td>");

                out.println("</tr>");
            }

            out.println("</table>");
            out.println("</div>");

            // ================= MODAL =================
            out.println("<div id='modal' class='modal'>");
            out.println("<div class='box'>");
            out.println("<h3>Confirm Delete</h3>");
            out.println("<p>Are you sure you want to delete this record?</p>");

            out.println("<form method='POST'>");
            out.println("<input type='hidden' name='id' id='delId'>");

            out.println("<div class='btnrow'>");
            out.println("<button type='button' class='btn' onclick='closeModal()'>Cancel</button>");
            out.println("<button type='submit' class='btn delete'>Delete</button>");
            out.println("</div>");

            out.println("</form>");

            out.println("</div></div>");

            out.println("</div></body></html>");

        } catch (Exception e) {
            e.printStackTrace();
            out.println("Error: " + e.getMessage());
        }
    }

    // =========================================================
    // POST → DELETE (FIXED SAFE VERSION)
    // =========================================================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        System.out.println("DELETE ID = " + id);

        try {
            if (id == null || id.isEmpty()) {
                response.sendRedirect("Admin_Dashboot_Backend?error=Invalid+ID");
                return;
            }

            Connection con = dao.DBConnection();

            String sql = "DELETE FROM BOOKSTACK_LIBRARY WHERE ID = ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, Integer.parseInt(id));

            int rows = ps.executeUpdate();

            ps.close();
            con.close();

            if (rows > 0) {
                response.sendRedirect("Admin_Dashboot_Backend?deleted=true");
            } else {
                response.sendRedirect("Admin_Dashboot_Backend?error=Delete+failed");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("Admin_Dashboot_Backend?error=" + e.getMessage());
        }
    }

    // =========================================================
    // HELPERS (YOU ASKED TO INCLUDE)
    // =========================================================

    private String initials(String name) {
        if (name == null || name.trim().isEmpty()) return "?";
        String[] p = name.trim().split("\\s+");
        if (p.length == 1) return p[0].substring(0, 1).toUpperCase();
        return (p[0].substring(0, 1) + p[1].substring(0, 1)).toUpperCase();
    }

    private boolean isOverdue(String returnDate) {
        if (returnDate == null || returnDate.trim().isEmpty()) return false;
        try {
            return LocalDate.parse(returnDate.substring(0, 10)).isBefore(LocalDate.now());
        } catch (Exception e) {
            return false;
        }
    }

    private String fmtDate(String raw) {
        if (raw == null || raw.trim().isEmpty()) return "—";
        return raw.length() > 16 ? raw.substring(0, 16) : raw;
    }

    private String nullSafe(String s) {
        return (s == null) ? "" : s;
    }

    private String escHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}