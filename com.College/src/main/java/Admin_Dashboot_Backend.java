//import Model.Data;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.Base64;
//import java.util.List;
//
//@WebServlet("/Admin_Dashboot_Backend")
//public class Admin_Dashboot_Backend extends HttpServlet {
//
//    Model.Service dao = new Model.Service();
//
//    private String toBase64(byte[] bytes) {
//        if (bytes == null || bytes.length == 0) return "";
//        return Base64.getEncoder().encodeToString(bytes);
//    }
//
//    private String esc(Object val) {
//        if (val == null) return "";
//        return val.toString().replace("\\","\\\\").replace("'","\\'").replace("\n"," ").replace("\r","");
//    }
//
//    private String safe(Object val) {
//        if (val == null) return "";
//        return val.toString().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
//    }
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        response.setContentType("text/html;charset=UTF-8");
//        PrintWriter out = response.getWriter();
//
//        List<Data> students = dao.getAllStudents();
//
//        int paidCount = 0, unpaidCount = 0;
//        for (Data s : students) {
//            try {
//                double due = Double.parseDouble(s.getDUE() == null ? "0" : s.getDUE().trim());
//                if (due <= 0) paidCount++; else unpaidCount++;
//            } catch (NumberFormatException e) { unpaidCount++; }
//        }
//
//        out.println("<!DOCTYPE html><html lang='en'><head>");
//        out.println("<meta charset='UTF-8'>");
//        out.println("<meta name='viewport' content='width=device-width,initial-scale=1'>");
//        out.println("<title>Admin Dashboard</title>");
//        out.println("<link href='https://fonts.googleapis.com/css2?family=Orbitron:wght@600;900&family=Rajdhani:wght@400;500;600;700&display=swap' rel='stylesheet'>");
//
//        out.println("<style>");
//        out.println("*,*::before,*::after{margin:0;padding:0;box-sizing:border-box;}");
//        out.println(":root{--bg:#05080f;--panel:#0b1120;--panel2:#0e1628;--border:#1a2d50;--accent:#00c8ff;--accent2:#7b2fff;--gold:#ffd700;--text:#cde0ff;--muted:#5a7aa0;--success:#00e5a0;--danger:#ff3e5a;--warn:#ffb830;--glow:0 0 18px rgba(0,200,255,.45);--radius:14px;}");
//        out.println("html{scroll-behavior:smooth;}");
//        out.println("body{font-family:'Rajdhani',sans-serif;background:var(--bg);color:var(--text);display:flex;flex-direction:column;min-height:100vh;overflow-x:hidden;}");
//        out.println("body::before{content:'';position:fixed;inset:0;z-index:-2;background:radial-gradient(ellipse 80% 60% at 20% 10%,rgba(0,200,255,.07) 0%,transparent 60%),radial-gradient(ellipse 60% 50% at 80% 90%,rgba(123,47,255,.08) 0%,transparent 60%),var(--bg);}");
//        out.println("body::after{content:'';position:fixed;inset:0;z-index:-1;background-image:radial-gradient(circle,rgba(255,255,255,.35) 1px,transparent 1px);background-size:40px 40px;opacity:.18;animation:drift 120s linear infinite;}");
//        out.println("@keyframes drift{0%{background-position:0 0}100%{background-position:800px 600px}}");
//
//        /* navbar */
//        out.println(".navbar{display:flex;align-items:center;justify-content:space-between;padding:14px 30px;background:linear-gradient(90deg,rgba(0,200,255,.08),rgba(123,47,255,.08));border-bottom:1.5px solid var(--border);backdrop-filter:blur(12px);position:sticky;top:0;z-index:100;}");
//        out.println(".navbar-brand{font-family:'Orbitron',sans-serif;font-weight:900;font-size:1.4rem;background:linear-gradient(90deg,var(--accent),var(--accent2));-webkit-background-clip:text;-webkit-text-fill-color:transparent;letter-spacing:.08em;}");
//        out.println(".navbar-brand span{font-size:.75rem;display:block;font-weight:600;color:var(--muted);-webkit-text-fill-color:var(--muted);}");
//        out.println(".nav-badge{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;padding:5px 14px;border-radius:30px;font-family:'Orbitron',sans-serif;font-size:.72rem;letter-spacing:.1em;box-shadow:var(--glow);}");
//
//        /* layout */
//        out.println(".layout{display:flex;flex-direction:row;flex:1;min-height:calc(100vh - 62px);}");
//        out.println(".left{flex:1;min-width:0;padding:24px 22px;overflow-x:auto;}");
//        out.println(".right{width:360px;min-width:340px;flex-shrink:0;background:linear-gradient(160deg,var(--panel),var(--panel2));border-left:1.5px solid var(--border);height:calc(100vh - 62px);position:sticky;top:62px;overflow-y:auto;}");
//        out.println(".right::-webkit-scrollbar{width:4px;}.right::-webkit-scrollbar-track{background:var(--panel);}.right::-webkit-scrollbar-thumb{background:var(--border);border-radius:4px;}");
//
//        /* stats */
//        out.println(".stats-row{display:flex;gap:12px;margin-bottom:18px;flex-wrap:wrap;}");
//        out.println(".stat-card{flex:1;min-width:110px;background:linear-gradient(135deg,rgba(0,200,255,.07),rgba(123,47,255,.07));border:1px solid var(--border);border-radius:var(--radius);padding:12px 16px;text-align:center;transition:transform .25s,box-shadow .25s;}");
//        out.println(".stat-card:hover{transform:translateY(-4px);box-shadow:var(--glow);}");
//        out.println(".stat-card .val{font-family:'Orbitron',sans-serif;font-size:1.6rem;font-weight:900;background:linear-gradient(90deg,var(--accent),var(--accent2));-webkit-background-clip:text;-webkit-text-fill-color:transparent;}");
//        out.println(".stat-card .val.green{background:linear-gradient(90deg,var(--success),#00b8a0);-webkit-background-clip:text;}");
//        out.println(".stat-card .val.red{background:linear-gradient(90deg,var(--danger),#c0002a);-webkit-background-clip:text;}");
//        out.println(".stat-card .lbl{font-size:.72rem;color:var(--muted);margin-top:2px;letter-spacing:.06em;}");
//
//        /* search */
//        out.println(".search-bar{display:flex;gap:10px;margin-bottom:14px;flex-wrap:wrap;align-items:center;}");
//        out.println(".search-wrap{position:relative;flex:1;min-width:200px;}");
//        out.println(".search-wrap .ico{position:absolute;left:12px;top:50%;transform:translateY(-50%);width:16px;height:16px;fill:none;stroke:var(--muted);stroke-width:2;pointer-events:none;}");
//        out.println("#searchInput{width:100%;background:rgba(255,255,255,.04);border:1.5px solid var(--border);border-radius:10px;color:var(--text);padding:9px 12px 9px 38px;font-family:'Rajdhani',sans-serif;font-size:.92rem;outline:none;transition:border-color .2s;}");
//        out.println("#searchInput:focus{border-color:var(--accent);box-shadow:0 0 14px rgba(0,200,255,.22);}");
//        out.println("#searchInput::placeholder{color:var(--muted);}");
//        out.println(".filter-btns{display:flex;gap:7px;flex-wrap:wrap;}");
//        out.println(".fbtn{padding:7px 15px;border-radius:8px;border:1.5px solid var(--border);background:transparent;color:var(--muted);font-family:'Rajdhani',sans-serif;font-size:.82rem;font-weight:700;cursor:pointer;transition:all .2s;}");
//        out.println(".fbtn:hover{border-color:var(--accent);color:var(--accent);}");
//        out.println(".fbtn.active{background:linear-gradient(135deg,rgba(0,200,255,.14),rgba(123,47,255,.14));border-color:var(--accent);color:var(--accent);}");
//        out.println(".fbtn.paid-btn.active{background:rgba(0,229,160,.1);border-color:var(--success);color:var(--success);}");
//        out.println(".fbtn.unpaid-btn.active{background:rgba(255,62,90,.1);border-color:var(--danger);color:var(--danger);}");
//        out.println(".result-count{font-size:.76rem;color:var(--muted);margin-bottom:12px;}");
//        out.println(".result-count span{color:var(--accent);font-weight:700;}");
//        out.println(".section-title{font-family:'Orbitron',sans-serif;font-size:1rem;font-weight:600;color:var(--accent);letter-spacing:.1em;margin-bottom:16px;display:flex;align-items:center;gap:10px;}");
//        out.println(".section-title::before{content:'';display:block;width:4px;height:20px;background:linear-gradient(var(--accent),var(--accent2));border-radius:3px;}");
//
//        /* table */
//        out.println("table{width:100%;border-collapse:separate;border-spacing:0 5px;}");
//        out.println("thead tr{background:linear-gradient(90deg,rgba(0,200,255,.1),rgba(123,47,255,.1));}");
//        out.println("th{padding:11px 12px;font-family:'Orbitron',sans-serif;font-size:.58rem;letter-spacing:.13em;color:var(--accent);text-transform:uppercase;border-bottom:1.5px solid var(--border);white-space:nowrap;}");
//        out.println("tbody tr{background:linear-gradient(90deg,rgba(11,17,32,.9),rgba(14,22,40,.9));transition:all .2s ease;animation:rowFadeIn .45s ease both;}");
//        out.println("@keyframes rowFadeIn{from{opacity:0;transform:translateY(10px)}to{opacity:1;transform:translateY(0)}}");
//        out.println("tbody tr:hover{transform:scale(1.004);box-shadow:0 4px 20px rgba(0,200,255,.1);}");
//        out.println("tbody tr.hidden-row{display:none;}");
//        out.println("td{padding:10px 12px;font-size:.85rem;color:var(--text);vertical-align:middle;border-top:1px solid rgba(26,45,80,.5);border-bottom:1px solid rgba(26,45,80,.5);}");
//        out.println("td:first-child{border-left:1px solid rgba(26,45,80,.5);border-radius:10px 0 0 10px;}");
//        out.println("td:last-child{border-right:1px solid rgba(26,45,80,.5);border-radius:0 10px 10px 0;}");
//        out.println(".name-cell{cursor:pointer;color:var(--accent);font-weight:600;display:flex;align-items:center;gap:8px;transition:color .2s;}");
//        out.println(".name-cell:hover{color:var(--gold);}");
//        out.println(".avatar{width:32px;height:32px;border-radius:50%;object-fit:cover;border:2px solid var(--accent);flex-shrink:0;}");
//        out.println(".avatar-placeholder{width:32px;height:32px;border-radius:50%;background:linear-gradient(135deg,var(--accent2),var(--accent));display:flex;align-items:center;justify-content:center;font-family:'Orbitron',sans-serif;font-size:.62rem;color:#fff;font-weight:700;flex-shrink:0;}");
//        out.println(".fee-pill{display:inline-flex;align-items:center;gap:5px;padding:3px 10px;border-radius:20px;font-size:.74rem;font-weight:700;white-space:nowrap;}");
//        out.println(".fee-paid{background:rgba(0,229,160,.1);color:var(--success);border:1px solid rgba(0,229,160,.3);}");
//        out.println(".fee-unpaid{background:rgba(255,62,90,.1);color:var(--danger);border:1px solid rgba(255,62,90,.3);}");
//        out.println(".fee-pill::before{content:'';width:6px;height:6px;border-radius:50%;background:currentColor;display:block;}");
//        out.println(".notes-badge{background:rgba(123,47,255,.18);color:#b39dff;border:1px solid rgba(123,47,255,.35);padding:3px 10px;border-radius:20px;font-size:.74rem;max-width:130px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;display:inline-block;}");
//        out.println(".no-file{color:var(--muted);font-size:.76rem;}");
//        out.println(".btn-memo{display:inline-flex;align-items:center;gap:5px;background:rgba(0,200,255,.08);border:1px solid rgba(0,200,255,.28);color:var(--accent);padding:4px 10px;border-radius:7px;font-family:'Rajdhani',sans-serif;font-size:.77rem;font-weight:600;text-decoration:none;transition:all .2s;}");
//        out.println(".btn-memo:hover{background:rgba(0,200,255,.2);transform:scale(1.05);}");
//        out.println(".btn-memo svg{width:12px;height:12px;}");
//        out.println(".tbl-photo{width:40px;height:40px;border-radius:8px;object-fit:cover;border:1.5px solid var(--border);cursor:zoom-in;transition:transform .25s;}");
//        out.println(".tbl-photo:hover{transform:scale(2.8);z-index:50;position:relative;border-color:var(--accent);}");
//        out.println("tr.active-row{box-shadow:0 0 0 2px var(--accent) inset !important;background:linear-gradient(90deg,rgba(0,200,255,.07),rgba(123,47,255,.07)) !important;}");
//
//        /* ── RIGHT PANEL: EMPTY STATE ── */
//        out.println(".empty-state{padding:50px 20px;text-align:center;color:var(--muted);}");
//        out.println(".empty-state svg{width:44px;height:44px;stroke:var(--border);margin:0 auto 14px;display:block;}");
//        out.println(".empty-state p{font-size:.82rem;line-height:1.6;}");
//
//        /* ── RIGHT PANEL: STUDENT HEADER ── */
//        out.println(".stu-header{padding:16px 18px 14px;border-bottom:1px solid var(--border);display:flex;align-items:center;gap:12px;}");
//        out.println(".stu-avatar{width:52px;height:52px;border-radius:50%;object-fit:cover;border:2px solid var(--accent);box-shadow:var(--glow);flex-shrink:0;}");
//        out.println(".stu-avatar-ph{width:52px;height:52px;border-radius:50%;background:linear-gradient(135deg,var(--accent2),var(--accent));display:flex;align-items:center;justify-content:center;font-family:'Orbitron',sans-serif;font-size:.82rem;color:#fff;font-weight:700;flex-shrink:0;}");
//        out.println(".stu-info{flex:1;min-width:0;}");
//        out.println(".stu-name{font-family:'Orbitron',sans-serif;font-size:.84rem;font-weight:700;color:var(--text);white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}");
//        out.println(".stu-sub{font-size:.72rem;color:var(--muted);margin-top:3px;}");
//        out.println(".att-badge{text-align:right;flex-shrink:0;}");
//        out.println(".att-badge .ab-lbl{font-size:.6rem;color:var(--muted);display:block;}");
//        out.println(".att-badge .ab-val{font-family:'Orbitron',sans-serif;font-size:1.05rem;font-weight:700;color:var(--accent);}");
//
//        /* ── RIGHT PANEL: COLLAPSIBLE SECTIONS ── */
//        out.println(".sec{border-bottom:1px solid var(--border);}");
//        out.println(".sec:last-of-type{border-bottom:none;}");
//        out.println(".sec-btn{width:100%;background:none;border:none;padding:14px 18px;display:flex;align-items:center;justify-content:space-between;cursor:pointer;color:var(--text);font-family:'Rajdhani',sans-serif;font-size:.9rem;font-weight:600;letter-spacing:.04em;transition:background .18s;}");
//        out.println(".sec-btn:hover{background:rgba(255,255,255,.03);}");
//        out.println(".sec-btn.sec-open{background:rgba(0,200,255,.04);}");
//        out.println(".sec-left{display:flex;align-items:center;gap:10px;}");
//        out.println(".sec-ico{width:28px;height:28px;border-radius:8px;display:flex;align-items:center;justify-content:center;flex-shrink:0;}");
//        out.println(".ico-fee{background:rgba(0,200,255,.14);}");
//        out.println(".ico-sem{background:rgba(123,47,255,.14);}");
//        out.println(".ico-note{background:rgba(0,229,160,.14);}");
//        out.println(".sec-chevron{width:15px;height:15px;fill:none;stroke:var(--muted);stroke-width:2;stroke-linecap:round;stroke-linejoin:round;transition:transform .28s ease;flex-shrink:0;}");
//        out.println(".sec-chevron.chev-open{transform:rotate(180deg);}");
//        out.println(".sec-body{overflow:hidden;max-height:0;transition:max-height .38s cubic-bezier(.4,0,.2,1);}");
//        out.println(".sec-body.sec-body-open{max-height:800px;}");
//        out.println(".sec-inner{padding:4px 18px 16px;}");
//
//        /* ── FEE CARDS ── */
//        out.println(".fee3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:8px;margin-bottom:13px;}");
//        out.println(".f3c{border-radius:10px;padding:9px 6px;text-align:center;border:1px solid var(--fc-border);position:relative;overflow:hidden;}");
//        out.println(".f3c::after{content:'';position:absolute;inset:0;background:var(--fc-color);opacity:.06;pointer-events:none;}");
//        out.println(".f3v{font-family:'Orbitron',sans-serif;font-size:.72rem;font-weight:700;color:var(--fc-color);white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}");
//        out.println(".f3l{font-size:.6rem;color:var(--muted);text-transform:uppercase;letter-spacing:.07em;margin-top:2px;}");
//
//        /* ── PROGRESS BARS ── */
//        out.println(".bw{margin-bottom:9px;}");
//        out.println(".bm{display:flex;justify-content:space-between;font-size:.7rem;color:var(--muted);margin-bottom:4px;}");
//        out.println(".bm strong{color:var(--text);font-weight:600;}");
//        out.println(".bb{height:5px;border-radius:3px;background:rgba(255,255,255,.06);overflow:hidden;}");
//        out.println(".bf{height:100%;border-radius:3px;transition:width .65s cubic-bezier(.4,0,.2,1);}");
//        out.println(".bf-green{background:linear-gradient(90deg,var(--success),#00c88e);}");
//        out.println(".bf-red{background:linear-gradient(90deg,var(--danger),#c00025);}");
//        out.println(".bf-blue{background:linear-gradient(90deg,var(--accent2),var(--accent));}");
//
//        /* ── FIELD INPUTS ── */
//        out.println(".fg2{display:grid;grid-template-columns:1fr 1fr;gap:8px;margin-top:10px;}");
//        out.println(".fg3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:8px;margin-top:10px;}");
//        out.println(".fi{display:flex;flex-direction:column;gap:3px;}");
//        out.println(".fi label{font-size:.65rem;color:var(--muted);letter-spacing:.07em;text-transform:uppercase;}");
//        out.println(".fi input{background:rgba(255,255,255,.04);border:1.5px solid var(--border);border-radius:8px;color:var(--text);padding:7px 9px;font-family:'Rajdhani',sans-serif;font-size:.85rem;outline:none;width:100%;transition:border-color .2s,box-shadow .2s;}");
//        out.println(".fi input:focus{border-color:var(--accent);box-shadow:0 0 8px rgba(0,200,255,.18);}");
//
//        /* ── SEMESTER CARDS ── */
//        out.println(".sem2{display:grid;grid-template-columns:1fr 1fr;gap:8px;margin-bottom:10px;}");
//        out.println(".sc{background:rgba(255,255,255,.025);border:1px solid var(--border);border-radius:9px;padding:9px 10px;transition:border-color .2s;}");
//        out.println(".sc.has{border-color:rgba(123,47,255,.4);}");
//        out.println(".sl{font-size:.6rem;color:var(--muted);letter-spacing:.08em;text-transform:uppercase;margin-bottom:4px;}");
//        out.println(".sv{font-family:'Orbitron',sans-serif;font-size:.92rem;font-weight:700;color:var(--text);}");
//        out.println(".sv.na{font-family:'Rajdhani',sans-serif;font-size:.76rem;color:var(--muted);}");
//        out.println(".sb{height:3px;border-radius:2px;background:rgba(255,255,255,.07);margin-top:6px;overflow:hidden;}");
//        out.println(".sbf{height:100%;border-radius:2px;background:linear-gradient(90deg,var(--accent2),var(--accent));transition:width .5s ease;}");
//        out.println(".sem-best{display:flex;justify-content:space-between;padding:7px 10px;background:rgba(123,47,255,.08);border:1px solid rgba(123,47,255,.2);border-radius:9px;font-size:.75rem;margin-bottom:9px;}");
//        out.println(".sem-best span:last-child{color:var(--accent);font-weight:600;}");
//
//        /* ── NOTES ── */
//        out.println(".notes-view{background:rgba(0,229,160,.05);border:1px solid rgba(0,229,160,.2);border-radius:10px;padding:10px 12px;font-size:.84rem;color:var(--text);line-height:1.6;margin-bottom:9px;min-height:48px;word-break:break-word;}");
//        out.println(".notes-view.nv-empty{color:var(--muted);font-style:italic;font-size:.78rem;}");
//        out.println(".notes-edit-area{width:100%;background:rgba(255,255,255,.04);border:1.5px solid var(--border);border-radius:9px;color:var(--text);padding:9px 11px;font-family:'Rajdhani',sans-serif;font-size:.86rem;line-height:1.55;resize:vertical;outline:none;min-height:80px;transition:border-color .2s,box-shadow .2s;}");
//        out.println(".notes-edit-area:focus{border-color:var(--success);box-shadow:0 0 8px rgba(0,229,160,.18);}");
//        out.println(".notes-hint{font-size:.65rem;color:var(--muted);margin-top:5px;display:flex;align-items:center;gap:4px;}");
//        out.println(".notes-hint span:last-child{margin-left:auto;}");
//
//        /* ── ACTION BUTTONS ── */
//        out.println(".btn-row2{display:flex;gap:8px;padding:14px 18px 16px;}");
//        out.println(".btn2{flex:1;padding:11px;border:none;border-radius:10px;font-family:'Orbitron',sans-serif;font-size:.66rem;font-weight:600;letter-spacing:.1em;cursor:pointer;transition:all .22s;}");
//        out.println(".btn2:disabled{opacity:.45;cursor:not-allowed;transform:none !important;}");
//        out.println(".btn2-update{background:linear-gradient(135deg,var(--accent),var(--accent2));color:#fff;box-shadow:var(--glow);}");
//        out.println(".btn2-update:hover{transform:translateY(-2px);box-shadow:0 0 26px rgba(0,200,255,.6);}");
//        out.println(".btn2-delete{flex:none;padding:11px 16px;background:linear-gradient(135deg,var(--danger),#a80029);color:#fff;}");
//        out.println(".btn2-delete:hover{transform:translateY(-2px);box-shadow:0 0 22px rgba(255,62,90,.55);}");
//        out.println(".btn2:active{transform:scale(.97);}");
//
//        /* toast */
//        out.println("#toast{position:fixed;bottom:26px;right:26px;z-index:9999;background:linear-gradient(135deg,var(--panel),var(--panel2));border:1.5px solid var(--accent);border-radius:12px;padding:12px 20px;color:var(--text);font-family:'Rajdhani',sans-serif;font-size:.9rem;box-shadow:var(--glow);display:none;}");
//
//        /* modal */
//        out.println("#modal{display:none;position:fixed;inset:0;z-index:500;background:rgba(0,0,0,.85);backdrop-filter:blur(8px);align-items:center;justify-content:center;}");
//        out.println("#modal.open{display:flex;}");
//        out.println("#modal img{max-width:88vw;max-height:80vh;border-radius:14px;border:2px solid var(--accent);}");
//        out.println("#modal-close{position:fixed;top:18px;right:22px;background:var(--danger);color:#fff;border:none;width:36px;height:36px;border-radius:50%;font-size:1rem;cursor:pointer;z-index:501;}");
//        out.println("</style>");
//
//        /* ═══════════ JS ═══════════ */
//        out.println("<script>");
//
//        out.println("function showToast(msg,ok){");
//        out.println("  var t=document.getElementById('toast');");
//        out.println("  t.textContent=msg;t.style.borderColor=ok?'var(--success)':'var(--danger)';");
//        out.println("  t.style.display='block';setTimeout(function(){t.style.display='none';},3200);");
//        out.println("}");
//
//        /* toggleSec — open/close a collapsible section */
//        out.println("function toggleSec(id){");
//        out.println("  var body=document.getElementById(id);");
//        out.println("  var btn=body.previousElementSibling;");
//        out.println("  var chev=btn.querySelector('.sec-chevron');");
//        out.println("  var isOpen=body.classList.contains('sec-body-open');");
//        out.println("  if(isOpen){");
//        out.println("    body.classList.remove('sec-body-open');");
//        out.println("    chev.classList.remove('chev-open');");
//        out.println("    btn.classList.remove('sec-open');");
//        out.println("  } else {");
//        out.println("    body.classList.add('sec-body-open');");
//        out.println("    chev.classList.add('chev-open');");
//        out.println("    btn.classList.add('sec-open');");
//        out.println("    if(id==='sec-fee') triggerBars();");
//        out.println("    if(id==='sec-sem') triggerSemBars();");
//        out.println("  }");
//        out.println("}");
//
//        /* triggerBars — animate fee/attendance bars */
//        out.println("function triggerBars(){");
//        out.println("  setTimeout(function(){");
//        out.println("    var fN=parseFloat(document.getElementById('fee').value)||0;");
//        out.println("    var pN=parseFloat(document.getElementById('paid').value)||0;");
//        out.println("    var dN=parseFloat(document.getElementById('due').value)||0;");
//        out.println("    var aN=Math.min(100,parseFloat(document.getElementById('att').value)||0);");
//        out.println("    var pct=fN>0?Math.min(100,Math.round(pN/fN*100)):0;");
//        out.println("    document.getElementById('bfp').style.width=pct+'%';");
//        out.println("    document.getElementById('bfd').style.width=(100-pct)+'%';");
//        out.println("    document.getElementById('bfa').style.width=aN+'%';");
//        out.println("    document.getElementById('lbp').textContent=pct+'%';");
//        out.println("    document.getElementById('lbd').textContent=(100-pct)+'%';");
//        out.println("    document.getElementById('lba').textContent=aN+'%';");
//        out.println("    document.getElementById('fc-total').textContent=fN>0?'\\u20B9'+fN.toLocaleString('en-IN'):'\\u2014';");
//        out.println("    document.getElementById('fc-paid2').textContent=pN>0?'\\u20B9'+pN.toLocaleString('en-IN'):'\\u2014';");
//        out.println("    document.getElementById('fc-due2').textContent=dN>0?'\\u20B9'+dN.toLocaleString('en-IN'):'\\u2014';");
//        out.println("  },60);");
//        out.println("}");
//
//        /* triggerSemBars — populate semester visual cards */
//        out.println("function triggerSemBars(){");
//        out.println("  setTimeout(function(){");
//        out.println("    var best=-1,bestIdx=0;");
//        out.println("    for(var i=1;i<=6;i++){");
//        out.println("      var v=document.getElementById('s'+i).value.trim();");
//        out.println("      var item=document.getElementById('scard'+i);");
//        out.println("      var vEl=item.querySelector('.sv');");
//        out.println("      var bEl=item.querySelector('.sbf');");
//        out.println("      var isEmpty=(v===''||v==='null');");
//        out.println("      if(!isEmpty){");
//        out.println("        var n=parseFloat(v);");
//        out.println("        var bp=isNaN(n)?50:(n>10?Math.min(100,n):Math.min(100,n*10));");
//        out.println("        vEl.textContent=v;vEl.className='sv';bEl.style.width=bp+'%';");
//        out.println("        item.classList.add('has');");
//        out.println("        if(!isNaN(n)&&n>best){best=n;bestIdx=i;}");
//        out.println("      } else {");
//        out.println("        vEl.textContent='N/A';vEl.className='sv na';bEl.style.width='0%';");
//        out.println("        item.classList.remove('has');");
//        out.println("      }");
//        out.println("    }");
//        out.println("    var bEl=document.getElementById('sem-best-txt');");
//        out.println("    bEl.textContent=best>=0?('SEM '+bestIdx+' \\u2014 '+best+(best<=10?' CGPA':'%')):'\\u2014';");
//        out.println("  },60);");
//        out.println("}");
//
//        /* updateNotesView — sync readonly notes display */
//        out.println("function updateNotesView(){");
//        out.println("  var v=document.getElementById('notes').value.trim();");
//        out.println("  var el=document.getElementById('notes-view');");
//        out.println("  if(v){el.textContent=v;el.className='notes-view';}");
//        out.println("  else{el.textContent='No notes added yet.';el.className='notes-view nv-empty';}");
//        out.println("}");
//
//        out.println("function updateNotesChar(){");
//        out.println("  document.getElementById('notes-char').textContent=document.getElementById('notes').value.length+' chars';");
//        out.println("}");
//
//        /* loadStudent — called when a table row is clicked */
//        out.println("function loadStudent(email,name,roll,college,fee,due,paid,att,s1,s2,s3,s4,s5,s6,notes,photoB64,el){");
//        out.println("  document.getElementById('email').value=email||'';");
//        out.println("  document.getElementById('name').value=name||'';");
//        out.println("  document.getElementById('college').value=college||'';");
//        out.println("  document.getElementById('roll').value=roll||'';");
//        out.println("  document.getElementById('fee').value=fee||'';");
//        out.println("  document.getElementById('due').value=due||'';");
//        out.println("  document.getElementById('paid').value=paid||'';");
//        out.println("  document.getElementById('att').value=att||'';");
//        out.println("  document.getElementById('s1').value=s1||'';");
//        out.println("  document.getElementById('s2').value=s2||'';");
//        out.println("  document.getElementById('s3').value=s3||'';");
//        out.println("  document.getElementById('s4').value=s4||'';");
//        out.println("  document.getElementById('s5').value=s5||'';");
//        out.println("  document.getElementById('s6').value=s6||'';");
//        out.println("  document.getElementById('notes').value=notes||'';");
//
//        /* update student header */
//        out.println("  document.getElementById('disp-name').textContent=name||'\\u2014';");
//        out.println("  document.getElementById('disp-roll').textContent=roll||'\\u2014';");
//        out.println("  document.getElementById('disp-college').textContent=college||'';");
//        out.println("  var aN2=parseFloat(att)||0;");
//        out.println("  document.getElementById('disp-att').textContent=aN2>0?aN2+'%':'\\u2014';");
//
//        /* avatar */
//        out.println("  var ph=document.getElementById('photo-placeholder');");
//        out.println("  ph.textContent=name&&name.length>0?name.trim()[0].toUpperCase():'?';");
//        out.println("  var prev=document.getElementById('form-photo');");
//        out.println("  if(photoB64&&photoB64.length>10){prev.src='data:image/jpeg;base64,'+photoB64;prev.style.display='block';ph.style.display='none';}");
//        out.println("  else{prev.style.display='none';ph.style.display='flex';}");
//
//        /* show card, hide empty state */
//        out.println("  document.getElementById('empty-state').style.display='none';");
//        out.println("  document.getElementById('stu-card').style.display='block';");
//
//        /* refresh open sections */
//        out.println("  if(document.getElementById('sec-fee').classList.contains('sec-body-open')) triggerBars();");
//        out.println("  if(document.getElementById('sec-sem').classList.contains('sec-body-open')) triggerSemBars();");
//        out.println("  updateNotesView();");
//        out.println("  updateNotesChar();");
//
//        /* highlight row */
//        out.println("  document.querySelectorAll('tbody tr').forEach(function(r){r.classList.remove('active-row');});");
//        out.println("  if(el) el.closest('tr').classList.add('active-row');");
//        out.println("  document.querySelector('.right').scrollTop=0;");
//        out.println("  showToast('\\u270F Editing: '+name,true);");
//        out.println("}");
//
//        /* updateStudent */
//        out.println("function updateStudent(){");
//        out.println("  var emailVal=document.getElementById('email').value;");
//        out.println("  if(!emailVal||emailVal.trim()===''){showToast('\\u26A0 Select a student first.',false);return;}");
//        out.println("  var form=new URLSearchParams();");
//        out.println("  ['email','name','college','roll','fee','due','paid','att','s1','s2','s3','s4','s5','s6','notes'].forEach(function(id){form.append(id,document.getElementById(id).value);});");
//        out.println("  var btn=document.querySelector('.btn2-update');btn.textContent='SAVING\\u2026';btn.disabled=true;");
//        out.println("  fetch('UpdateStudent_Backend',{method:'POST',body:form})");
//        out.println("    .then(function(r){return r.text();})");
//        out.println("    .then(function(msg){showToast('\\u2705 '+msg,true);btn.textContent='UPDATE';btn.disabled=false;})");
//        out.println("    .catch(function(){showToast('\\u274C Update failed',false);btn.textContent='UPDATE';btn.disabled=false;});");
//        out.println("}");
//
//        /* deleteStudent */
//        out.println("function deleteStudent(){");
//        out.println("  var emailVal=document.getElementById('email').value;");
//        out.println("  if(!emailVal||emailVal.trim()===''){showToast('\\u26A0 Select a student first.',false);return;}");
//        out.println("  if(!confirm('Delete this student permanently?')) return;");
//        out.println("  var form=new URLSearchParams();form.append('email',emailVal);");
//        out.println("  var btn=document.querySelector('.btn2-delete');btn.textContent='DELETING\\u2026';btn.disabled=true;");
//        out.println("  fetch('DeleteStudent_Backend',{method:'POST',body:form})");
//        out.println("    .then(function(r){return r.text();})");
//        out.println("    .then(function(msg){showToast('\\uD83D\\uDDD1 '+msg,true);setTimeout(function(){location.reload();},900);})");
//        out.println("    .catch(function(){showToast('\\u274C Delete failed',false);btn.textContent='DELETE';btn.disabled=false;});");
//        out.println("}");
//
//        /* openPhoto modal */
//        out.println("function openPhoto(src){document.getElementById('modal-img').src=src;document.getElementById('modal').classList.add('open');}");
//
//        /* search + filter */
//        out.println("var activeFilter='all';");
//        out.println("function applySearch(){");
//        out.println("  var q=document.getElementById('searchInput').value.toLowerCase().trim();");
//        out.println("  var rows=document.querySelectorAll('tbody tr[data-name]');");
//        out.println("  var vis=0;");
//        out.println("  rows.forEach(function(tr){");
//        out.println("    var n=(tr.dataset.name||'').toLowerCase();");
//        out.println("    var e=(tr.dataset.email||'').toLowerCase();");
//        out.println("    var fs=tr.dataset.feestatus||'';");
//        out.println("    var mQ=!q||(n.indexOf(q)>=0||e.indexOf(q)>=0);");
//        out.println("    var mF=activeFilter==='all'||(activeFilter==='paid'&&fs==='paid')||(activeFilter==='unpaid'&&fs==='unpaid');");
//        out.println("    if(mQ&&mF){tr.classList.remove('hidden-row');vis++;}else tr.classList.add('hidden-row');");
//        out.println("  });");
//        out.println("  document.getElementById('result-count').innerHTML='Showing <span>'+vis+'</span> of <span>'+rows.length+'</span> students';");
//        out.println("}");
//        out.println("function setFilter(f,el){activeFilter=f;document.querySelectorAll('.fbtn').forEach(function(b){b.classList.remove('active');});el.classList.add('active');applySearch();}");
//
//        out.println("document.addEventListener('DOMContentLoaded',function(){");
//        out.println("  document.getElementById('searchInput').addEventListener('input',applySearch);");
//        out.println("  document.getElementById('notes').addEventListener('input',function(){updateNotesView();updateNotesChar();});");
//        out.println("  document.getElementById('modal').addEventListener('click',function(e){if(e.target===e.currentTarget)document.getElementById('modal').classList.remove('open');});");
//        out.println("  document.getElementById('modal-close').addEventListener('click',function(){document.getElementById('modal').classList.remove('open');});");
//        out.println("  applySearch();");
//        out.println("});");
//        out.println("</script>");
//        out.println("</head><body>");
//
//        /* ═══════ NAVBAR ═══════ */
//        out.println("<nav class='navbar'>");
//        out.println("  <div class='navbar-brand'>EDUSYNC<span>Admin Command Center</span></div>");
//        out.println("  <span class='nav-badge'>&#9679; LIVE</span>");
//        out.println("</nav>");
//
//        out.println("<div class='layout'>");
//
//        /* ═══════ LEFT — TABLE ═══════ */
//        out.println("<div class='left'>");
//        out.println("<div class='stats-row'>");
//        out.println("  <div class='stat-card'><div class='val'>" + students.size() + "</div><div class='lbl'>Total Students</div></div>");
//        out.println("  <div class='stat-card'><div class='val green'>" + paidCount + "</div><div class='lbl'>Fee Paid</div></div>");
//        out.println("  <div class='stat-card'><div class='val red'>" + unpaidCount + "</div><div class='lbl'>Fee Due</div></div>");
//        out.println("</div>");
//
//        out.println("<div class='search-bar'>");
//        out.println("  <div class='search-wrap'>");
//        out.println("    <svg class='ico' viewBox='0 0 24 24'><circle cx='11' cy='11' r='8'/><line x1='21' y1='21' x2='16.65' y2='16.65'/></svg>");
//        out.println("    <input id='searchInput' type='text' placeholder='Search by name or email&#8230;'>");
//        out.println("  </div>");
//        out.println("  <div class='filter-btns'>");
//        out.println("    <button class='fbtn active' onclick=\"setFilter('all',this)\">All</button>");
//        out.println("    <button class='fbtn paid-btn' onclick=\"setFilter('paid',this)\">&#10003; Paid</button>");
//        out.println("    <button class='fbtn unpaid-btn' onclick=\"setFilter('unpaid',this)\">&#10007; Due</button>");
//        out.println("  </div>");
//        out.println("</div>");
//        out.println("<div class='result-count' id='result-count'>Showing <span>" + students.size() + "</span> of <span>" + students.size() + "</span> students</div>");
//        out.println("<div class='section-title'>All Students</div>");
//
//        out.println("<table><thead><tr>");
//        out.println("  <th>Student</th><th>Roll</th><th>Phone</th><th>Email</th>");
//        out.println("  <th>College</th><th>Fee Status</th><th>Notes</th><th>Memo</th><th>Photo</th>");
//        out.println("</tr></thead><tbody>");
//
//        int rowIdx = 0;
//        for (Data s : students) {
//            String photoB64 = toBase64(s.getPHOTO_BYTES());
//            String memoB64  = toBase64(s.getMEMO_BYTES());
//            String initials = (s.getSTUDENT_NAME() != null && !s.getSTUDENT_NAME().isEmpty())
//                              ? s.getSTUDENT_NAME().trim().substring(0,1).toUpperCase() : "?";
//            String notesVal = (s.getNOTES() == null ? "" : s.getNOTES().trim());
//            double dueNum = 0;
//            try { dueNum = Double.parseDouble(s.getDUE() == null ? "0" : s.getDUE().trim()); } catch (Exception ignored) {}
//            boolean feePaid = dueNum <= 0;
//            String feeStatus = feePaid ? "paid" : "unpaid";
//
//            // college param added between roll and fee
//            String jsCall = "loadStudent('"
//                + esc(s.getEMAIL())          + "','"
//                + esc(s.getSTUDENT_NAME())   + "','"
//                + esc(s.getROLL_NO())         + "','"
//                + esc(s.getCOLLEGE())         + "','"
//                + esc(s.getFEE())             + "','"
//                + esc(s.getDUE())             + "','"
//                + esc(s.getPADEFEE())         + "','"
//                + esc(s.getATTENDANCE())      + "','"
//                + esc(s.getSEM1())            + "','"
//                + esc(s.getSEM2())            + "','"
//                + esc(s.getSEM3())            + "','"
//                + esc(s.getSEM4())            + "','"
//                + esc(s.getSEM5())            + "','"
//                + esc(s.getSEM6())            + "','"
//                + esc(notesVal)               + "','"
//                + photoB64                    + "',this)";
//
//            out.println("<tr style='animation-delay:" + (rowIdx * 0.035) + "s' "
//                + "data-name='" + esc(s.getSTUDENT_NAME()) + "' "
//                + "data-email='" + esc(s.getEMAIL()) + "' "
//                + "data-feestatus='" + feeStatus + "'>");
//
//            out.print("<td><div class='name-cell' onclick=\"" + jsCall + "\">");
//            if (!photoB64.isEmpty()) {
//                out.print("<img class='avatar' src='data:image/jpeg;base64," + photoB64 + "' alt='photo'>");
//            } else {
//                out.print("<div class='avatar-placeholder'>" + initials + "</div>");
//            }
//            out.print(safe(s.getSTUDENT_NAME()));
//            out.println("</div></td>");
//
//            out.println("<td>" + safe(s.getROLL_NO()) + "</td>");
//            out.println("<td>" + safe(s.getPHONE())   + "</td>");
//            out.println("<td style='font-size:.76rem;color:var(--muted);'>" + safe(s.getEMAIL()) + "</td>");
//            out.println("<td>" + safe(s.getCOLLEGE()) + "</td>");
//
//            if (feePaid) {
//                out.println("<td><span class='fee-pill fee-paid'>PAID</span></td>");
//            } else {
//                out.println("<td><span class='fee-pill fee-unpaid'>DUE &#8377;" + (long)dueNum + "</span></td>");
//            }
//
//            if (!notesVal.isEmpty()) {
//                out.println("<td><span class='notes-badge' title='" + esc(notesVal) + "'>" + safe(notesVal) + "</span></td>");
//            } else {
//                out.println("<td><span class='no-file'>&#8212;</span></td>");
//            }
//
//            if (!memoB64.isEmpty()) {
//                out.println("<td><a class='btn-memo' download='memo_" + safe(s.getROLL_NO()) + ".pdf' href='data:application/pdf;base64," + memoB64 + "'>"
//                    + "<svg viewBox='0 0 16 16' fill='currentColor'><path d='M8 12l-4-4h2.5V4h3v4H12L8 12z'/>"
//                    + "<rect x='2' y='13' width='12' height='1.5' rx='.75'/></svg>PDF</a></td>");
//            } else {
//                out.println("<td><span class='no-file'>No File</span></td>");
//            }
//
//            if (!photoB64.isEmpty()) {
//                String src = "data:image/jpeg;base64," + photoB64;
//                out.println("<td><img class='tbl-photo' src='" + src + "' onclick=\"openPhoto('" + src + "')\" alt='photo'></td>");
//            } else {
//                out.println("<td><span class='no-file'>No Image</span></td>");
//            }
//
//            out.println("</tr>");
//            rowIdx++;
//        }
//
//        out.println("</tbody></table>");
//        out.println("</div>"); // end .left
//
//        /* ═══════ RIGHT PANEL ═══════ */
//        out.println("<div class='right'>");
//
//        // Empty state
//        out.println("<div id='empty-state' class='empty-state'>");
//        out.println("  <svg viewBox='0 0 24 24' fill='none' stroke-width='1.5'>");
//        out.println("    <circle cx='12' cy='8' r='4'/><path d='M4 20c0-4 3.6-7 8-7s8 3 8 7'/>");
//        out.println("  </svg>");
//        out.println("  <p>Click any student row<br>to view &amp; edit details</p>");
//        out.println("</div>");
//
//        // Student card (hidden by default)
//        out.println("<div id='stu-card' style='display:none;'>");
//
//        // Student header
//        out.println("<div class='stu-header'>");
//        out.println("  <img id='form-photo' class='stu-avatar' alt='Photo' style='display:none;'>");
//        out.println("  <div id='photo-placeholder' class='stu-avatar-ph'>?</div>");
//        out.println("  <div class='stu-info'>");
//        out.println("    <div class='stu-name' id='disp-name'>&#8212;</div>");
//        out.println("    <div class='stu-sub'>Roll: <span id='disp-roll'>&#8212;</span> &nbsp;&middot;&nbsp; <span id='disp-college'></span></div>");
//        out.println("  </div>");
//        out.println("  <div class='att-badge'><span class='ab-lbl'>Attendance</span><span class='ab-val' id='disp-att'>&#8212;</span></div>");
//        out.println("</div>");
//
//        // Hidden form fields
//        out.println("<input type='hidden' id='email'>");
//        out.println("<input type='hidden' id='name'>");
//        out.println("<input type='hidden' id='college'>");
//
//        /* ── SECTION 1: FEE DETAILS ── */
//        out.println("<div class='sec'>");
//        out.println("  <button class='sec-btn' onclick='toggleSec(\"sec-fee\")'>");
//        out.println("    <span class='sec-left'>");
//        out.println("      <span class='sec-ico ico-fee'>");
//        out.println("        <svg width='14' height='14' viewBox='0 0 16 16' fill='none'><rect x='1' y='3' width='14' height='10' rx='2' stroke='#00c8ff' stroke-width='1.5'/><path d='M5 8h6M8 6v4' stroke='#00c8ff' stroke-width='1.5' stroke-linecap='round'/></svg>");
//        out.println("      </span>Fee Details");
//        out.println("    </span>");
//        out.println("    <svg class='sec-chevron' viewBox='0 0 24 24'><polyline points='6 9 12 15 18 9'/></svg>");
//        out.println("  </button>");
//        out.println("  <div class='sec-body' id='sec-fee'>");
//        out.println("    <div class='sec-inner'>");
//        out.println("      <div class='fee3'>");
//        out.println("        <div class='f3c' style='--fc-color:var(--accent);--fc-border:rgba(0,200,255,.25);'><div class='f3v' id='fc-total'>&#8212;</div><div class='f3l'>Total</div></div>");
//        out.println("        <div class='f3c' style='--fc-color:var(--success);--fc-border:rgba(0,229,160,.25);'><div class='f3v' id='fc-paid2'>&#8212;</div><div class='f3l'>Paid</div></div>");
//        out.println("        <div class='f3c' style='--fc-color:var(--danger);--fc-border:rgba(255,62,90,.25);'><div class='f3v' id='fc-due2'>&#8212;</div><div class='f3l'>Due</div></div>");
//        out.println("      </div>");
//        out.println("      <div class='bw'><div class='bm'><span>Paid progress</span><strong id='lbp'>0%</strong></div><div class='bb'><div class='bf bf-green' id='bfp' style='width:0%'></div></div></div>");
//        out.println("      <div class='bw'><div class='bm'><span>Remaining due</span><strong id='lbd'>0%</strong></div><div class='bb'><div class='bf bf-red' id='bfd' style='width:0%'></div></div></div>");
//        out.println("      <div class='bw'><div class='bm'><span>Attendance</span><strong id='lba'>0%</strong></div><div class='bb'><div class='bf bf-blue' id='bfa' style='width:0%'></div></div></div>");
//        out.println("      <div class='fg3'>");
//        out.println("        <div class='fi'><label>Total (&#8377;)</label><input id='fee' placeholder='0'></div>");
//        out.println("        <div class='fi'><label>Paid (&#8377;)</label><input id='paid' placeholder='0'></div>");
//        out.println("        <div class='fi'><label>Due (&#8377;)</label><input id='due' placeholder='0'></div>");
//        out.println("      </div>");
//        out.println("      <div class='fg2'>");
//        out.println("        <div class='fi'><label>Roll No.</label><input id='roll' placeholder='&#8212;'></div>");
//        out.println("        <div class='fi'><label>Attendance %</label><input id='att' placeholder='0'></div>");
//        out.println("      </div>");
//        out.println("    </div>");
//        out.println("  </div>");
//        out.println("</div>");
//
//        /* ── SECTION 2: SEMESTER GRADES ── */
//        out.println("<div class='sec'>");
//        out.println("  <button class='sec-btn' onclick='toggleSec(\"sec-sem\")'>");
//        out.println("    <span class='sec-left'>");
//        out.println("      <span class='sec-ico ico-sem'>");
//        out.println("        <svg width='14' height='14' viewBox='0 0 16 16' fill='none'><rect x='1' y='1' width='6' height='6' rx='1.5' stroke='#7b2fff' stroke-width='1.5'/><rect x='9' y='1' width='6' height='6' rx='1.5' stroke='#7b2fff' stroke-width='1.5'/><rect x='1' y='9' width='6' height='6' rx='1.5' stroke='#7b2fff' stroke-width='1.5'/><rect x='9' y='9' width='6' height='6' rx='1.5' stroke='#7b2fff' stroke-width='1.5'/></svg>");
//        out.println("      </span>Semester Grades");
//        out.println("    </span>");
//        out.println("    <svg class='sec-chevron' viewBox='0 0 24 24'><polyline points='6 9 12 15 18 9'/></svg>");
//        out.println("  </button>");
//        out.println("  <div class='sec-body' id='sec-sem'>");
//        out.println("    <div class='sec-inner'>");
//        out.println("      <div class='sem-best'><span style='color:var(--muted);'>Best semester</span><span id='sem-best-txt'>&#8212;</span></div>");
//        out.println("      <div class='sem2'>");
//        for (int i = 1; i <= 6; i++) {
//            out.println("        <div class='sc' id='scard" + i + "'><div class='sl'>SEM " + i + "</div><div class='sv na'>N/A</div><div class='sb'><div class='sbf' style='width:0%'></div></div></div>");
//        }
//        out.println("      </div>");
//        out.println("      <div class='fg3'>");
//        for (int i = 1; i <= 6; i++) {
//            out.println("        <div class='fi'><label>SEM " + i + "</label><input id='s" + i + "' placeholder='&#8212;'></div>");
//        }
//        out.println("      </div>");
//        out.println("    </div>");
//        out.println("  </div>");
//        out.println("</div>");
//
//        /* ── SECTION 3: NOTES FROM COLLEGE ── */
//        out.println("<div class='sec'>");
//        out.println("  <button class='sec-btn' onclick='toggleSec(\"sec-note\")'>");
//        out.println("    <span class='sec-left'>");
//        out.println("      <span class='sec-ico ico-note'>");
//        out.println("        <svg width='14' height='14' viewBox='0 0 16 16' fill='none'><rect x='2' y='1' width='12' height='14' rx='2' stroke='#00e5a0' stroke-width='1.5'/><path d='M5 5h6M5 8h6M5 11h4' stroke='#00e5a0' stroke-width='1.5' stroke-linecap='round'/></svg>");
//        out.println("      </span>Notes from College");
//        out.println("    </span>");
//        out.println("    <svg class='sec-chevron' viewBox='0 0 24 24'><polyline points='6 9 12 15 18 9'/></svg>");
//        out.println("  </button>");
//        out.println("  <div class='sec-body' id='sec-note'>");
//        out.println("    <div class='sec-inner'>");
//        out.println("      <div class='notes-view nv-empty' id='notes-view'>No notes added yet.</div>");
//        out.println("      <textarea class='notes-edit-area' id='notes' placeholder='Add admin notes about this student&#8230;'></textarea>");
//        out.println("      <div class='notes-hint'>");
//        out.println("        <svg width='12' height='12' viewBox='0 0 16 16' fill='none'><path d='M11 2l3 3-9 9H2v-3l9-9z' stroke='var(--muted)' stroke-width='1.5' stroke-linejoin='round'/></svg>");
//        out.println("        <span>Changes save on Update</span>");
//        out.println("        <span id='notes-char'>0 chars</span>");
//        out.println("      </div>");
//        out.println("    </div>");
//        out.println("  </div>");
//        out.println("</div>");
//
//        /* ── ACTION BUTTONS ── */
//        out.println("<div class='btn-row2'>");
//        out.println("  <button class='btn2 btn2-update' onclick='updateStudent()'>UPDATE</button>");
//        out.println("  <button class='btn2 btn2-delete' onclick='deleteStudent()'>DELETE</button>");
//        out.println("</div>");
//
//        out.println("</div>"); // end #stu-card
//        out.println("</div>"); // end .right
//        out.println("</div>"); // end .layout
//
//        out.println("<div id='toast'></div>");
//        out.println("<div id='modal'><button id='modal-close'>&#10005;</button><img id='modal-img' src='' alt='Photo'></div>");
//        out.println("</body></html>");
//    }
//}

//-------------------------------------------------------------------------------------------------------------------------------

import Model.Data;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Base64;
import java.util.List;

@WebServlet("/Admin_Dashboot_Backend")
public class Admin_Dashboot_Backend extends HttpServlet {

    Model.Service dao = new Model.Service();

    private String toBase64(byte[] bytes) {
        if (bytes == null || bytes.length == 0) return "";
        return Base64.getEncoder().encodeToString(bytes);
    }

    private String esc(Object val) {
        if (val == null) return "";
        return val.toString().replace("\\","\\\\").replace("'","\\'").replace("\n"," ").replace("\r","");
    }

    private String safe(Object val) {
        if (val == null) return "";
        return val.toString().replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        List<Data> students = dao.getAllStudents();

        int paidCount = 0, unpaidCount = 0;
        for (Data s : students) {
            try {
                double due = Double.parseDouble(s.getDUE() == null ? "0" : s.getDUE().trim());
                if (due <= 0) paidCount++; else unpaidCount++;
            } catch (NumberFormatException e) { unpaidCount++; }
        }

        out.println("<!DOCTYPE html><html lang='en'><head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width,initial-scale=1'>");
        out.println("<title>Admin Command Center — EDUSYNC</title>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Orbitron:wght@400;600;700;900&family=Syne:wght@400;500;600;700;800&family=JetBrains+Mono:wght@300;400;500&display=swap' rel='stylesheet'>");

        // ══════════════════════════════════════
        //  CSS
        // ══════════════════════════════════════
        out.println("<style>");

        // ── reset & root ──
        out.println("*,*::before,*::after{margin:0;padding:0;box-sizing:border-box;}");
        out.println(":root{");
        out.println("  --bg:#030711;--surface:#080f1f;--surface2:#0c1628;--surface3:#0f1e35;");
        out.println("  --border:#162340;--border2:#1e3055;");
        out.println("  --cyan:#00e5ff;--cyan2:#00b8d4;--cyan-dim:rgba(0,229,255,.12);");
        out.println("  --violet:#7c3aed;--violet2:#a855f7;--violet-dim:rgba(124,58,237,.12);");
        out.println("  --emerald:#00d97e;--emerald-dim:rgba(0,217,126,.1);");
        out.println("  --gold:#f59e0b;--gold-dim:rgba(245,158,11,.1);");
        out.println("  --danger:#f43f5e;--danger-dim:rgba(244,63,94,.1);");
        out.println("  --text:#e2eeff;--text2:#8ba3c7;--text3:#4a6585;");
        out.println("  --glow-cyan:0 0 24px rgba(0,229,255,.35);");
        out.println("  --glow-violet:0 0 24px rgba(124,58,237,.35);");
        out.println("  --glow-emerald:0 0 18px rgba(0,217,126,.28);");
        out.println("  --r:14px;");
        out.println("}");

        // ── body & deep-space background ──
        out.println("html{scroll-behavior:smooth;}");
        out.println("body{font-family:'Syne',sans-serif;background:var(--bg);color:var(--text);");
        out.println("  display:flex;flex-direction:column;min-height:100vh;overflow-x:hidden;");
        out.println("  background-image:");
        out.println("    radial-gradient(ellipse 70% 50% at 15% 0%,rgba(0,229,255,.06) 0%,transparent 55%),");
        out.println("    radial-gradient(ellipse 60% 45% at 85% 100%,rgba(124,58,237,.08) 0%,transparent 55%),");
        out.println("    radial-gradient(ellipse 40% 30% at 50% 50%,rgba(0,217,126,.03) 0%,transparent 60%);");
        out.println("}");

        // star field
        out.println(".stars{position:fixed;inset:0;z-index:0;overflow:hidden;pointer-events:none;}");
        out.println(".stars::before,.stars::after{content:'';position:absolute;inset:0;");
        out.println("  background-image:radial-gradient(circle,rgba(255,255,255,.55) 1px,transparent 1px);");
        out.println("  background-size:60px 60px;opacity:.09;}");
        out.println(".stars::after{background-size:120px 120px;opacity:.05;transform:rotate(15deg);}");

        // scanlines
        out.println(".scanlines{position:fixed;inset:0;z-index:1;pointer-events:none;");
        out.println("  background:repeating-linear-gradient(0deg,transparent,transparent 2px,rgba(0,0,0,.03) 2px,rgba(0,0,0,.03) 4px);}");

        // ── NAVBAR ──
        out.println(".navbar{position:sticky;top:0;z-index:100;");
        out.println("  display:flex;align-items:center;justify-content:space-between;");
        out.println("  padding:14px 28px;");
        out.println("  background:rgba(3,7,17,.82);");
        out.println("  border-bottom:1px solid var(--border2);");
        out.println("  backdrop-filter:blur(18px);-webkit-backdrop-filter:blur(18px);}");
        out.println(".navbar-brand{font-family:'Orbitron',sans-serif;font-weight:900;font-size:1.25rem;");
        out.println("  background:linear-gradient(90deg,var(--cyan),var(--violet2));");
        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;letter-spacing:.1em;}");
        out.println(".navbar-brand span{font-size:.6rem;display:block;font-weight:600;");
        out.println("  color:var(--text3);-webkit-text-fill-color:var(--text3);");
        out.println("  font-family:'JetBrains Mono',monospace;letter-spacing:.18em;margin-top:1px;}");
        out.println(".nav-right{display:flex;align-items:center;gap:14px;}");
        out.println(".live-dot{width:8px;height:8px;border-radius:50%;background:var(--emerald);");
        out.println("  box-shadow:0 0 10px var(--emerald);animation:pulse-dot 2s ease infinite;}");
        out.println("@keyframes pulse-dot{0%,100%{opacity:1;transform:scale(1)}50%{opacity:.5;transform:scale(1.3)}}");
        out.println(".nav-label{font-family:'JetBrains Mono',monospace;font-size:.7rem;color:var(--text3);letter-spacing:.1em;}");
        out.println(".nav-badge{background:linear-gradient(135deg,var(--cyan),var(--violet2));color:#fff;");
        out.println("  padding:5px 14px;border-radius:30px;font-family:'Orbitron',sans-serif;");
        out.println("  font-size:.62rem;letter-spacing:.1em;box-shadow:var(--glow-cyan);}");

        // ── LAYOUT ──
        out.println(".layout{position:relative;z-index:2;display:flex;flex-direction:row;flex:1;min-height:calc(100vh - 58px);}");
        out.println(".left{flex:1;min-width:0;padding:22px 24px;overflow-x:auto;}");
        out.println(".right{width:370px;min-width:350px;flex-shrink:0;");
        out.println("  background:linear-gradient(160deg,var(--surface),var(--surface2));");
        out.println("  border-left:1px solid var(--border2);");
        out.println("  height:calc(100vh - 58px);position:sticky;top:58px;overflow-y:auto;}");
        out.println(".right::-webkit-scrollbar{width:4px;}");
        out.println(".right::-webkit-scrollbar-track{background:var(--surface);}");
        out.println(".right::-webkit-scrollbar-thumb{background:var(--border2);border-radius:4px;}");

        // ── STATS ROW ──
        out.println(".stats-row{display:flex;gap:14px;margin-bottom:20px;flex-wrap:wrap;}");
        out.println(".stat-card{flex:1;min-width:120px;position:relative;overflow:hidden;");
        out.println("  background:var(--surface);border:1px solid var(--border);border-radius:var(--r);");
        out.println("  padding:16px 18px;text-align:center;transition:all .25s;}");
        out.println(".stat-card:hover{border-color:var(--border2);transform:translateY(-3px);}");
        out.println(".stat-card .val{font-family:'Orbitron',sans-serif;font-size:1.7rem;font-weight:900;");
        out.println("  background:linear-gradient(90deg,var(--cyan),var(--violet2));");
        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;line-height:1.1;}");
        out.println(".stat-card .val.green{background:linear-gradient(90deg,var(--emerald),#00b865);-webkit-background-clip:text;}");
        out.println(".stat-card .val.red{background:linear-gradient(90deg,var(--danger),#c0002a);-webkit-background-clip:text;}");
        out.println(".stat-card .lbl{font-size:.65rem;color:var(--text3);margin-top:4px;letter-spacing:.1em;");
        out.println("  font-family:'JetBrains Mono',monospace;text-transform:uppercase;}");
        out.println(".stat-card-glow{position:absolute;top:-25px;right:-25px;width:80px;height:80px;border-radius:50%;opacity:.07;}");
        out.println(".sg-cyan{background:var(--cyan);} .sg-emerald{background:var(--emerald);} .sg-danger{background:var(--danger);}");
        out.println(".stat-card::after{content:'';position:absolute;top:0;left:0;right:0;height:2px;}");
        out.println(".stat-card:nth-child(1)::after{background:linear-gradient(90deg,var(--cyan),var(--violet2));}");
        out.println(".stat-card:nth-child(2)::after{background:linear-gradient(90deg,var(--emerald),var(--cyan));}");
        out.println(".stat-card:nth-child(3)::after{background:linear-gradient(90deg,var(--danger),#f97316);}");

        // ── SEARCH BAR ──
        out.println(".search-bar{display:flex;gap:10px;margin-bottom:12px;flex-wrap:wrap;align-items:center;}");
        out.println(".search-wrap{position:relative;flex:1;min-width:200px;}");
        out.println(".search-wrap .ico{position:absolute;left:12px;top:50%;transform:translateY(-50%);");
        out.println("  width:15px;height:15px;fill:none;stroke:var(--text3);stroke-width:2;pointer-events:none;}");
        out.println("#searchInput{width:100%;background:var(--surface);border:1px solid var(--border2);");
        out.println("  border-radius:10px;color:var(--text);padding:9px 12px 9px 38px;");
        out.println("  font-family:'Syne',sans-serif;font-size:.88rem;outline:none;transition:all .2s;}");
        out.println("#searchInput:focus{border-color:var(--cyan);box-shadow:0 0 14px rgba(0,229,255,.18);}");
        out.println("#searchInput::placeholder{color:var(--text3);}");
        out.println(".filter-btns{display:flex;gap:7px;flex-wrap:wrap;}");
        out.println(".fbtn{padding:7px 15px;border-radius:8px;border:1px solid var(--border2);background:transparent;");
        out.println("  color:var(--text3);font-family:'JetBrains Mono',monospace;font-size:.72rem;font-weight:500;");
        out.println("  letter-spacing:.06em;cursor:pointer;transition:all .2s;}");
        out.println(".fbtn:hover{border-color:var(--cyan);color:var(--cyan);}");
        out.println(".fbtn.active{background:var(--cyan-dim);border-color:var(--cyan);color:var(--cyan);}");
        out.println(".fbtn.paid-btn.active{background:var(--emerald-dim);border-color:var(--emerald);color:var(--emerald);}");
        out.println(".fbtn.unpaid-btn.active{background:var(--danger-dim);border-color:var(--danger);color:var(--danger);}");
        out.println(".result-count{font-size:.7rem;color:var(--text3);margin-bottom:10px;font-family:'JetBrains Mono',monospace;letter-spacing:.05em;}");
        out.println(".result-count span{color:var(--cyan);font-weight:600;}");

        // section title
        out.println(".section-title{display:flex;align-items:center;gap:10px;margin-bottom:14px;}");
        out.println(".section-title-text{font-family:'Orbitron',sans-serif;font-size:.78rem;font-weight:700;");
        out.println("  color:var(--text3);letter-spacing:.18em;text-transform:uppercase;}");
        out.println(".section-title-line{flex:1;height:1px;background:linear-gradient(90deg,var(--border2),transparent);}");
        out.println(".section-title-dot{width:5px;height:5px;border-radius:50%;background:var(--cyan);box-shadow:0 0 6px var(--cyan);flex-shrink:0;}");

        // ── TABLE ──
        out.println("table{width:100%;border-collapse:separate;border-spacing:0 5px;}");
        out.println("thead tr{background:linear-gradient(90deg,rgba(0,229,255,.06),rgba(124,58,237,.06));}");
        out.println("th{padding:10px 12px;font-family:'JetBrains Mono',monospace;font-size:.58rem;");
        out.println("  letter-spacing:.13em;color:var(--text3);text-transform:uppercase;");
        out.println("  border-bottom:1px solid var(--border2);white-space:nowrap;}");
        out.println("tbody tr{background:linear-gradient(90deg,rgba(8,15,31,.95),rgba(12,22,40,.95));");
        out.println("  transition:all .2s ease;animation:rowFadeIn .45s ease both;}");
        out.println("@keyframes rowFadeIn{from{opacity:0;transform:translateY(10px)}to{opacity:1;transform:translateY(0)}}");
        out.println("tbody tr:hover{transform:scale(1.003);box-shadow:0 4px 22px rgba(0,229,255,.08);}");
        out.println("tbody tr.hidden-row{display:none;}");
        out.println("td{padding:10px 12px;font-size:.84rem;color:var(--text);vertical-align:middle;");
        out.println("  border-top:1px solid rgba(22,35,64,.5);border-bottom:1px solid rgba(22,35,64,.5);}");
        out.println("td:first-child{border-left:1px solid rgba(22,35,64,.5);border-radius:10px 0 0 10px;}");
        out.println("td:last-child{border-right:1px solid rgba(22,35,64,.5);border-radius:0 10px 10px 0;}");

        // name cell & avatar
        out.println(".name-cell{cursor:pointer;color:var(--cyan);font-weight:600;display:flex;align-items:center;gap:9px;transition:color .2s;}");
        out.println(".name-cell:hover{color:var(--gold);}");
        out.println(".avatar{width:32px;height:32px;border-radius:50%;object-fit:cover;border:2px solid var(--cyan);flex-shrink:0;}");
        out.println(".avatar-placeholder{width:32px;height:32px;border-radius:50%;");
        out.println("  background:linear-gradient(135deg,var(--violet),var(--cyan2));");
        out.println("  display:flex;align-items:center;justify-content:center;");
        out.println("  font-family:'Orbitron',sans-serif;font-size:.62rem;color:#fff;font-weight:700;flex-shrink:0;}");

        // pills & badges
        out.println(".fee-pill{display:inline-flex;align-items:center;gap:5px;padding:3px 10px;border-radius:20px;font-size:.72rem;font-weight:600;white-space:nowrap;font-family:'JetBrains Mono',monospace;}");
        out.println(".fee-paid{background:var(--emerald-dim);color:var(--emerald);border:1px solid rgba(0,217,126,.3);}");
        out.println(".fee-unpaid{background:var(--danger-dim);color:var(--danger);border:1px solid rgba(244,63,94,.3);}");
        out.println(".fee-pill::before{content:'';width:5px;height:5px;border-radius:50%;background:currentColor;display:block;flex-shrink:0;}");
        out.println(".notes-badge{background:var(--violet-dim);color:#c4b5fd;border:1px solid rgba(124,58,237,.35);");
        out.println("  padding:3px 10px;border-radius:20px;font-size:.72rem;max-width:130px;overflow:hidden;");
        out.println("  text-overflow:ellipsis;white-space:nowrap;display:inline-block;}");
        out.println(".no-file{color:var(--text3);font-size:.74rem;font-family:'JetBrains Mono',monospace;}");

        // memo button
        out.println(".btn-memo{display:inline-flex;align-items:center;gap:5px;background:var(--cyan-dim);");
        out.println("  border:1px solid rgba(0,229,255,.28);color:var(--cyan);padding:4px 10px;border-radius:7px;");
        out.println("  font-family:'JetBrains Mono',monospace;font-size:.72rem;font-weight:500;text-decoration:none;transition:all .2s;}");
        out.println(".btn-memo:hover{background:rgba(0,229,255,.2);transform:scale(1.05);}");
        out.println(".btn-memo svg{width:11px;height:11px;}");

        // photo zoom
        out.println(".tbl-photo{width:38px;height:38px;border-radius:8px;object-fit:cover;");
        out.println("  border:1px solid var(--border2);cursor:zoom-in;transition:all .25s;}");
        out.println(".tbl-photo:hover{transform:scale(2.8);z-index:50;position:relative;border-color:var(--cyan);}");
        out.println("tr.active-row{box-shadow:0 0 0 1.5px var(--cyan) inset !important;");
        out.println("  background:linear-gradient(90deg,rgba(0,229,255,.05),rgba(124,58,237,.05)) !important;}");

        // ── RIGHT PANEL: EMPTY STATE ──
        out.println(".empty-state{padding:56px 20px;text-align:center;}");
        out.println(".empty-state-icon{width:64px;height:64px;margin:0 auto 16px;");
        out.println("  background:var(--surface2);border:1px solid var(--border2);border-radius:16px;");
        out.println("  display:flex;align-items:center;justify-content:center;}");
        out.println(".empty-state-icon svg{width:28px;height:28px;stroke:var(--text3);fill:none;stroke-width:1.5;}");
        out.println(".empty-state p{font-size:.8rem;color:var(--text3);line-height:1.7;font-family:'JetBrains Mono',monospace;letter-spacing:.04em;}");

        // ── RIGHT PANEL: STUDENT HEADER ──
        out.println(".stu-header{padding:18px 18px 14px;border-bottom:1px solid var(--border2);");
        out.println("  display:flex;align-items:center;gap:12px;");
        out.println("  background:linear-gradient(135deg,rgba(0,229,255,.04),rgba(124,58,237,.04));}");
        out.println(".stu-avatar-wrap{position:relative;flex-shrink:0;}");
        out.println(".stu-avatar-ring{width:52px;height:52px;border-radius:50%;padding:2px;");
        out.println("  background:conic-gradient(var(--cyan),var(--violet2),var(--cyan));");
        out.println("  animation:spin-ring 8s linear infinite;}");
        out.println("@keyframes spin-ring{to{transform:rotate(360deg)}}");
        out.println(".stu-avatar{width:48px;height:48px;border-radius:50%;object-fit:cover;");
        out.println("  border:2px solid var(--bg);display:block;}");
        out.println(".stu-avatar-ph{width:48px;height:48px;border-radius:50%;");
        out.println("  background:linear-gradient(135deg,var(--violet),var(--cyan2));");
        out.println("  display:flex;align-items:center;justify-content:center;");
        out.println("  font-family:'Orbitron',sans-serif;font-size:.82rem;color:#fff;font-weight:700;}");
        out.println(".stu-online{position:absolute;bottom:1px;right:1px;width:11px;height:11px;");
        out.println("  background:var(--emerald);border-radius:50%;border:2px solid var(--bg);");
        out.println("  box-shadow:var(--glow-emerald);}");
        out.println(".stu-info{flex:1;min-width:0;}");
        out.println(".stu-name{font-family:'Orbitron',sans-serif;font-size:.82rem;font-weight:700;");
        out.println("  color:var(--text);white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}");
        out.println(".stu-sub{font-size:.68rem;color:var(--text3);margin-top:3px;");
        out.println("  font-family:'JetBrains Mono',monospace;letter-spacing:.04em;}");
        out.println(".att-badge{text-align:right;flex-shrink:0;}");
        out.println(".att-badge .ab-lbl{font-size:.58rem;color:var(--text3);display:block;font-family:'JetBrains Mono',monospace;letter-spacing:.08em;}");
        out.println(".att-badge .ab-val{font-family:'Orbitron',sans-serif;font-size:1.1rem;font-weight:700;color:var(--cyan);}");

        // ── COLLAPSIBLE SECTIONS ──
        out.println(".sec{border-bottom:1px solid var(--border);}");
        out.println(".sec:last-of-type{border-bottom:none;}");
        out.println(".sec-btn{width:100%;background:none;border:none;padding:13px 18px;");
        out.println("  display:flex;align-items:center;justify-content:space-between;cursor:pointer;");
        out.println("  color:var(--text);font-family:'Syne',sans-serif;font-size:.88rem;font-weight:600;");
        out.println("  letter-spacing:.03em;transition:background .18s;}");
        out.println(".sec-btn:hover{background:rgba(255,255,255,.025);}");
        out.println(".sec-btn.sec-open{background:rgba(0,229,255,.04);}");
        out.println(".sec-left{display:flex;align-items:center;gap:10px;}");
        out.println(".sec-ico{width:28px;height:28px;border-radius:8px;display:flex;align-items:center;justify-content:center;flex-shrink:0;}");
        out.println(".ico-fee{background:var(--cyan-dim);}");
        out.println(".ico-sem{background:var(--violet-dim);}");
        out.println(".ico-note{background:var(--emerald-dim);}");
        out.println(".sec-chevron{width:14px;height:14px;fill:none;stroke:var(--text3);stroke-width:2;");
        out.println("  stroke-linecap:round;stroke-linejoin:round;transition:transform .28s ease;flex-shrink:0;}");
        out.println(".sec-chevron.chev-open{transform:rotate(180deg);}");
        out.println(".sec-body{overflow:hidden;max-height:0;transition:max-height .38s cubic-bezier(.4,0,.2,1);}");
        out.println(".sec-body.sec-body-open{max-height:900px;}");
        out.println(".sec-inner{padding:4px 18px 16px;}");

        // ── FEE CARDS ──
        out.println(".fee3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:8px;margin-bottom:12px;}");
        out.println(".f3c{border-radius:10px;padding:10px 7px;text-align:center;border:1px solid var(--fc-border);position:relative;overflow:hidden;transition:transform .2s;}");
        out.println(".f3c:hover{transform:translateY(-2px);}");
        out.println(".f3c::after{content:'';position:absolute;inset:0;background:var(--fc-color);opacity:.07;pointer-events:none;}");
        out.println(".f3v{font-family:'Orbitron',sans-serif;font-size:.7rem;font-weight:700;color:var(--fc-color);white-space:nowrap;overflow:hidden;text-overflow:ellipsis;}");
        out.println(".f3l{font-size:.58rem;color:var(--text3);text-transform:uppercase;letter-spacing:.08em;margin-top:2px;font-family:'JetBrains Mono',monospace;}");

        // ── PROGRESS BARS ──
        out.println(".bw{margin-bottom:9px;}");
        out.println(".bm{display:flex;justify-content:space-between;font-size:.68rem;color:var(--text3);margin-bottom:4px;font-family:'JetBrains Mono',monospace;}");
        out.println(".bm strong{color:var(--text2);font-weight:500;}");
        out.println(".bb{height:5px;border-radius:3px;background:rgba(255,255,255,.05);overflow:hidden;}");
        out.println(".bf{height:100%;border-radius:3px;transition:width .65s cubic-bezier(.4,0,.2,1);}");
        out.println(".bf-green{background:linear-gradient(90deg,#00b865,var(--emerald));}");
        out.println(".bf-red{background:linear-gradient(90deg,#c00025,var(--danger));}");
        out.println(".bf-blue{background:linear-gradient(90deg,var(--violet),var(--cyan));}");

        // ── FIELD INPUTS ──
        out.println(".fg2{display:grid;grid-template-columns:1fr 1fr;gap:8px;margin-top:10px;}");
        out.println(".fg3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:8px;margin-top:10px;}");
        out.println(".fi{display:flex;flex-direction:column;gap:3px;}");
        out.println(".fi label{font-size:.62rem;color:var(--text3);letter-spacing:.08em;text-transform:uppercase;font-family:'JetBrains Mono',monospace;}");
        out.println(".fi input{background:rgba(255,255,255,.04);border:1px solid var(--border2);border-radius:8px;");
        out.println("  color:var(--text);padding:7px 9px;font-family:'Syne',sans-serif;font-size:.84rem;");
        out.println("  outline:none;width:100%;transition:all .2s;}");
        out.println(".fi input:focus{border-color:var(--cyan);box-shadow:0 0 8px rgba(0,229,255,.18);}");

        // ── SEMESTER CARDS ──
        out.println(".sem2{display:grid;grid-template-columns:1fr 1fr;gap:8px;margin-bottom:10px;}");
        out.println(".sc{background:var(--surface2);border:1px solid var(--border);border-radius:9px;padding:9px 10px;transition:all .2s;}");
        out.println(".sc.has{border-color:rgba(124,58,237,.4);}");
        out.println(".sc.has:hover{border-color:var(--violet2);box-shadow:var(--glow-violet);}");
        out.println(".sl{font-size:.58rem;color:var(--text3);letter-spacing:.1em;text-transform:uppercase;margin-bottom:4px;font-family:'JetBrains Mono',monospace;}");
        out.println(".sv{font-family:'Orbitron',sans-serif;font-size:.92rem;font-weight:700;color:var(--text);}");
        out.println(".sv.na{font-family:'Syne',sans-serif;font-size:.76rem;color:var(--text3);font-weight:400;}");
        out.println(".sb{height:3px;border-radius:2px;background:rgba(255,255,255,.06);margin-top:6px;overflow:hidden;}");
        out.println(".sbf{height:100%;border-radius:2px;background:linear-gradient(90deg,var(--violet),var(--cyan));transition:width .5s ease;}");
        out.println(".sem-best{display:flex;justify-content:space-between;padding:7px 10px;");
        out.println("  background:var(--violet-dim);border:1px solid rgba(124,58,237,.2);border-radius:9px;");
        out.println("  font-size:.72rem;margin-bottom:9px;font-family:'JetBrains Mono',monospace;}");
        out.println(".sem-best span:first-child{color:var(--text3);}");
        out.println(".sem-best span:last-child{color:var(--cyan);font-weight:600;}");

        // ── NOTES ──
        out.println(".notes-view{background:rgba(0,217,126,.05);border:1px solid rgba(0,217,126,.18);");
        out.println("  border-radius:10px;padding:10px 12px;font-size:.82rem;color:var(--text2);");
        out.println("  line-height:1.65;margin-bottom:9px;min-height:48px;word-break:break-word;}");
        out.println(".notes-view.nv-empty{color:var(--text3);font-style:italic;font-size:.76rem;}");
        out.println(".notes-edit-area{width:100%;background:rgba(255,255,255,.04);border:1px solid var(--border2);");
        out.println("  border-radius:9px;color:var(--text);padding:9px 11px;font-family:'Syne',sans-serif;");
        out.println("  font-size:.84rem;line-height:1.55;resize:vertical;outline:none;min-height:80px;transition:all .2s;}");
        out.println(".notes-edit-area:focus{border-color:var(--emerald);box-shadow:0 0 8px var(--glow-emerald);}");
        out.println(".notes-hint{font-size:.62rem;color:var(--text3);margin-top:5px;display:flex;align-items:center;gap:4px;font-family:'JetBrains Mono',monospace;}");
        out.println(".notes-hint span:last-child{margin-left:auto;}");

        // ── ACTION BUTTONS ──
        out.println(".btn-row2{display:flex;gap:8px;padding:14px 18px 16px;}");
        out.println(".btn2{flex:1;padding:11px;border:none;border-radius:10px;");
        out.println("  font-family:'Orbitron',sans-serif;font-size:.64rem;font-weight:600;");
        out.println("  letter-spacing:.1em;cursor:pointer;transition:all .22s;}");
        out.println(".btn2:disabled{opacity:.4;cursor:not-allowed;transform:none !important;}");
        out.println(".btn2-update{background:linear-gradient(135deg,var(--cyan),var(--violet2));color:#fff;box-shadow:var(--glow-cyan);}");
        out.println(".btn2-update:hover{transform:translateY(-2px);box-shadow:0 0 28px rgba(0,229,255,.55);}");
        out.println(".btn2-delete{flex:none;padding:11px 16px;background:linear-gradient(135deg,var(--danger),#a80029);color:#fff;}");
        out.println(".btn2-delete:hover{transform:translateY(-2px);box-shadow:0 0 22px rgba(244,63,94,.5);}");
        out.println(".btn2:active{transform:scale(.97);}");

        // ── TOAST ──
        out.println("#toast{position:fixed;bottom:26px;right:26px;z-index:9999;");
        out.println("  background:linear-gradient(135deg,var(--surface),var(--surface2));");
        out.println("  border:1px solid var(--cyan);border-radius:12px;padding:12px 20px;color:var(--text);");
        out.println("  font-family:'JetBrains Mono',monospace;font-size:.84rem;box-shadow:var(--glow-cyan);display:none;}");

        // ── MODAL ──
        out.println("#modal{display:none;position:fixed;inset:0;z-index:500;background:rgba(0,0,0,.88);");
        out.println("  backdrop-filter:blur(10px);align-items:center;justify-content:center;}");
        out.println("#modal.open{display:flex;}");
        out.println("#modal img{max-width:88vw;max-height:80vh;border-radius:14px;border:2px solid var(--cyan);box-shadow:var(--glow-cyan);}");
        out.println("#modal-close{position:fixed;top:18px;right:22px;background:var(--danger);color:#fff;border:none;");
        out.println("  width:36px;height:36px;border-radius:50%;font-size:1rem;cursor:pointer;z-index:501;transition:transform .2s;}");
        out.println("#modal-close:hover{transform:scale(1.12);}");

        out.println("</style>");

        // ══════════════════════════════════════
        //  JS (all logic identical to original)
        // ══════════════════════════════════════
        out.println("<script>");

        out.println("function showToast(msg,ok){");
        out.println("  var t=document.getElementById('toast');");
        out.println("  t.textContent=msg;t.style.borderColor=ok?'var(--emerald)':'var(--danger)';");
        out.println("  t.style.display='block';setTimeout(function(){t.style.display='none';},3200);");
        out.println("}");

        out.println("function toggleSec(id){");
        out.println("  var body=document.getElementById(id);");
        out.println("  var btn=body.previousElementSibling;");
        out.println("  var chev=btn.querySelector('.sec-chevron');");
        out.println("  var isOpen=body.classList.contains('sec-body-open');");
        out.println("  if(isOpen){");
        out.println("    body.classList.remove('sec-body-open');");
        out.println("    chev.classList.remove('chev-open');");
        out.println("    btn.classList.remove('sec-open');");
        out.println("  } else {");
        out.println("    body.classList.add('sec-body-open');");
        out.println("    chev.classList.add('chev-open');");
        out.println("    btn.classList.add('sec-open');");
        out.println("    if(id==='sec-fee') triggerBars();");
        out.println("    if(id==='sec-sem') triggerSemBars();");
        out.println("  }");
        out.println("}");

        out.println("function triggerBars(){");
        out.println("  setTimeout(function(){");
        out.println("    var fN=parseFloat(document.getElementById('fee').value)||0;");
        out.println("    var pN=parseFloat(document.getElementById('paid').value)||0;");
        out.println("    var dN=parseFloat(document.getElementById('due').value)||0;");
        out.println("    var aN=Math.min(100,parseFloat(document.getElementById('att').value)||0);");
        out.println("    var pct=fN>0?Math.min(100,Math.round(pN/fN*100)):0;");
        out.println("    document.getElementById('bfp').style.width=pct+'%';");
        out.println("    document.getElementById('bfd').style.width=(100-pct)+'%';");
        out.println("    document.getElementById('bfa').style.width=aN+'%';");
        out.println("    document.getElementById('lbp').textContent=pct+'%';");
        out.println("    document.getElementById('lbd').textContent=(100-pct)+'%';");
        out.println("    document.getElementById('lba').textContent=aN+'%';");
        out.println("    document.getElementById('fc-total').textContent=fN>0?'\\u20B9'+fN.toLocaleString('en-IN'):'\\u2014';");
        out.println("    document.getElementById('fc-paid2').textContent=pN>0?'\\u20B9'+pN.toLocaleString('en-IN'):'\\u2014';");
        out.println("    document.getElementById('fc-due2').textContent=dN>0?'\\u20B9'+dN.toLocaleString('en-IN'):'\\u2014';");
        out.println("  },60);");
        out.println("}");

        out.println("function triggerSemBars(){");
        out.println("  setTimeout(function(){");
        out.println("    var best=-1,bestIdx=0;");
        out.println("    for(var i=1;i<=6;i++){");
        out.println("      var v=document.getElementById('s'+i).value.trim();");
        out.println("      var item=document.getElementById('scard'+i);");
        out.println("      var vEl=item.querySelector('.sv');");
        out.println("      var bEl=item.querySelector('.sbf');");
        out.println("      var isEmpty=(v===''||v==='null');");
        out.println("      if(!isEmpty){");
        out.println("        var n=parseFloat(v);");
        out.println("        var bp=isNaN(n)?50:(n>10?Math.min(100,n):Math.min(100,n*10));");
        out.println("        vEl.textContent=v;vEl.className='sv';bEl.style.width=bp+'%';");
        out.println("        item.classList.add('has');");
        out.println("        if(!isNaN(n)&&n>best){best=n;bestIdx=i;}");
        out.println("      } else {");
        out.println("        vEl.textContent='N/A';vEl.className='sv na';bEl.style.width='0%';");
        out.println("        item.classList.remove('has');");
        out.println("      }");
        out.println("    }");
        out.println("    var bEl=document.getElementById('sem-best-txt');");
        out.println("    bEl.textContent=best>=0?('SEM '+bestIdx+' \\u2014 '+best+(best<=10?' CGPA':'%')):'\\u2014';");
        out.println("  },60);");
        out.println("}");

        out.println("function updateNotesView(){");
        out.println("  var v=document.getElementById('notes').value.trim();");
        out.println("  var el=document.getElementById('notes-view');");
        out.println("  if(v){el.textContent=v;el.className='notes-view';}");
        out.println("  else{el.textContent='No notes added yet.';el.className='notes-view nv-empty';}");
        out.println("}");

        out.println("function updateNotesChar(){");
        out.println("  document.getElementById('notes-char').textContent=document.getElementById('notes').value.length+' chars';");
        out.println("}");

        out.println("function loadStudent(email,name,roll,college,fee,due,paid,att,s1,s2,s3,s4,s5,s6,notes,photoB64,el){");
        out.println("  document.getElementById('email').value=email||'';");
        out.println("  document.getElementById('name').value=name||'';");
        out.println("  document.getElementById('college').value=college||'';");
        out.println("  document.getElementById('roll').value=roll||'';");
        out.println("  document.getElementById('fee').value=fee||'';");
        out.println("  document.getElementById('due').value=due||'';");
        out.println("  document.getElementById('paid').value=paid||'';");
        out.println("  document.getElementById('att').value=att||'';");
        out.println("  document.getElementById('s1').value=s1||'';");
        out.println("  document.getElementById('s2').value=s2||'';");
        out.println("  document.getElementById('s3').value=s3||'';");
        out.println("  document.getElementById('s4').value=s4||'';");
        out.println("  document.getElementById('s5').value=s5||'';");
        out.println("  document.getElementById('s6').value=s6||'';");
        out.println("  document.getElementById('notes').value=notes||'';");
        out.println("  document.getElementById('disp-name').textContent=name||'\\u2014';");
        out.println("  document.getElementById('disp-roll').textContent=roll||'\\u2014';");
        out.println("  document.getElementById('disp-college').textContent=college||'';");
        out.println("  var aN2=parseFloat(att)||0;");
        out.println("  document.getElementById('disp-att').textContent=aN2>0?aN2+'%':'\\u2014';");
        out.println("  var ph=document.getElementById('photo-placeholder');");
        out.println("  ph.textContent=name&&name.length>0?name.trim()[0].toUpperCase():'?';");
        out.println("  var prev=document.getElementById('form-photo');");
        out.println("  if(photoB64&&photoB64.length>10){prev.src='data:image/jpeg;base64,'+photoB64;prev.style.display='block';ph.style.display='none';}");
        out.println("  else{prev.style.display='none';ph.style.display='flex';}");
        out.println("  document.getElementById('empty-state').style.display='none';");
        out.println("  document.getElementById('stu-card').style.display='block';");
        out.println("  if(document.getElementById('sec-fee').classList.contains('sec-body-open')) triggerBars();");
        out.println("  if(document.getElementById('sec-sem').classList.contains('sec-body-open')) triggerSemBars();");
        out.println("  updateNotesView();");
        out.println("  updateNotesChar();");
        out.println("  document.querySelectorAll('tbody tr').forEach(function(r){r.classList.remove('active-row');});");
        out.println("  if(el) el.closest('tr').classList.add('active-row');");
        out.println("  document.querySelector('.right').scrollTop=0;");
        out.println("  showToast('\\u270F Editing: '+name,true);");
        out.println("}");

        out.println("function updateStudent(){");
        out.println("  var emailVal=document.getElementById('email').value;");
        out.println("  if(!emailVal||emailVal.trim()===''){showToast('\\u26A0 Select a student first.',false);return;}");
        out.println("  var form=new URLSearchParams();");
        out.println("  ['email','name','college','roll','fee','due','paid','att','s1','s2','s3','s4','s5','s6','notes'].forEach(function(id){form.append(id,document.getElementById(id).value);});");
        out.println("  var btn=document.querySelector('.btn2-update');btn.textContent='SAVING\\u2026';btn.disabled=true;");
        out.println("  fetch('UpdateStudent_Backend',{method:'POST',body:form})");
        out.println("    .then(function(r){return r.text();})");
        out.println("    .then(function(msg){showToast('\\u2705 '+msg,true);btn.textContent='UPDATE';btn.disabled=false;})");
        out.println("    .catch(function(){showToast('\\u274C Update failed',false);btn.textContent='UPDATE';btn.disabled=false;});");
        out.println("}");

        out.println("function deleteStudent(){");
        out.println("  var emailVal=document.getElementById('email').value;");
        out.println("  if(!emailVal||emailVal.trim()===''){showToast('\\u26A0 Select a student first.',false);return;}");
        out.println("  if(!confirm('Delete this student permanently?')) return;");
        out.println("  var form=new URLSearchParams();form.append('email',emailVal);");
        out.println("  var btn=document.querySelector('.btn2-delete');btn.textContent='DELETING\\u2026';btn.disabled=true;");
        out.println("  fetch('DeleteStudent_Backend',{method:'POST',body:form})");
        out.println("    .then(function(r){return r.text();})");
        out.println("    .then(function(msg){showToast('\\uD83D\\uDDD1 '+msg,true);setTimeout(function(){location.reload();},900);})");
        out.println("    .catch(function(){showToast('\\u274C Delete failed',false);btn.textContent='DELETE';btn.disabled=false;});");
        out.println("}");

        out.println("function openPhoto(src){document.getElementById('modal-img').src=src;document.getElementById('modal').classList.add('open');}");

        out.println("var activeFilter='all';");
        out.println("function applySearch(){");
        out.println("  var q=document.getElementById('searchInput').value.toLowerCase().trim();");
        out.println("  var rows=document.querySelectorAll('tbody tr[data-name]');");
        out.println("  var vis=0;");
        out.println("  rows.forEach(function(tr){");
        out.println("    var n=(tr.dataset.name||'').toLowerCase();");
        out.println("    var e=(tr.dataset.email||'').toLowerCase();");
        out.println("    var fs=tr.dataset.feestatus||'';");
        out.println("    var mQ=!q||(n.indexOf(q)>=0||e.indexOf(q)>=0);");
        out.println("    var mF=activeFilter==='all'||(activeFilter==='paid'&&fs==='paid')||(activeFilter==='unpaid'&&fs==='unpaid');");
        out.println("    if(mQ&&mF){tr.classList.remove('hidden-row');vis++;}else tr.classList.add('hidden-row');");
        out.println("  });");
        out.println("  document.getElementById('result-count').innerHTML='Showing <span>'+vis+'</span> of <span>'+rows.length+'</span> students';");
        out.println("}");
        out.println("function setFilter(f,el){activeFilter=f;document.querySelectorAll('.fbtn').forEach(function(b){b.classList.remove('active');});el.classList.add('active');applySearch();}");

        out.println("document.addEventListener('DOMContentLoaded',function(){");
        out.println("  document.getElementById('searchInput').addEventListener('input',applySearch);");
        out.println("  document.getElementById('notes').addEventListener('input',function(){updateNotesView();updateNotesChar();});");
        out.println("  document.getElementById('modal').addEventListener('click',function(e){if(e.target===e.currentTarget)document.getElementById('modal').classList.remove('open');});");
        out.println("  document.getElementById('modal-close').addEventListener('click',function(){document.getElementById('modal').classList.remove('open');});");
        out.println("  applySearch();");
        out.println("});");
        out.println("</script>");
        out.println("</head><body>");

        // star field & scanlines (positioned below z-index 2)
        out.println("<div class='stars'></div>");
        out.println("<div class='scanlines'></div>");

        // ── NAVBAR ──
        out.println("<nav class='navbar'>");
        out.println("  <div>");
        out.println("    <div class='navbar-brand'>EDUSYNC</div>");
        out.println("    <div style='font-size:.6rem;color:var(--text3);font-family:\"JetBrains Mono\",monospace;letter-spacing:.18em;margin-top:1px;'>ADMIN COMMAND CENTER</div>");
        out.println("  </div>");
        out.println("  <div class='nav-right'>");
        out.println("    <div class='live-dot'></div>");
        out.println("    <span class='nav-label'>LIVE</span>");
        out.println("    <span class='nav-badge'>&#9679; ADMIN</span>");
        out.println("  </div>");
        out.println("</nav>");

        out.println("<div class='layout'>");

        // ══════════════════════════════════════
        //  LEFT — TABLE
        // ══════════════════════════════════════
        out.println("<div class='left'>");

        // stats row
        out.println("<div class='stats-row'>");
        out.println("  <div class='stat-card'><div class='stat-card-glow sg-cyan'></div><div class='val'>" + students.size() + "</div><div class='lbl'>Total Students</div></div>");
        out.println("  <div class='stat-card'><div class='stat-card-glow sg-emerald'></div><div class='val green'>" + paidCount + "</div><div class='lbl'>Fee Paid</div></div>");
        out.println("  <div class='stat-card'><div class='stat-card-glow sg-danger'></div><div class='val red'>" + unpaidCount + "</div><div class='lbl'>Fee Due</div></div>");
        out.println("</div>");

        // search bar
        out.println("<div class='search-bar'>");
        out.println("  <div class='search-wrap'>");
        out.println("    <svg class='ico' viewBox='0 0 24 24'><circle cx='11' cy='11' r='8'/><line x1='21' y1='21' x2='16.65' y2='16.65'/></svg>");
        out.println("    <input id='searchInput' type='text' placeholder='Search by name or email&#8230;'>");
        out.println("  </div>");
        out.println("  <div class='filter-btns'>");
        out.println("    <button class='fbtn active' onclick=\"setFilter('all',this)\">All</button>");
        out.println("    <button class='fbtn paid-btn' onclick=\"setFilter('paid',this)\">&#10003; Paid</button>");
        out.println("    <button class='fbtn unpaid-btn' onclick=\"setFilter('unpaid',this)\">&#10007; Due</button>");
        out.println("  </div>");
        out.println("</div>");
        out.println("<div class='result-count' id='result-count'>Showing <span>" + students.size() + "</span> of <span>" + students.size() + "</span> students</div>");

        // section title
        out.println("<div class='section-title'>");
        out.println("  <div class='section-title-dot'></div>");
        out.println("  <div class='section-title-text'>All Students</div>");
        out.println("  <div class='section-title-line'></div>");
        out.println("</div>");

        // table
        out.println("<table><thead><tr>");
        out.println("  <th>Student</th><th>Roll</th><th>Phone</th><th>Email</th>");
        out.println("  <th>College</th><th>Fee Status</th><th>Notes</th><th>Memo</th><th>Photo</th>");
        out.println("</tr></thead><tbody>");

        int rowIdx = 0;
        for (Data s : students) {
            String photoB64 = toBase64(s.getPHOTO_BYTES());
            String memoB64  = toBase64(s.getMEMO_BYTES());
            String initials = (s.getSTUDENT_NAME() != null && !s.getSTUDENT_NAME().isEmpty())
                              ? s.getSTUDENT_NAME().trim().substring(0,1).toUpperCase() : "?";
            String notesVal = (s.getNOTES() == null ? "" : s.getNOTES().trim());
            double dueNum = 0;
            try { dueNum = Double.parseDouble(s.getDUE() == null ? "0" : s.getDUE().trim()); } catch (Exception ignored) {}
            boolean feePaid = dueNum <= 0;
            String feeStatus = feePaid ? "paid" : "unpaid";

            String jsCall = "loadStudent('"
                + esc(s.getEMAIL())          + "','"
                + esc(s.getSTUDENT_NAME())   + "','"
                + esc(s.getROLL_NO())         + "','"
                + esc(s.getCOLLEGE())         + "','"
                + esc(s.getFEE())             + "','"
                + esc(s.getDUE())             + "','"
                + esc(s.getPADEFEE())         + "','"
                + esc(s.getATTENDANCE())      + "','"
                + esc(s.getSEM1())            + "','"
                + esc(s.getSEM2())            + "','"
                + esc(s.getSEM3())            + "','"
                + esc(s.getSEM4())            + "','"
                + esc(s.getSEM5())            + "','"
                + esc(s.getSEM6())            + "','"
                + esc(notesVal)               + "','"
                + photoB64                    + "',this)";

            out.println("<tr style='animation-delay:" + (rowIdx * 0.035) + "s' "
                + "data-name='" + esc(s.getSTUDENT_NAME()) + "' "
                + "data-email='" + esc(s.getEMAIL()) + "' "
                + "data-feestatus='" + feeStatus + "'>");

            out.print("<td><div class='name-cell' onclick=\"" + jsCall + "\">");
            if (!photoB64.isEmpty()) {
                out.print("<img class='avatar' src='data:image/jpeg;base64," + photoB64 + "' alt='photo'>");
            } else {
                out.print("<div class='avatar-placeholder'>" + initials + "</div>");
            }
            out.print(safe(s.getSTUDENT_NAME()));
            out.println("</div></td>");

            out.println("<td style='font-family:\"JetBrains Mono\",monospace;font-size:.76rem;color:var(--text3);'>" + safe(s.getROLL_NO()) + "</td>");
            out.println("<td>" + safe(s.getPHONE()) + "</td>");
            out.println("<td style='font-size:.74rem;color:var(--text3);font-family:\"JetBrains Mono\",monospace;'>" + safe(s.getEMAIL()) + "</td>");
            out.println("<td>" + safe(s.getCOLLEGE()) + "</td>");

            if (feePaid) {
                out.println("<td><span class='fee-pill fee-paid'>PAID</span></td>");
            } else {
                out.println("<td><span class='fee-pill fee-unpaid'>DUE &#8377;" + (long)dueNum + "</span></td>");
            }

            if (!notesVal.isEmpty()) {
                out.println("<td><span class='notes-badge' title='" + esc(notesVal) + "'>" + safe(notesVal) + "</span></td>");
            } else {
                out.println("<td><span class='no-file'>&#8212;</span></td>");
            }

            if (!memoB64.isEmpty()) {
                out.println("<td><a class='btn-memo' download='memo_" + safe(s.getROLL_NO()) + ".pdf' href='data:application/pdf;base64," + memoB64 + "'>"
                    + "<svg viewBox='0 0 16 16' fill='currentColor'><path d='M8 12l-4-4h2.5V4h3v4H12L8 12z'/>"
                    + "<rect x='2' y='13' width='12' height='1.5' rx='.75'/></svg>PDF</a></td>");
            } else {
                out.println("<td><span class='no-file'>—</span></td>");
            }

            if (!photoB64.isEmpty()) {
                String src = "data:image/jpeg;base64," + photoB64;
                out.println("<td><img class='tbl-photo' src='" + src + "' onclick=\"openPhoto('" + src + "')\" alt='photo'></td>");
            } else {
                out.println("<td><span class='no-file'>—</span></td>");
            }

            out.println("</tr>");
            rowIdx++;
        }

        out.println("</tbody></table>");
        out.println("</div>"); // end .left

        // ══════════════════════════════════════
        //  RIGHT PANEL
        // ══════════════════════════════════════
        out.println("<div class='right'>");

        // empty state
        out.println("<div id='empty-state' class='empty-state'>");
        out.println("  <div class='empty-state-icon'>");
        out.println("    <svg viewBox='0 0 24 24'><circle cx='12' cy='8' r='4'/><path d='M4 20c0-4 3.6-7 8-7s8 3 8 7'/></svg>");
        out.println("  </div>");
        out.println("  <p>Click any student row<br>to view &amp; edit details</p>");
        out.println("</div>");

        // student card
        out.println("<div id='stu-card' style='display:none;'>");

        // student header with spinning avatar ring
        out.println("<div class='stu-header'>");
        out.println("  <div class='stu-avatar-wrap'>");
        out.println("    <div class='stu-avatar-ring'>");
        out.println("      <img id='form-photo' class='stu-avatar' alt='Photo' style='display:none;'>");
        out.println("      <div id='photo-placeholder' class='stu-avatar-ph'>?</div>");
        out.println("    </div>");
        out.println("    <div class='stu-online'></div>");
        out.println("  </div>");
        out.println("  <div class='stu-info'>");
        out.println("    <div class='stu-name' id='disp-name'>&#8212;</div>");
        out.println("    <div class='stu-sub'>Roll: <span id='disp-roll'>&#8212;</span> &nbsp;&middot;&nbsp; <span id='disp-college'></span></div>");
        out.println("  </div>");
        out.println("  <div class='att-badge'><span class='ab-lbl'>ATTEND.</span><span class='ab-val' id='disp-att'>&#8212;</span></div>");
        out.println("</div>");

        // hidden fields
        out.println("<input type='hidden' id='email'>");
        out.println("<input type='hidden' id='name'>");
        out.println("<input type='hidden' id='college'>");

        // ── SECTION 1: FEE DETAILS ──
        out.println("<div class='sec'>");
        out.println("  <button class='sec-btn' onclick='toggleSec(\"sec-fee\")'>");
        out.println("    <span class='sec-left'>");
        out.println("      <span class='sec-ico ico-fee'><svg width='14' height='14' viewBox='0 0 16 16' fill='none'><rect x='1' y='3' width='14' height='10' rx='2' stroke='var(--cyan)' stroke-width='1.5'/><path d='M5 8h6M8 6v4' stroke='var(--cyan)' stroke-width='1.5' stroke-linecap='round'/></svg></span>");
        out.println("      Fee Details");
        out.println("    </span>");
        out.println("    <svg class='sec-chevron' viewBox='0 0 24 24'><polyline points='6 9 12 15 18 9'/></svg>");
        out.println("  </button>");
        out.println("  <div class='sec-body' id='sec-fee'><div class='sec-inner'>");
        out.println("    <div class='fee3'>");
        out.println("      <div class='f3c' style='--fc-color:var(--cyan);--fc-border:rgba(0,229,255,.22);'><div class='f3v' id='fc-total'>&#8212;</div><div class='f3l'>Total</div></div>");
        out.println("      <div class='f3c' style='--fc-color:var(--emerald);--fc-border:rgba(0,217,126,.22);'><div class='f3v' id='fc-paid2'>&#8212;</div><div class='f3l'>Paid</div></div>");
        out.println("      <div class='f3c' style='--fc-color:var(--danger);--fc-border:rgba(244,63,94,.22);'><div class='f3v' id='fc-due2'>&#8212;</div><div class='f3l'>Due</div></div>");
        out.println("    </div>");
        out.println("    <div class='bw'><div class='bm'><span>Paid progress</span><strong id='lbp'>0%</strong></div><div class='bb'><div class='bf bf-green' id='bfp' style='width:0%'></div></div></div>");
        out.println("    <div class='bw'><div class='bm'><span>Remaining due</span><strong id='lbd'>0%</strong></div><div class='bb'><div class='bf bf-red' id='bfd' style='width:0%'></div></div></div>");
        out.println("    <div class='bw'><div class='bm'><span>Attendance</span><strong id='lba'>0%</strong></div><div class='bb'><div class='bf bf-blue' id='bfa' style='width:0%'></div></div></div>");
        out.println("    <div class='fg3'>");
        out.println("      <div class='fi'><label>Total (&#8377;)</label><input id='fee' placeholder='0'></div>");
        out.println("      <div class='fi'><label>Paid (&#8377;)</label><input id='paid' placeholder='0'></div>");
        out.println("      <div class='fi'><label>Due (&#8377;)</label><input id='due' placeholder='0'></div>");
        out.println("    </div>");
        out.println("    <div class='fg2'>");
        out.println("      <div class='fi'><label>Roll No.</label><input id='roll' placeholder='&#8212;'></div>");
        out.println("      <div class='fi'><label>Attendance %</label><input id='att' placeholder='0'></div>");
        out.println("    </div>");
        out.println("  </div></div>");
        out.println("</div>");

        // ── SECTION 2: SEMESTER GRADES ──
        out.println("<div class='sec'>");
        out.println("  <button class='sec-btn' onclick='toggleSec(\"sec-sem\")'>");
        out.println("    <span class='sec-left'>");
        out.println("      <span class='sec-ico ico-sem'><svg width='14' height='14' viewBox='0 0 16 16' fill='none'><rect x='1' y='1' width='6' height='6' rx='1.5' stroke='var(--violet2)' stroke-width='1.5'/><rect x='9' y='1' width='6' height='6' rx='1.5' stroke='var(--violet2)' stroke-width='1.5'/><rect x='1' y='9' width='6' height='6' rx='1.5' stroke='var(--violet2)' stroke-width='1.5'/><rect x='9' y='9' width='6' height='6' rx='1.5' stroke='var(--violet2)' stroke-width='1.5'/></svg></span>");
        out.println("      Semester Grades");
        out.println("    </span>");
        out.println("    <svg class='sec-chevron' viewBox='0 0 24 24'><polyline points='6 9 12 15 18 9'/></svg>");
        out.println("  </button>");
        out.println("  <div class='sec-body' id='sec-sem'><div class='sec-inner'>");
        out.println("    <div class='sem-best'><span>Best semester</span><span id='sem-best-txt'>&#8212;</span></div>");
        out.println("    <div class='sem2'>");
        for (int i = 1; i <= 6; i++) {
            out.println("      <div class='sc' id='scard" + i + "'><div class='sl'>SEM " + i + "</div><div class='sv na'>N/A</div><div class='sb'><div class='sbf' style='width:0%'></div></div></div>");
        }
        out.println("    </div>");
        out.println("    <div class='fg3'>");
        for (int i = 1; i <= 6; i++) {
            out.println("      <div class='fi'><label>SEM " + i + "</label><input id='s" + i + "' placeholder='&#8212;'></div>");
        }
        out.println("    </div>");
        out.println("  </div></div>");
        out.println("</div>");

        // ── SECTION 3: NOTES ──
        out.println("<div class='sec'>");
        out.println("  <button class='sec-btn' onclick='toggleSec(\"sec-note\")'>");
        out.println("    <span class='sec-left'>");
        out.println("      <span class='sec-ico ico-note'><svg width='14' height='14' viewBox='0 0 16 16' fill='none'><rect x='2' y='1' width='12' height='14' rx='2' stroke='var(--emerald)' stroke-width='1.5'/><path d='M5 5h6M5 8h6M5 11h4' stroke='var(--emerald)' stroke-width='1.5' stroke-linecap='round'/></svg></span>");
        out.println("      Notes from College");
        out.println("    </span>");
        out.println("    <svg class='sec-chevron' viewBox='0 0 24 24'><polyline points='6 9 12 15 18 9'/></svg>");
        out.println("  </button>");
        out.println("  <div class='sec-body' id='sec-note'><div class='sec-inner'>");
        out.println("    <div class='notes-view nv-empty' id='notes-view'>No notes added yet.</div>");
        out.println("    <textarea class='notes-edit-area' id='notes' placeholder='Add admin notes about this student&#8230;'></textarea>");
        out.println("    <div class='notes-hint'>");
        out.println("      <svg width='11' height='11' viewBox='0 0 16 16' fill='none'><path d='M11 2l3 3-9 9H2v-3l9-9z' stroke='var(--text3)' stroke-width='1.5' stroke-linejoin='round'/></svg>");
        out.println("      <span>Changes save on Update</span><span id='notes-char'>0 chars</span>");
        out.println("    </div>");
        out.println("  </div></div>");
        out.println("</div>");

        // ── ACTION BUTTONS ──
        out.println("<div class='btn-row2'>");
        out.println("  <button class='btn2 btn2-update' onclick='updateStudent()'>UPDATE</button>");
        out.println("  <button class='btn2 btn2-delete' onclick='deleteStudent()'>DELETE</button>");
        out.println("</div>");

        out.println("</div>"); // end #stu-card
        out.println("</div>"); // end .right
        out.println("</div>"); // end .layout

        out.println("<div id='toast'></div>");
        out.println("<div id='modal'><button id='modal-close'>&#10005;</button><img id='modal-img' src='' alt='Photo'></div>");
        out.println("</body></html>");
    }
}