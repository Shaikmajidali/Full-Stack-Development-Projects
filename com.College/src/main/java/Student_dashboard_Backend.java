//import java.io.IOException;
//import java.io.PrintWriter;
//import java.util.Base64;
//import java.util.List;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.*;
//
//import Model.Data;
//import Model.Data.AttendanceRow;
//import Model.Service;
//
//@WebServlet("/Student_dashboard_Backend")
//public class Student_dashboard_Backend extends HttpServlet {
//
//    @Override
//    protected void doGet(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException { doPost(request, response); }
//
//    @Override
//    protected void doPost(HttpServletRequest request, HttpServletResponse response)
//            throws ServletException, IOException {
//
//        HttpSession session = request.getSession(false);
//        if (session == null || session.getAttribute("EMAIL") == null) {
//            response.sendRedirect("Login_Page.html?error=session");
//            return;
//        }
//
//        String email    = (String) session.getAttribute("EMAIL");
//        String password = (String) session.getAttribute("PASSWORD");
//
//        Service service = new Service();
//        Data d = service.stud_dashboard(email, password != null ? password : "");
//
//        if (d == null) {
//            response.sendRedirect("Login_Page.html?error=invalid");
//            return;
//        }
//
//        response.setContentType("text/html;charset=UTF-8");
//        PrintWriter out = response.getWriter();
//
//        String photo = encode(d.getPHOTO_BYTES());
//        int    att   = parseInt(d.getATTENDANCE());
//
//        List<AttendanceRow> list = d.getAttendanceList();
//
//        // ── semester data ──
//        String[] sems = {
//            safe2(d.getSEM1()), safe2(d.getSEM2()), safe2(d.getSEM3()),
//            safe2(d.getSEM4()), safe2(d.getSEM5()), safe2(d.getSEM6())
//        };
//        double semSum = 0; int semCount = 0;
//        double bestSem = -1; int bestSemIdx = -1;
//        for (int i = 0; i < sems.length; i++) {
//            if (!sems[i].equals("—")) {
//                try {
//                    double v = Double.parseDouble(sems[i]);
//                    semSum += v; semCount++;
//                    if (v > bestSem) { bestSem = v; bestSemIdx = i + 1; }
//                } catch (Exception ignored) {}
//            }
//        }
//        String cgpa = semCount > 0
//            ? String.format("%.2f", semSum / semCount)
//            : "—";
//
//        // ── fee ──
//        double feeTotal = parseDouble(d.getFEE());
//        double feePaid  = parseDouble(d.getPADEFEE());
//        double feeDue   = parseDouble(d.getDUE());
//        int feePct = (feeTotal > 0) ? (int) Math.min(100, Math.round(feePaid / feeTotal * 100)) : 0;
//
//        // ── notes ──
//        String notes = (d.getNOTES() == null || d.getNOTES().trim().isEmpty())
//            ? "" : d.getNOTES().trim();
//
//        // ══════════════════════════════════════════════════════
//        //  HTML START
//        // ══════════════════════════════════════════════════════
//        out.println("<!DOCTYPE html>");
//        out.println("<html lang='en'><head>");
//        out.println("<meta charset='UTF-8'>");
//        out.println("<meta name='viewport' content='width=device-width,initial-scale=1'>");
//        out.println("<title>Student Portal — " + safe(d.getSTUDENT_NAME()) + "</title>");
//        out.println("<link href='https://fonts.googleapis.com/css2?family=Orbitron:wght@400;600;700;900&family=Syne:wght@400;500;600;700;800&family=JetBrains+Mono:wght@300;400;500&display=swap' rel='stylesheet'>");
//
//        // ══════════════════════════════════════════════════════
//        //  CSS
//        // ══════════════════════════════════════════════════════
//        out.println("<style>");
//
//        // ── reset & root ──
//        out.println("*,*::before,*::after{margin:0;padding:0;box-sizing:border-box;}");
//        out.println(":root{");
//        out.println("  --bg:#030711;--surface:#080f1f;--surface2:#0c1628;--surface3:#0f1e35;");
//        out.println("  --border:#162340;--border2:#1e3055;");
//        out.println("  --cyan:#00e5ff;--cyan2:#00b8d4;--cyan-dim:rgba(0,229,255,.12);");
//        out.println("  --violet:#7c3aed;--violet2:#a855f7;--violet-dim:rgba(124,58,237,.12);");
//        out.println("  --emerald:#00d97e;--emerald-dim:rgba(0,217,126,.1);");
//        out.println("  --gold:#f59e0b;--gold-dim:rgba(245,158,11,.1);");
//        out.println("  --danger:#f43f5e;--danger-dim:rgba(244,63,94,.1);");
//        out.println("  --text:#e2eeff;--text2:#8ba3c7;--text3:#4a6585;");
//        out.println("  --glow-cyan:0 0 24px rgba(0,229,255,.35);");
//        out.println("  --glow-violet:0 0 24px rgba(124,58,237,.35);");
//        out.println("  --glow-emerald:0 0 18px rgba(0,217,126,.28);");
//        out.println("  --r:14px;");
//        out.println("}");
//
//        // ── body & background ──
//        out.println("html{scroll-behavior:smooth;}");
//        out.println("body{font-family:'Syne',sans-serif;background:var(--bg);color:var(--text);");
//        out.println("  min-height:100vh;overflow-x:hidden;");
//        out.println("  background-image:");
//        out.println("    radial-gradient(ellipse 70% 50% at 15% 0%,rgba(0,229,255,.06) 0%,transparent 55%),");
//        out.println("    radial-gradient(ellipse 60% 45% at 85% 100%,rgba(124,58,237,.08) 0%,transparent 55%),");
//        out.println("    radial-gradient(ellipse 40% 30% at 50% 50%,rgba(0,217,126,.03) 0%,transparent 60%);");
//        out.println("}");
//
//        // star field
//        out.println(".stars{position:fixed;inset:0;z-index:0;overflow:hidden;pointer-events:none;}");
//        out.println(".stars::before,.stars::after{content:'';position:absolute;inset:0;");
//        out.println("  background-image:radial-gradient(circle,rgba(255,255,255,.55) 1px,transparent 1px);");
//        out.println("  background-size:60px 60px;opacity:.09;}");
//        out.println(".stars::after{background-size:120px 120px;opacity:.05;transform:rotate(15deg);}");
//
//        // scan line effect
//        out.println(".scanlines{position:fixed;inset:0;z-index:1;pointer-events:none;");
//        out.println("  background:repeating-linear-gradient(0deg,transparent,transparent 2px,rgba(0,0,0,.03) 2px,rgba(0,0,0,.03) 4px);}");
//
//        // ── layout wrapper ──
//        out.println(".wrap{position:relative;z-index:2;max-width:1280px;margin:0 auto;padding:0 24px 48px;}");
//
//        // ── top nav ──
//        out.println(".topnav{display:flex;align-items:center;justify-content:space-between;");
//        out.println("  padding:16px 0 24px;border-bottom:1px solid var(--border);margin-bottom:28px;}");
//        out.println(".brand{font-family:'Orbitron',sans-serif;font-weight:900;font-size:1.2rem;");
//        out.println("  background:linear-gradient(90deg,var(--cyan),var(--violet2));");
//        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;letter-spacing:.1em;}");
//        out.println(".brand-sub{font-size:.6rem;color:var(--text3);font-family:'JetBrains Mono',monospace;");
//        out.println("  letter-spacing:.18em;margin-top:2px;-webkit-text-fill-color:var(--text3);}");
//        out.println(".nav-right{display:flex;align-items:center;gap:14px;}");
//        out.println(".live-dot{width:8px;height:8px;border-radius:50%;background:var(--emerald);");
//        out.println("  box-shadow:0 0 10px var(--emerald);animation:pulse-dot 2s ease infinite;}");
//        out.println("@keyframes pulse-dot{0%,100%{opacity:1;transform:scale(1)}50%{opacity:.5;transform:scale(1.3)}}");
//        out.println(".nav-label{font-family:'JetBrains Mono',monospace;font-size:.7rem;color:var(--text3);letter-spacing:.1em;}");
//        out.println(".logout-btn{font-family:'Orbitron',sans-serif;font-size:.58rem;font-weight:600;");
//        out.println("  letter-spacing:.12em;color:var(--text2);background:var(--surface2);border:1px solid var(--border2);");
//        out.println("  border-radius:8px;padding:7px 14px;cursor:pointer;text-decoration:none;transition:all .2s;}");
//        out.println(".logout-btn:hover{border-color:var(--danger);color:var(--danger);}");
//
//        // ── HERO CARD ──
//        out.println(".hero{position:relative;background:linear-gradient(135deg,var(--surface) 0%,var(--surface2) 100%);");
//        out.println("  border:1px solid var(--border2);border-radius:20px;padding:28px 32px;");
//        out.println("  margin-bottom:24px;overflow:hidden;animation:fadeUp .6s ease both;}");
//        out.println("@keyframes fadeUp{from{opacity:0;transform:translateY(20px)}to{opacity:1;transform:translateY(0)}}");
//        out.println(".hero::before{content:'';position:absolute;top:-80px;right:-80px;width:280px;height:280px;");
//        out.println("  border-radius:50%;background:radial-gradient(circle,rgba(0,229,255,.07),transparent 70%);}");
//        out.println(".hero::after{content:'';position:absolute;bottom:-60px;left:-60px;width:200px;height:200px;");
//        out.println("  border-radius:50%;background:radial-gradient(circle,rgba(124,58,237,.06),transparent 70%);}");
//        out.println(".hero-inner{position:relative;z-index:1;display:flex;align-items:center;gap:24px;flex-wrap:wrap;}");
//        out.println(".avatar-wrap{position:relative;flex-shrink:0;}");
//        out.println(".avatar-ring{width:96px;height:96px;border-radius:50%;padding:3px;");
//        out.println("  background:conic-gradient(var(--cyan),var(--violet2),var(--cyan));");
//        out.println("  animation:spin-ring 8s linear infinite;}");
//        out.println("@keyframes spin-ring{to{transform:rotate(360deg)}}");
//        out.println(".avatar-img{width:90px;height:90px;border-radius:50%;object-fit:cover;");
//        out.println("  border:3px solid var(--bg);display:block;}");
//        out.println(".avatar-placeholder{width:90px;height:90px;border-radius:50%;");
//        out.println("  background:linear-gradient(135deg,var(--violet),var(--cyan2));");
//        out.println("  display:flex;align-items:center;justify-content:center;");
//        out.println("  font-family:'Orbitron',sans-serif;font-size:1.8rem;font-weight:700;color:#fff;}");
//        out.println(".avatar-badge{position:absolute;bottom:2px;right:2px;width:22px;height:22px;");
//        out.println("  background:var(--emerald);border-radius:50%;border:2px solid var(--bg);");
//        out.println("  box-shadow:var(--glow-emerald);display:flex;align-items:center;justify-content:center;}");
//        out.println(".avatar-badge svg{width:10px;height:10px;stroke:#000;stroke-width:2.5;}");
//        out.println(".hero-info{flex:1;min-width:0;}");
//        out.println(".hero-greeting{font-size:.72rem;color:var(--text3);font-family:'JetBrains Mono',monospace;");
//        out.println("  letter-spacing:.14em;margin-bottom:6px;text-transform:uppercase;}");
//        out.println(".hero-name{font-family:'Orbitron',sans-serif;font-size:1.65rem;font-weight:700;");
//        out.println("  background:linear-gradient(90deg,var(--text),var(--cyan));");
//        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;");
//        out.println("  line-height:1.1;margin-bottom:8px;}");
//        out.println(".hero-meta{display:flex;flex-wrap:wrap;gap:12px;margin-top:6px;}");
//        out.println(".meta-chip{display:inline-flex;align-items:center;gap:6px;");
//        out.println("  background:rgba(255,255,255,.04);border:1px solid var(--border2);");
//        out.println("  border-radius:20px;padding:4px 12px;font-size:.76rem;color:var(--text2);}");
//        out.println(".meta-chip svg{width:12px;height:12px;stroke:var(--cyan);stroke-width:2;fill:none;}");
//        out.println(".hero-stats{display:flex;gap:20px;margin-left:auto;flex-wrap:wrap;justify-content:flex-end;}");
//        out.println(".hstat{text-align:center;}");
//        out.println(".hstat-val{font-family:'Orbitron',sans-serif;font-size:1.5rem;font-weight:700;");
//        out.println("  background:linear-gradient(135deg,var(--cyan),var(--violet2));");
//        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;line-height:1.1;}");
//        out.println(".hstat-lbl{font-size:.62rem;color:var(--text3);letter-spacing:.1em;text-transform:uppercase;margin-top:3px;font-family:'JetBrains Mono',monospace;}");
//        out.println(".hstat-divider{width:1px;background:var(--border2);align-self:stretch;}");
//
//        // ── GRID ──
//        out.println(".grid2{display:grid;grid-template-columns:1fr 1fr;gap:18px;margin-bottom:18px;animation:fadeUp .6s .1s ease both;}");
//        out.println(".grid3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:18px;margin-bottom:18px;animation:fadeUp .6s .15s ease both;}");
//        out.println("@media(max-width:900px){.grid2,.grid3{grid-template-columns:1fr;}}");
//        out.println("@media(max-width:600px){.hero-inner{flex-direction:column;text-align:center;} .hero-stats{margin-left:0;justify-content:center;}}");
//
//        // ── BASE CARD ──
//        out.println(".card{background:var(--surface);border:1px solid var(--border);border-radius:var(--r);padding:20px 22px;");
//        out.println("  position:relative;overflow:hidden;transition:border-color .25s,box-shadow .25s;}");
//        out.println(".card:hover{border-color:var(--border2);}");
//        out.println(".card-accent{position:absolute;top:0;left:0;width:100%;height:3px;}");
//        out.println(".ca-cyan{background:linear-gradient(90deg,var(--cyan),var(--violet2));}");
//        out.println(".ca-violet{background:linear-gradient(90deg,var(--violet2),var(--violet));}");
//        out.println(".ca-emerald{background:linear-gradient(90deg,var(--emerald),var(--cyan));}");
//        out.println(".ca-gold{background:linear-gradient(90deg,var(--gold),#f97316);}");
//        out.println(".ca-danger{background:linear-gradient(90deg,var(--danger),#f97316);}");
//        out.println(".card-title{font-family:'Orbitron',sans-serif;font-size:.72rem;font-weight:600;");
//        out.println("  color:var(--text3);letter-spacing:.15em;text-transform:uppercase;margin-bottom:16px;");
//        out.println("  display:flex;align-items:center;gap:8px;}");
//        out.println(".card-title-dot{width:6px;height:6px;border-radius:50%;flex-shrink:0;}");
//        out.println(".dot-cyan{background:var(--cyan);box-shadow:0 0 6px var(--cyan);}");
//        out.println(".dot-violet{background:var(--violet2);box-shadow:0 0 6px var(--violet2);}");
//        out.println(".dot-emerald{background:var(--emerald);box-shadow:0 0 6px var(--emerald);}");
//        out.println(".dot-gold{background:var(--gold);box-shadow:0 0 6px var(--gold);}");
//        out.println(".dot-danger{background:var(--danger);}");
//
//        // ── ATTENDANCE RING ──
//        out.println(".att-wrap{display:flex;align-items:center;gap:22px;}");
//        out.println(".ring-svg{width:100px;height:100px;flex-shrink:0;}");
//        out.println(".ring-bg{fill:none;stroke:var(--border2);stroke-width:7;}");
//        out.println(".ring-fill{fill:none;stroke-width:7;stroke-linecap:round;transition:stroke-dashoffset 1.2s cubic-bezier(.4,0,.2,1);}");
//        out.println(".ring-text{font-family:'Orbitron',sans-serif;font-size:14px;font-weight:700;fill:var(--text);}");
//        out.println(".ring-sub{font-size:8px;fill:var(--text3);font-family:'JetBrains Mono',monospace;}");
//        out.println(".att-info{flex:1;}");
//        out.println(".att-status{display:inline-flex;align-items:center;gap:6px;padding:4px 12px;");
//        out.println("  border-radius:20px;font-size:.74rem;font-weight:600;letter-spacing:.05em;margin-bottom:10px;}");
//        out.println(".as-good{background:var(--emerald-dim);color:var(--emerald);border:1px solid rgba(0,217,126,.25);}");
//        out.println(".as-avg{background:var(--gold-dim);color:var(--gold);border:1px solid rgba(245,158,11,.25);}");
//        out.println(".as-bad{background:var(--danger-dim);color:var(--danger);border:1px solid rgba(244,63,94,.25);}");
//        out.println(".att-note{font-size:.76rem;color:var(--text2);line-height:1.55;}");
//
//        // ── PROGRESS BAR ──
//        out.println(".pbar-wrap{margin-bottom:10px;}");
//        out.println(".pbar-head{display:flex;justify-content:space-between;margin-bottom:5px;}");
//        out.println(".pbar-label{font-size:.74rem;color:var(--text2);}");
//        out.println(".pbar-val{font-family:'JetBrains Mono',monospace;font-size:.72rem;font-weight:500;}");
//        out.println(".pbar-track{height:6px;background:var(--border2);border-radius:4px;overflow:hidden;}");
//        out.println(".pbar-fill{height:100%;border-radius:4px;transition:width 1.1s cubic-bezier(.4,0,.2,1);}");
//        out.println(".pb-cyan{background:linear-gradient(90deg,var(--cyan2),var(--cyan));}");
//        out.println(".pb-emerald{background:linear-gradient(90deg,#00b865,var(--emerald));}");
//        out.println(".pb-danger{background:linear-gradient(90deg,#c0002a,var(--danger));}");
//        out.println(".pb-violet{background:linear-gradient(90deg,var(--violet),var(--violet2));}");
//        out.println(".pb-gold{background:linear-gradient(90deg,#d97706,var(--gold));}");
//
//        // ── FEE MINI CARDS ──
//        out.println(".fee3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:10px;margin-bottom:16px;}");
//        out.println(".f3{border-radius:10px;padding:12px 10px;text-align:center;border:1px solid var(--fc-bdr);");
//        out.println("  position:relative;overflow:hidden;transition:transform .2s;}");
//        out.println(".f3:hover{transform:translateY(-3px);}");
//        out.println(".f3::after{content:'';position:absolute;inset:0;background:var(--fc-clr);opacity:.07;pointer-events:none;}");
//        out.println(".f3v{font-family:'Orbitron',sans-serif;font-size:.75rem;font-weight:700;color:var(--fc-clr);overflow:hidden;text-overflow:ellipsis;white-space:nowrap;}");
//        out.println(".f3l{font-size:.58rem;color:var(--text3);letter-spacing:.08em;text-transform:uppercase;margin-top:3px;}");
//
//        // ── SEMESTER CARDS ──
//        out.println(".sem-grid{display:grid;grid-template-columns:repeat(3,1fr);gap:10px;margin-bottom:14px;}");
//        out.println(".sc{background:var(--surface2);border:1px solid var(--border);border-radius:10px;");
//        out.println("  padding:12px;text-align:center;position:relative;overflow:hidden;transition:all .25s;}");
//        out.println(".sc.has{border-color:rgba(124,58,237,.38);}");
//        out.println(".sc.has:hover{border-color:var(--violet2);transform:translateY(-3px);box-shadow:var(--glow-violet);}");
//        out.println(".sc.best{border-color:var(--gold);box-shadow:0 0 16px rgba(245,158,11,.25);}");
//        out.println(".sc-lbl{font-family:'JetBrains Mono',monospace;font-size:.6rem;color:var(--text3);");
//        out.println("  letter-spacing:.1em;text-transform:uppercase;margin-bottom:5px;}");
//        out.println(".sc-val{font-family:'Orbitron',sans-serif;font-size:1rem;font-weight:700;color:var(--text);}");
//        out.println(".sc-val.na{font-size:.72rem;color:var(--text3);font-family:'Syne',sans-serif;font-weight:400;}");
//        out.println(".sc-bar{height:3px;border-radius:2px;background:rgba(255,255,255,.07);margin-top:6px;overflow:hidden;}");
//        out.println(".sc-fill{height:100%;border-radius:2px;background:linear-gradient(90deg,var(--violet),var(--cyan));transition:width 1s ease .3s;}");
//        out.println(".best-crown{position:absolute;top:5px;right:6px;font-size:.65rem;}");
//
//        // ── CGPA DISPLAY ──
//        out.println(".cgpa-hero{display:flex;align-items:center;gap:16px;padding:16px;");
//        out.println("  background:linear-gradient(135deg,var(--violet-dim),var(--cyan-dim));");
//        out.println("  border:1px solid rgba(124,58,237,.25);border-radius:12px;margin-bottom:14px;}");
//        out.println(".cgpa-val{font-family:'Orbitron',sans-serif;font-size:2.2rem;font-weight:900;");
//        out.println("  background:linear-gradient(135deg,var(--violet2),var(--cyan));");
//        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;line-height:1;flex-shrink:0;}");
//        out.println(".cgpa-info{flex:1;}");
//        out.println(".cgpa-label{font-size:.68rem;color:var(--text3);letter-spacing:.12em;text-transform:uppercase;font-family:'JetBrains Mono',monospace;margin-bottom:4px;}");
//        out.println(".cgpa-sub{font-size:.8rem;color:var(--text2);}");
//
//        // ── ATTENDANCE TABLE ──
//        out.println(".att-table{width:100%;border-collapse:collapse;}");
//        out.println(".att-table th{padding:8px 12px;font-family:'JetBrains Mono',monospace;font-size:.6rem;");
//        out.println("  letter-spacing:.12em;color:var(--text3);text-align:center;border-bottom:1px solid var(--border);text-transform:uppercase;}");
//        out.println(".att-table td{padding:9px 12px;font-size:.8rem;text-align:center;border-bottom:1px solid rgba(22,35,64,.5);}");
//        out.println(".att-table tbody tr{transition:background .18s;}");
//        out.println(".att-table tbody tr:hover{background:rgba(255,255,255,.025);}");
//        out.println(".pct-pill{display:inline-flex;align-items:center;gap:4px;padding:2px 10px;border-radius:12px;font-family:'JetBrains Mono',monospace;font-size:.72rem;font-weight:500;}");
//        out.println(".pct-good{background:var(--emerald-dim);color:var(--emerald);}");
//        out.println(".pct-avg{background:var(--gold-dim);color:var(--gold);}");
//        out.println(".pct-bad{background:var(--danger-dim);color:var(--danger);}");
//
//        // monthly bar chart
//        out.println(".month-bars{display:flex;align-items:flex-end;gap:6px;height:90px;margin-bottom:8px;}");
//        out.println(".mbar-col{flex:1;display:flex;flex-direction:column;align-items:center;gap:3px;}");
//        out.println(".mbar-val{font-family:'JetBrains Mono',monospace;font-size:.55rem;color:var(--text3);}");
//        out.println(".mbar{width:100%;border-radius:3px 3px 0 0;transition:height 1s cubic-bezier(.4,0,.2,1),opacity .5s;}");
//        out.println(".mbar-label{font-size:.58rem;color:var(--text3);font-family:'JetBrains Mono',monospace;white-space:nowrap;}");
//
//        // ── NOTES CARD ──
//        out.println(".notes-box{background:linear-gradient(135deg,rgba(0,217,126,.05),rgba(0,229,255,.04));");
//        out.println("  border:1px solid rgba(0,217,126,.2);border-radius:12px;padding:16px;");
//        out.println("  font-size:.84rem;color:var(--text2);line-height:1.7;min-height:60px;}");
//        out.println(".notes-empty{color:var(--text3);font-style:italic;font-size:.8rem;}");
//        out.println(".notes-icon{font-size:1rem;margin-bottom:8px;display:block;}");
//
//        // ── QUICK STATS ROW ──
//        out.println(".qstat-row{display:grid;grid-template-columns:repeat(4,1fr);gap:14px;margin-bottom:18px;animation:fadeUp .6s .05s ease both;}");
//        out.println("@media(max-width:700px){.qstat-row{grid-template-columns:1fr 1fr;}}");
//        out.println(".qstat{background:var(--surface);border:1px solid var(--border);border-radius:var(--r);");
//        out.println("  padding:16px 18px;position:relative;overflow:hidden;transition:all .22s;}");
//        out.println(".qstat:hover{border-color:var(--border2);transform:translateY(-3px);}");
//        out.println(".qstat-icon{width:36px;height:36px;border-radius:10px;display:flex;align-items:center;");
//        out.println("  justify-content:center;margin-bottom:10px;flex-shrink:0;}");
//        out.println(".qi-cyan{background:var(--cyan-dim);}");
//        out.println(".qi-violet{background:var(--violet-dim);}");
//        out.println(".qi-emerald{background:var(--emerald-dim);}");
//        out.println(".qi-gold{background:var(--gold-dim);}");
//        out.println(".qstat-val{font-family:'Orbitron',sans-serif;font-size:1.3rem;font-weight:700;line-height:1;margin-bottom:4px;}");
//        out.println(".qv-cyan{color:var(--cyan);}");
//        out.println(".qv-violet{color:var(--violet2);}");
//        out.println(".qv-emerald{color:var(--emerald);}");
//        out.println(".qv-gold{color:var(--gold);}");
//        out.println(".qstat-lbl{font-size:.68rem;color:var(--text3);letter-spacing:.08em;text-transform:uppercase;font-family:'JetBrains Mono',monospace;}");
//        out.println(".qstat-glow{position:absolute;top:-20px;right:-20px;width:70px;height:70px;border-radius:50%;opacity:.08;}");
//        out.println(".qg-cyan{background:var(--cyan);}");
//        out.println(".qg-violet{background:var(--violet2);}");
//        out.println(".qg-emerald{background:var(--emerald);}");
//        out.println(".qg-gold{background:var(--gold);}");
//
//        // ── SECTION HEADER ──
//        out.println(".section-header{display:flex;align-items:center;gap:12px;margin-bottom:18px;animation:fadeUp .6s .2s ease both;}");
//        out.println(".sh-line{flex:1;height:1px;background:linear-gradient(90deg,var(--border2),transparent);}");
//        out.println(".sh-title{font-family:'Orbitron',sans-serif;font-size:.78rem;font-weight:700;");
//        out.println("  color:var(--text3);letter-spacing:.18em;text-transform:uppercase;white-space:nowrap;}");
//        out.println(".sh-dot{width:5px;height:5px;border-radius:50%;background:var(--cyan);box-shadow:0 0 6px var(--cyan);}");
//
//        // ── FULL ATTENDANCE SECTION ──
//        out.println(".full-att{animation:fadeUp .6s .25s ease both;}");
//
//        out.println("</style>");
//
//        // ══════════════════════════════════════════════════════
//        //  JS
//        // ══════════════════════════════════════════════════════
//        out.println("<script>");
//        out.println("window.addEventListener('load',function(){");
//
//        // animate attendance ring
//        out.println("  var r=38,circ=2*Math.PI*r;");
//        out.println("  var pct=" + att + ";");
//        out.println("  var offset=circ*(1-pct/100);");
//        out.println("  setTimeout(function(){");
//        out.println("    var fill=document.getElementById('ring-fill');");
//        out.println("    if(fill){fill.style.strokeDashoffset=offset;}");
//        out.println("  },200);");
//
//        // animate progress bars (data attributes carry target widths)
//        out.println("  setTimeout(function(){");
//        out.println("    document.querySelectorAll('.pbar-fill[data-w]').forEach(function(el){");
//        out.println("      el.style.width=el.getAttribute('data-w')+'%';");
//        out.println("    });");
//        out.println("  },300);");
//
//        // animate semester card bars
//        out.println("  setTimeout(function(){");
//        out.println("    document.querySelectorAll('.sc-fill[data-w]').forEach(function(el){");
//        out.println("      el.style.width=el.getAttribute('data-w')+'%';");
//        out.println("    });");
//        out.println("  },400);");
//
//        // animate monthly bars
//        out.println("  setTimeout(function(){");
//        out.println("    document.querySelectorAll('.mbar[data-h]').forEach(function(el){");
//        out.println("      el.style.height=el.getAttribute('data-h')+'px';");
//        out.println("    });");
//        out.println("  },400);");
//
//        out.println("});");
//        out.println("</script>");
//
//        out.println("</head><body>");
//        out.println("<div class='stars'></div>");
//        out.println("<div class='scanlines'></div>");
//        out.println("<div class='wrap'>");
//
//        // ── TOP NAV ──
//        out.println("<nav class='topnav'>");
//        out.println("  <div>");
//        out.println("    <div class='brand'>EDUSYNC</div>");
//        out.println("    <div class='brand-sub'>STUDENT PORTAL</div>");
//        out.println("  </div>");
//        out.println("  <div class='nav-right'>");
//        out.println("    <div class='live-dot'></div>");
//        out.println("    <span class='nav-label'>LIVE SESSION</span>");
//        out.println("    <a href='Login_Page.html' class='logout-btn'>LOGOUT</a>");
//        out.println("  </div>");
//        out.println("</nav>");
//
//        // ── HERO ──
//        out.println("<div class='hero'>");
//        out.println("  <div class='hero-inner'>");
//        out.println("    <div class='avatar-wrap'>");
//        out.println("      <div class='avatar-ring'>");
//        if (!photo.isEmpty()) {
//            out.println("        <img class='avatar-img' src='data:image/jpeg;base64," + photo + "' alt='Photo'>");
//        } else {
//            String initial = (d.getSTUDENT_NAME() != null && !d.getSTUDENT_NAME().isEmpty())
//                ? String.valueOf(d.getSTUDENT_NAME().trim().charAt(0)).toUpperCase() : "?";
//            out.println("        <div class='avatar-placeholder'>" + initial + "</div>");
//        }
//        out.println("      </div>");
//        out.println("      <div class='avatar-badge'><svg viewBox='0 0 24 24'><polyline points='20 6 9 17 4 12'/></svg></div>");
//        out.println("    </div>");
//        out.println("    <div class='hero-info'>");
//        out.println("      <div class='hero-greeting'>WELCOME BACK</div>");
//        out.println("      <div class='hero-name'>" + safe(d.getSTUDENT_NAME()) + "</div>");
//        out.println("      <div class='hero-meta'>");
//        if (!safe(d.getROLL_NO()).equals("—")) {
//            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><rect x='5' y='2' width='14' height='20' rx='2'/><line x1='9' y1='7' x2='15' y2='7'/><line x1='9' y1='11' x2='15' y2='11'/><line x1='9' y1='15' x2='13' y2='15'/></svg>" + safe(d.getROLL_NO()) + "</span>");
//        }
//        if (!safe(d.getCOLLEGE()).equals("—")) {
//            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><path d='M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z'/></svg>" + safe(d.getCOLLEGE()) + "</span>");
//        }
//        if (!safe(d.getEMAIL()).equals("—")) {
//            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><path d='M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z'/><polyline points='22,6 12,13 2,6'/></svg>" + safe(d.getEMAIL()) + "</span>");
//        }
//        if (!safe(d.getPHONE()).equals("—")) {
//            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><path d='M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07A19.5 19.5 0 0 1 4.69 12 19.79 19.79 0 0 1 1.61 3.31 2 2 0 0 1 3.6 1h3a2 2 0 0 1 2 1.72c.127.96.361 1.903.7 2.81a2 2 0 0 1-.45 2.11L7.91 8.6a16 16 0 0 0 6 6l.94-.94a2 2 0 0 1 2.11-.45c.907.339 1.85.573 2.81.7A2 2 0 0 1 22 16.92z'/></svg>" + safe(d.getPHONE()) + "</span>");
//        }
//        out.println("      </div>");
//        out.println("    </div>");
//        out.println("    <div class='hero-stats'>");
//        out.println("      <div class='hstat'><div class='hstat-val'>" + att + "%</div><div class='hstat-lbl'>Attendance</div></div>");
//        out.println("      <div class='hstat-divider'></div>");
//        out.println("      <div class='hstat'><div class='hstat-val'>" + cgpa + "</div><div class='hstat-lbl'>Avg CGPA</div></div>");
//        out.println("      <div class='hstat-divider'></div>");
//        out.println("      <div class='hstat'><div class='hstat-val'>" + feePct + "%</div><div class='hstat-lbl'>Fee Paid</div></div>");
//        out.println("    </div>");
//        out.println("  </div>");
//        out.println("</div>"); // hero
//
//        // ── QUICK STATS ──
//        out.println("<div class='qstat-row'>");
//
//        // attendance
//        String attColor = att >= 75 ? "cyan" : att >= 50 ? "gold" : "violet";
//        out.println("  <div class='qstat'>");
//        out.println("    <div class='qstat-glow qg-" + attColor + "'></div>");
//        out.println("    <div class='qstat-icon qi-" + attColor + "'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--" + attColor + ")' stroke-width='2'><path d='M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2'/><circle cx='9' cy='7' r='4'/><path d='M23 21v-2a4 4 0 0 0-3-3.87'/><path d='M16 3.13a4 4 0 0 1 0 7.75'/></svg></div>");
//        out.println("    <div class='qstat-val qv-" + attColor + "'>" + att + "%</div>");
//        out.println("    <div class='qstat-lbl'>Attendance</div>");
//        out.println("  </div>");
//
//        // cgpa
//        out.println("  <div class='qstat'>");
//        out.println("    <div class='qstat-glow qg-violet'></div>");
//        out.println("    <div class='qstat-icon qi-violet'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--violet2)' stroke-width='2'><path d='M22 10v6M2 10l10-9 10 9-10 9-10-9z'/></svg></div>");
//        out.println("    <div class='qstat-val qv-violet'>" + cgpa + "</div>");
//        out.println("    <div class='qstat-lbl'>Avg CGPA</div>");
//        out.println("  </div>");
//
//        // fee paid
//        String feeColor = feePct >= 80 ? "emerald" : feePct >= 40 ? "gold" : "violet";
//        out.println("  <div class='qstat'>");
//        out.println("    <div class='qstat-glow qg-" + feeColor + "'></div>");
//        out.println("    <div class='qstat-icon qi-" + feeColor + "'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--" + feeColor + ")' stroke-width='2'><rect x='1' y='4' width='22' height='16' rx='2'/><line x1='1' y1='10' x2='23' y2='10'/></svg></div>");
//        out.println("    <div class='qstat-val qv-" + feeColor + "'>" + feePct + "%</div>");
//        out.println("    <div class='qstat-lbl'>Fee Paid</div>");
//        out.println("  </div>");
//
//        // best semester
//        out.println("  <div class='qstat'>");
//        out.println("    <div class='qstat-glow qg-gold'></div>");
//        out.println("    <div class='qstat-icon qi-gold'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--gold)' stroke-width='2'><polygon points='12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2'/></svg></div>");
//        out.println("    <div class='qstat-val qv-gold'>" + (bestSemIdx > 0 ? "SEM " + bestSemIdx : "—") + "</div>");
//        out.println("    <div class='qstat-lbl'>Best Semester</div>");
//        out.println("  </div>");
//
//        out.println("</div>"); // qstat-row
//
//        // ── SECTION: ACADEMICS & FEE ──
//        out.println("<div class='section-header'>");
//        out.println("  <div class='sh-dot'></div>");
//        out.println("  <div class='sh-title'>Academics & Finance</div>");
//        out.println("  <div class='sh-line'></div>");
//        out.println("</div>");
//
//        out.println("<div class='grid2'>");
//
//        // ── SEMESTER GRADES CARD ──
//        out.println("<div class='card' style='animation:fadeUp .6s .18s ease both;'>");
//        out.println("  <div class='card-accent ca-violet'></div>");
//        out.println("  <div class='card-title'><span class='card-title-dot dot-violet'></span>Semester Performance</div>");
//
//        // CGPA hero display
//        out.println("  <div class='cgpa-hero'>");
//        out.println("    <div class='cgpa-val'>" + cgpa + "</div>");
//        out.println("    <div class='cgpa-info'>");
//        out.println("      <div class='cgpa-label'>Overall CGPA / Average</div>");
//        out.println("      <div class='cgpa-sub'>" + semCount + " semester" + (semCount != 1 ? "s" : "") + " completed"
//            + (bestSemIdx > 0 ? " &nbsp;·&nbsp; Best: SEM " + bestSemIdx + " (" + (int) bestSem + ")" : "") + "</div>");
//        out.println("    </div>");
//        out.println("  </div>");
//
//        // semester cards grid
//        out.println("  <div class='sem-grid'>");
//        for (int i = 0; i < 6; i++) {
//            String sv = sems[i];
//            boolean has = !sv.equals("—");
//            boolean isBest = (i + 1) == bestSemIdx;
//            double semD = 0; boolean numOk = false;
//            try { semD = Double.parseDouble(sv); numOk = true; } catch (Exception ignored) {}
//            int barW = 0;
//            if (has && numOk) barW = semD > 10 ? (int) Math.min(100, semD) : (int) Math.min(100, semD * 10);
//
//            out.print("    <div class='sc");
//            if (has) out.print(" has");
//            if (isBest) out.print(" best");
//            out.println("'>");
//            if (isBest) out.println("      <div class='best-crown'>&#9733;</div>");
//            out.println("      <div class='sc-lbl'>SEM " + (i + 1) + "</div>");
//            if (has) {
//                out.println("      <div class='sc-val'>" + safe(sv) + "</div>");
//            } else {
//                out.println("      <div class='sc-val na'>N/A</div>");
//            }
//            out.println("      <div class='sc-bar'><div class='sc-fill' data-w='" + barW + "' style='width:0%'></div></div>");
//            out.println("    </div>");
//        }
//        out.println("  </div>"); // sem-grid
//
//        // overall progress bar per semester
//        for (int i = 0; i < 6; i++) {
//            String sv = sems[i];
//            if (sv.equals("—")) continue;
//            double semD = 0; boolean numOk = false;
//            try { semD = Double.parseDouble(sv); numOk = true; } catch (Exception ignored) {}
//            if (!numOk) continue;
//            int barW = semD > 10 ? (int) Math.min(100, semD) : (int) Math.min(100, semD * 10);
//            String[] barColors = {"pb-cyan","pb-violet","pb-emerald","pb-gold","pb-cyan","pb-violet"};
//            out.println("  <div class='pbar-wrap'>");
//            out.println("    <div class='pbar-head'><span class='pbar-label'>Semester " + (i + 1) + "</span>");
//            out.println("    <span class='pbar-val' style='color:var(--text2)'>" + sv + (semD <= 10 ? " CGPA" : "%") + "</span></div>");
//            out.println("    <div class='pbar-track'><div class='pbar-fill " + barColors[i] + "' data-w='" + barW + "' style='width:0%'></div></div>");
//            out.println("  </div>");
//        }
//
//        out.println("</div>"); // semester card
//
//        // ── FEE DETAILS CARD ──
//        out.println("<div class='card' style='animation:fadeUp .6s .22s ease both;'>");
//        out.println("  <div class='card-accent ca-cyan'></div>");
//        out.println("  <div class='card-title'><span class='card-title-dot dot-cyan'></span>Fee Details</div>");
//
//        // fee 3-col summary
//        out.println("  <div class='fee3'>");
//        String fTot = feeTotal > 0 ? "₹" + String.format("%,.0f", feeTotal) : "—";
//        String fPaid = feePaid > 0 ? "₹" + String.format("%,.0f", feePaid) : "—";
//        String fDue  = feeDue  > 0 ? "₹" + String.format("%,.0f", feeDue)  : "—";
//        out.println("    <div class='f3' style='--fc-clr:var(--cyan);--fc-bdr:rgba(0,229,255,.2);'><div class='f3v'>" + fTot  + "</div><div class='f3l'>Total</div></div>");
//        out.println("    <div class='f3' style='--fc-clr:var(--emerald);--fc-bdr:rgba(0,217,126,.2);'><div class='f3v'>" + fPaid + "</div><div class='f3l'>Paid</div></div>");
//        out.println("    <div class='f3' style='--fc-clr:var(--danger);--fc-bdr:rgba(244,63,94,.2);'><div class='f3v'>" + fDue  + "</div><div class='f3l'>Due</div></div>");
//        out.println("  </div>");
//
//        // progress bars
//        out.println("  <div class='pbar-wrap'>");
//        out.println("    <div class='pbar-head'><span class='pbar-label'>Payment Progress</span><span class='pbar-val' style='color:var(--emerald)'>" + feePct + "%</span></div>");
//        out.println("    <div class='pbar-track'><div class='pbar-fill pb-emerald' data-w='" + feePct + "' style='width:0%'></div></div>");
//        out.println("  </div>");
//        out.println("  <div class='pbar-wrap'>");
//        int duePct = 100 - feePct;
//        out.println("    <div class='pbar-head'><span class='pbar-label'>Amount Due</span><span class='pbar-val' style='color:var(--danger)'>" + duePct + "%</span></div>");
//        out.println("    <div class='pbar-track'><div class='pbar-fill pb-danger' data-w='" + duePct + "' style='width:0%'></div></div>");
//        out.println("  </div>");
//
//        // fee status indicator
//        String feeStatusClass = feeDue <= 0 ? "as-good" : feePct >= 50 ? "as-avg" : "as-bad";
//        String feeStatusTxt   = feeDue <= 0 ? "✓ Fully Paid" : "⚠ Balance Due";
//        out.println("  <br><span class='att-status " + feeStatusClass + "'>" + feeStatusTxt + "</span>");
//
//        // attendance ring in same card area
//        out.println("  <div style='margin-top:20px;'>");
//        out.println("    <div class='card-title' style='margin-bottom:12px;'><span class='card-title-dot dot-emerald'></span>Attendance Overview</div>");
//        out.println("    <div class='att-wrap'>");
//
//        // ring SVG
//        double circ = 2 * Math.PI * 38;
//        double offset = circ * (1 - att / 100.0);
//        String ringColor = att >= 75 ? "var(--emerald)" : att >= 50 ? "var(--gold)" : "var(--danger)";
//
//        out.println("    <svg class='ring-svg' viewBox='0 0 100 100'>");
//        out.println("      <defs><linearGradient id='rg' x1='0%' y1='0%' x2='100%' y2='100%'>");
//        out.println("        <stop offset='0%' stop-color='" + ringColor + "'/>");
//        out.println("        <stop offset='100%' stop-color='var(--cyan)'/>");
//        out.println("      </linearGradient></defs>");
//        out.println("      <circle class='ring-bg' cx='50' cy='50' r='38'/>");
//        out.println("      <circle id='ring-fill' class='ring-fill' cx='50' cy='50' r='38'");
//        out.println("        stroke='url(#rg)'");
//        out.printf ("        stroke-dasharray='%.2f'%n", circ);
//        out.printf ("        stroke-dashoffset='%.2f'%n", circ);
//        out.println("        transform='rotate(-90 50 50)'/>");
//        out.println("      <text class='ring-text' x='50' y='47' text-anchor='middle'>" + att + "%</text>");
//        out.println("      <text class='ring-sub' x='50' y='57' text-anchor='middle'>ATTENDANCE</text>");
//        out.println("    </svg>");
//
//        out.println("    <div class='att-info'>");
//        String attClass = att >= 75 ? "as-good" : att >= 50 ? "as-avg" : "as-bad";
//        String attTxt   = att >= 75 ? "✓ On Track" : att >= 50 ? "⚠ Below Ideal" : "✗ Critical";
//        out.println("      <span class='att-status " + attClass + "'>" + attTxt + "</span>");
//        String attMsg = att >= 75
//            ? "Great attendance! Keep maintaining this record for exam eligibility."
//            : att >= 50
//            ? "Attendance below 75%. Improve soon to meet eligibility requirements."
//            : "Attendance critically low. Immediate improvement required!";
//        out.println("      <div class='att-note'>" + attMsg + "</div>");
//        out.println("    </div>");
//        out.println("    </div>"); // att-wrap
//        out.println("  </div>");
//
//        out.println("</div>"); // fee card
//        out.println("</div>"); // grid2
//
//        // ── SECTION: ATTENDANCE HISTORY ──
//        out.println("<div class='section-header full-att'>");
//        out.println("  <div class='sh-dot'></div>");
//        out.println("  <div class='sh-title'>Attendance History</div>");
//        out.println("  <div class='sh-line'></div>");
//        out.println("</div>");
//
//        out.println("<div class='grid2 full-att'>");
//
//        // ── MONTHLY BAR CHART ──
//        out.println("<div class='card' style='animation:fadeUp .6s .28s ease both;'>");
//        out.println("  <div class='card-accent ca-emerald'></div>");
//        out.println("  <div class='card-title'><span class='card-title-dot dot-emerald'></span>Monthly Trend</div>");
//        if (list != null && !list.isEmpty()) {
//            out.println("  <div class='month-bars'>");
//            int maxH = 72;
//            for (AttendanceRow ar : list) {
//                int pct = (int) ar.overallPct;
//                int barH = (int)(pct / 100.0 * maxH);
//                String bc = pct >= 75 ? "var(--emerald)" : pct >= 50 ? "var(--gold)" : "var(--danger)";
//                String monthShort = monthAbbr(ar.month);
//                out.println("    <div class='mbar-col'>");
//                out.println("      <div class='mbar-val'>" + pct + "%</div>");
//                out.println("      <div class='mbar' data-h='" + barH + "' style='height:0px;background:" + bc + ";opacity:.85;'></div>");
//                out.println("      <div class='mbar-label'>" + monthShort + "</div>");
//                out.println("    </div>");
//            }
//            out.println("  </div>");
//        } else {
//            out.println("  <div style='color:var(--text3);font-size:.8rem;padding:20px 0;text-align:center;'>No attendance history found.</div>");
//        }
//        out.println("</div>"); // monthly bar card
//
//        // ── ATTENDANCE TABLE ──
//        out.println("<div class='card' style='animation:fadeUp .6s .32s ease both;overflow:auto;'>");
//        out.println("  <div class='card-accent ca-gold'></div>");
//        out.println("  <div class='card-title'><span class='card-title-dot dot-gold'></span>Detailed Breakdown</div>");
//        out.println("  <table class='att-table'>");
//        out.println("    <thead><tr>");
//        out.println("      <th>Year</th><th>Month</th><th>Present</th><th>Absent</th><th>Late</th><th>Total</th><th>%</th>");
//        out.println("    </tr></thead><tbody>");
//        if (list != null) {
//            for (AttendanceRow ar : list) {
//                String pctCls = ar.overallPct >= 75 ? "pct-good" : ar.overallPct >= 50 ? "pct-avg" : "pct-bad";
//                out.println("    <tr>");
//                out.println("      <td style='font-family:JetBrains Mono,monospace;font-size:.72rem;color:var(--text3);'>" + ar.year + "</td>");
//                out.println("      <td>" + monthName(ar.month) + "</td>");
//                out.println("      <td style='color:var(--emerald);font-weight:600;'>" + ar.presentDays + "</td>");
//                out.println("      <td style='color:var(--danger);'>" + ar.absentDays + "</td>");
//                out.println("      <td style='color:var(--gold);'>" + ar.lateDays + "</td>");
//                out.println("      <td style='color:var(--text2);'>" + ar.totalDays + "</td>");
//                out.println("      <td><span class='pct-pill " + pctCls + "'>" + ar.overallPct + "%</span></td>");
//                out.println("    </tr>");
//            }
//        }
//        out.println("    </tbody></table>");
//        out.println("</div>"); // att table card
//        out.println("</div>"); // grid2
//
//        // ── NOTES FROM COLLEGE ──
//        if (!notes.isEmpty()) {
//            out.println("<div class='section-header' style='animation:fadeUp .6s .35s ease both;'>");
//            out.println("  <div class='sh-dot'></div>");
//            out.println("  <div class='sh-title'>Notes from College</div>");
//            out.println("  <div class='sh-line'></div>");
//            out.println("</div>");
//            out.println("<div class='card' style='animation:fadeUp .6s .38s ease both;'>");
//            out.println("  <div class='card-accent ca-emerald'></div>");
//            out.println("  <div class='card-title'><span class='card-title-dot dot-emerald'></span>Admin Notes</div>");
//            out.println("  <span class='notes-icon'>📋</span>");
//            out.println("  <div class='notes-box'>" + safe(notes) + "</div>");
//            out.println("</div>");
//        }
//
//        out.println("</div>"); // .wrap
//        out.println("</body></html>");
//    }
//
//    // ══════════════════════════════════════════════════════
//    //  HELPERS
//    // ══════════════════════════════════════════════════════
//    private String safe(String s) {
//        if (s == null || s.trim().isEmpty()) return "—";
//        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
//    }
//    private String safe2(String s) {
//        if (s == null || s.trim().isEmpty() || s.trim().equals("0")) return "—";
//        return s.trim();
//    }
//    private String encode(byte[] b) {
//        return (b == null) ? "" : Base64.getEncoder().encodeToString(b);
//    }
//    private int parseInt(String s) {
//        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
//    }
//    private double parseDouble(String s) {
//        try { return Double.parseDouble(s == null ? "0" : s.trim()); } catch (Exception e) { return 0; }
//    }
//    private String monthName(int m) {
//        String[] names = {"January","February","March","April","May","June",
//                          "July","August","September","October","November","December"};
//        return (m >= 1 && m <= 12) ? names[m - 1] : String.valueOf(m);
//    }
//    private String monthAbbr(int m) {
//        String[] names = {"Jan","Feb","Mar","Apr","May","Jun",
//                          "Jul","Aug","Sep","Oct","Nov","Dec"};
//        return (m >= 1 && m <= 12) ? names[m - 1] : String.valueOf(m);
//    }
//}


//-------------------------------------------------------------------------------------------------------------------------------

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Base64;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import Model.Data;
import Model.Data.AttendanceRow;
import Model.Service;

@WebServlet("/Student_dashboard_Backend")
public class Student_dashboard_Backend extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException { doPost(request, response); }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("EMAIL") == null) {
            response.sendRedirect("Login_Page.html?error=session");
            return;
        }

        String email    = (String) session.getAttribute("EMAIL");
        String password = (String) session.getAttribute("PASSWORD");

        Service service = new Service();
        Data d = service.stud_dashboard(email, password != null ? password : "");

        if (d == null) {
            response.sendRedirect("Login_Page.html?error=invalid");
            return;
        }

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String photo = encode(d.getPHOTO_BYTES());
        int    att   = parseInt(d.getATTENDANCE());

        List<AttendanceRow> list = d.getAttendanceList();

        // ── semester data ──
        String[] sems = {
            safe2(d.getSEM1()), safe2(d.getSEM2()), safe2(d.getSEM3()),
            safe2(d.getSEM4()), safe2(d.getSEM5()), safe2(d.getSEM6())
        };
        double semSum = 0; int semCount = 0;
        double bestSem = -1; int bestSemIdx = -1;
        for (int i = 0; i < sems.length; i++) {
            if (!sems[i].equals("—")) {
                try {
                    double v = Double.parseDouble(sems[i]);
                    semSum += v; semCount++;
                    if (v > bestSem) { bestSem = v; bestSemIdx = i + 1; }
                } catch (Exception ignored) {}
            }
        }
        String cgpa = semCount > 0
            ? String.format("%.2f", semSum / semCount)
            : "—";

        // ── fee ──
        double feeTotal = parseDouble(d.getFEE());
        double feePaid  = parseDouble(d.getPADEFEE());
        double feeDue   = parseDouble(d.getDUE());
        int feePct = (feeTotal > 0) ? (int) Math.min(100, Math.round(feePaid / feeTotal * 100)) : 0;

        // ── notes ──
        String notes = (d.getNOTES() == null || d.getNOTES().trim().isEmpty())
            ? "" : d.getNOTES().trim();

        // ══════════════════════════════════════════════════════
        //  HTML START
        // ══════════════════════════════════════════════════════
        out.println("<!DOCTYPE html>");
        out.println("<html lang='en'><head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<meta name='viewport' content='width=device-width,initial-scale=1'>");
        out.println("<title>Student Portal — " + safe(d.getSTUDENT_NAME()) + "</title>");
        out.println("<link href='https://fonts.googleapis.com/css2?family=Orbitron:wght@400;600;700;900&family=Syne:wght@400;500;600;700;800&family=JetBrains+Mono:wght@300;400;500&display=swap' rel='stylesheet'>");

        // ══════════════════════════════════════════════════════
        //  CSS
        // ══════════════════════════════════════════════════════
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

        // ── body & background ──
        out.println("html{scroll-behavior:smooth;}");
        out.println("body{font-family:'Syne',sans-serif;background:var(--bg);color:var(--text);");
        out.println("  min-height:100vh;overflow-x:hidden;");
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

        // scan line effect
        out.println(".scanlines{position:fixed;inset:0;z-index:1;pointer-events:none;");
        out.println("  background:repeating-linear-gradient(0deg,transparent,transparent 2px,rgba(0,0,0,.03) 2px,rgba(0,0,0,.03) 4px);}");

        // ── layout wrapper ──
        out.println(".wrap{position:relative;z-index:2;max-width:1280px;margin:0 auto;padding:0 24px 48px;}");

        // ── top nav ──
        out.println(".topnav{display:flex;align-items:center;justify-content:space-between;");
        out.println("  padding:16px 0 24px;border-bottom:1px solid var(--border);margin-bottom:28px;}");
        out.println(".brand{font-family:'Orbitron',sans-serif;font-weight:900;font-size:1.2rem;");
        out.println("  background:linear-gradient(90deg,var(--cyan),var(--violet2));");
        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;letter-spacing:.1em;}");
        out.println(".brand-sub{font-size:.6rem;color:var(--text3);font-family:'JetBrains Mono',monospace;");
        out.println("  letter-spacing:.18em;margin-top:2px;-webkit-text-fill-color:var(--text3);}");
        out.println(".nav-right{display:flex;align-items:center;gap:14px;}");
        out.println(".live-dot{width:8px;height:8px;border-radius:50%;background:var(--emerald);");
        out.println("  box-shadow:0 0 10px var(--emerald);animation:pulse-dot 2s ease infinite;}");
        out.println("@keyframes pulse-dot{0%,100%{opacity:1;transform:scale(1)}50%{opacity:.5;transform:scale(1.3)}}");
        out.println(".nav-label{font-family:'JetBrains Mono',monospace;font-size:.7rem;color:var(--text3);letter-spacing:.1em;}");
        out.println(".logout-btn{font-family:'Orbitron',sans-serif;font-size:.58rem;font-weight:600;");
        out.println("  letter-spacing:.12em;color:var(--text2);background:var(--surface2);border:1px solid var(--border2);");
        out.println("  border-radius:8px;padding:7px 14px;cursor:pointer;text-decoration:none;transition:all .2s;}");
        out.println(".logout-btn:hover{border-color:var(--danger);color:var(--danger);}");

        // ── HERO CARD ──
        out.println(".hero{position:relative;background:linear-gradient(135deg,var(--surface) 0%,var(--surface2) 100%);");
        out.println("  border:1px solid var(--border2);border-radius:20px;padding:28px 32px;");
        out.println("  margin-bottom:24px;overflow:hidden;animation:fadeUp .6s ease both;}");
        out.println("@keyframes fadeUp{from{opacity:0;transform:translateY(20px)}to{opacity:1;transform:translateY(0)}}");
        out.println(".hero::before{content:'';position:absolute;top:-80px;right:-80px;width:280px;height:280px;");
        out.println("  border-radius:50%;background:radial-gradient(circle,rgba(0,229,255,.07),transparent 70%);}");
        out.println(".hero::after{content:'';position:absolute;bottom:-60px;left:-60px;width:200px;height:200px;");
        out.println("  border-radius:50%;background:radial-gradient(circle,rgba(124,58,237,.06),transparent 70%);}");
        out.println(".hero-inner{position:relative;z-index:1;display:flex;align-items:center;gap:24px;flex-wrap:wrap;}");
        out.println(".avatar-wrap{position:relative;flex-shrink:0;}");
        out.println(".avatar-ring{width:96px;height:96px;border-radius:50%;padding:3px;");
        out.println("  background:conic-gradient(var(--cyan),var(--violet2),var(--cyan));");
        out.println("  animation:spin-ring 8s linear infinite;}");
        out.println("@keyframes spin-ring{to{transform:rotate(360deg)}}");
        out.println(".avatar-img{width:90px;height:90px;border-radius:50%;object-fit:cover;");
        out.println("  border:3px solid var(--bg);display:block;}");
        out.println(".avatar-placeholder{width:90px;height:90px;border-radius:50%;");
        out.println("  background:linear-gradient(135deg,var(--violet),var(--cyan2));");
        out.println("  display:flex;align-items:center;justify-content:center;");
        out.println("  font-family:'Orbitron',sans-serif;font-size:1.8rem;font-weight:700;color:#fff;}");
        out.println(".avatar-badge{position:absolute;bottom:2px;right:2px;width:22px;height:22px;");
        out.println("  background:var(--emerald);border-radius:50%;border:2px solid var(--bg);");
        out.println("  box-shadow:var(--glow-emerald);display:flex;align-items:center;justify-content:center;}");
        out.println(".avatar-badge svg{width:10px;height:10px;stroke:#000;stroke-width:2.5;}");
        out.println(".hero-info{flex:1;min-width:0;}");
        out.println(".hero-greeting{font-size:.72rem;color:var(--text3);font-family:'JetBrains Mono',monospace;");
        out.println("  letter-spacing:.14em;margin-bottom:6px;text-transform:uppercase;}");
        out.println(".hero-name{font-family:'Orbitron',sans-serif;font-size:1.65rem;font-weight:700;");
        out.println("  background:linear-gradient(90deg,var(--text),var(--cyan));");
        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;");
        out.println("  line-height:1.1;margin-bottom:8px;}");
        out.println(".hero-meta{display:flex;flex-wrap:wrap;gap:12px;margin-top:6px;}");
        out.println(".meta-chip{display:inline-flex;align-items:center;gap:6px;");
        out.println("  background:rgba(255,255,255,.04);border:1px solid var(--border2);");
        out.println("  border-radius:20px;padding:4px 12px;font-size:.76rem;color:var(--text2);}");
        out.println(".meta-chip svg{width:12px;height:12px;stroke:var(--cyan);stroke-width:2;fill:none;}");
        out.println(".hero-stats{display:flex;gap:20px;margin-left:auto;flex-wrap:wrap;justify-content:flex-end;}");
        out.println(".hstat{text-align:center;}");
        out.println(".hstat-val{font-family:'Orbitron',sans-serif;font-size:1.5rem;font-weight:700;");
        out.println("  background:linear-gradient(135deg,var(--cyan),var(--violet2));");
        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;line-height:1.1;}");
        out.println(".hstat-lbl{font-size:.62rem;color:var(--text3);letter-spacing:.1em;text-transform:uppercase;margin-top:3px;font-family:'JetBrains Mono',monospace;}");
        out.println(".hstat-divider{width:1px;background:var(--border2);align-self:stretch;}");

        // ── GRID ──
        out.println(".grid2{display:grid;grid-template-columns:1fr 1fr;gap:18px;margin-bottom:18px;animation:fadeUp .6s .1s ease both;}");
        out.println(".grid3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:18px;margin-bottom:18px;animation:fadeUp .6s .15s ease both;}");
        out.println("@media(max-width:900px){.grid2,.grid3{grid-template-columns:1fr;}}");
        out.println("@media(max-width:600px){.hero-inner{flex-direction:column;text-align:center;} .hero-stats{margin-left:0;justify-content:center;}}");

        // ── BASE CARD ──
        out.println(".card{background:var(--surface);border:1px solid var(--border);border-radius:var(--r);padding:20px 22px;");
        out.println("  position:relative;overflow:hidden;transition:border-color .25s,box-shadow .25s;}");
        out.println(".card:hover{border-color:var(--border2);}");
        out.println(".card-accent{position:absolute;top:0;left:0;width:100%;height:3px;}");
        out.println(".ca-cyan{background:linear-gradient(90deg,var(--cyan),var(--violet2));}");
        out.println(".ca-violet{background:linear-gradient(90deg,var(--violet2),var(--violet));}");
        out.println(".ca-emerald{background:linear-gradient(90deg,var(--emerald),var(--cyan));}");
        out.println(".ca-gold{background:linear-gradient(90deg,var(--gold),#f97316);}");
        out.println(".ca-danger{background:linear-gradient(90deg,var(--danger),#f97316);}");
        out.println(".card-title{font-family:'Orbitron',sans-serif;font-size:.72rem;font-weight:600;");
        out.println("  color:var(--text3);letter-spacing:.15em;text-transform:uppercase;margin-bottom:16px;");
        out.println("  display:flex;align-items:center;gap:8px;}");
        out.println(".card-title-dot{width:6px;height:6px;border-radius:50%;flex-shrink:0;}");
        out.println(".dot-cyan{background:var(--cyan);box-shadow:0 0 6px var(--cyan);}");
        out.println(".dot-violet{background:var(--violet2);box-shadow:0 0 6px var(--violet2);}");
        out.println(".dot-emerald{background:var(--emerald);box-shadow:0 0 6px var(--emerald);}");
        out.println(".dot-gold{background:var(--gold);box-shadow:0 0 6px var(--gold);}");
        out.println(".dot-danger{background:var(--danger);}");

        // ── ATTENDANCE RING ──
        out.println(".att-wrap{display:flex;align-items:center;gap:22px;}");
        out.println(".ring-svg{width:100px;height:100px;flex-shrink:0;}");
        out.println(".ring-bg{fill:none;stroke:var(--border2);stroke-width:7;}");
        out.println(".ring-fill{fill:none;stroke-width:7;stroke-linecap:round;transition:stroke-dashoffset 1.2s cubic-bezier(.4,0,.2,1);}");
        out.println(".ring-text{font-family:'Orbitron',sans-serif;font-size:14px;font-weight:700;fill:var(--text);}");
        out.println(".ring-sub{font-size:8px;fill:var(--text3);font-family:'JetBrains Mono',monospace;}");
        out.println(".att-info{flex:1;}");
        out.println(".att-status{display:inline-flex;align-items:center;gap:6px;padding:4px 12px;");
        out.println("  border-radius:20px;font-size:.74rem;font-weight:600;letter-spacing:.05em;margin-bottom:10px;}");
        out.println(".as-good{background:var(--emerald-dim);color:var(--emerald);border:1px solid rgba(0,217,126,.25);}");
        out.println(".as-avg{background:var(--gold-dim);color:var(--gold);border:1px solid rgba(245,158,11,.25);}");
        out.println(".as-bad{background:var(--danger-dim);color:var(--danger);border:1px solid rgba(244,63,94,.25);}");
        out.println(".att-note{font-size:.76rem;color:var(--text2);line-height:1.55;}");

        // ── PROGRESS BAR ──
        out.println(".pbar-wrap{margin-bottom:10px;}");
        out.println(".pbar-head{display:flex;justify-content:space-between;margin-bottom:5px;}");
        out.println(".pbar-label{font-size:.74rem;color:var(--text2);}");
        out.println(".pbar-val{font-family:'JetBrains Mono',monospace;font-size:.72rem;font-weight:500;}");
        out.println(".pbar-track{height:6px;background:var(--border2);border-radius:4px;overflow:hidden;}");
        out.println(".pbar-fill{height:100%;border-radius:4px;transition:width 1.1s cubic-bezier(.4,0,.2,1);}");
        out.println(".pb-cyan{background:linear-gradient(90deg,var(--cyan2),var(--cyan));}");
        out.println(".pb-emerald{background:linear-gradient(90deg,#00b865,var(--emerald));}");
        out.println(".pb-danger{background:linear-gradient(90deg,#c0002a,var(--danger));}");
        out.println(".pb-violet{background:linear-gradient(90deg,var(--violet),var(--violet2));}");
        out.println(".pb-gold{background:linear-gradient(90deg,#d97706,var(--gold));}");

        // ── FEE MINI CARDS ──
        out.println(".fee3{display:grid;grid-template-columns:1fr 1fr 1fr;gap:10px;margin-bottom:16px;}");
        out.println(".f3{border-radius:10px;padding:12px 10px;text-align:center;border:1px solid var(--fc-bdr);");
        out.println("  position:relative;overflow:hidden;transition:transform .2s;}");
        out.println(".f3:hover{transform:translateY(-3px);}");
        out.println(".f3::after{content:'';position:absolute;inset:0;background:var(--fc-clr);opacity:.07;pointer-events:none;}");
        out.println(".f3v{font-family:'Orbitron',sans-serif;font-size:.75rem;font-weight:700;color:var(--fc-clr);overflow:hidden;text-overflow:ellipsis;white-space:nowrap;}");
        out.println(".f3l{font-size:.58rem;color:var(--text3);letter-spacing:.08em;text-transform:uppercase;margin-top:3px;}");

        // ── SEMESTER CARDS ──
        out.println(".sem-grid{display:grid;grid-template-columns:repeat(3,1fr);gap:10px;margin-bottom:14px;}");
        out.println(".sc{background:var(--surface2);border:1px solid var(--border);border-radius:10px;");
        out.println("  padding:12px;text-align:center;position:relative;overflow:hidden;transition:all .25s;}");
        out.println(".sc.has{border-color:rgba(124,58,237,.38);}");
        out.println(".sc.has:hover{border-color:var(--violet2);transform:translateY(-3px);box-shadow:var(--glow-violet);}");
        out.println(".sc.best{border-color:var(--gold);box-shadow:0 0 16px rgba(245,158,11,.25);}");
        out.println(".sc-lbl{font-family:'JetBrains Mono',monospace;font-size:.6rem;color:var(--text3);");
        out.println("  letter-spacing:.1em;text-transform:uppercase;margin-bottom:5px;}");
        out.println(".sc-val{font-family:'Orbitron',sans-serif;font-size:1rem;font-weight:700;color:var(--text);}");
        out.println(".sc-val.na{font-size:.72rem;color:var(--text3);font-family:'Syne',sans-serif;font-weight:400;}");
        out.println(".sc-bar{height:3px;border-radius:2px;background:rgba(255,255,255,.07);margin-top:6px;overflow:hidden;}");
        out.println(".sc-fill{height:100%;border-radius:2px;background:linear-gradient(90deg,var(--violet),var(--cyan));transition:width 1s ease .3s;}");
        out.println(".best-crown{position:absolute;top:5px;right:6px;font-size:.65rem;}");

        // ── CGPA DISPLAY ──
        out.println(".cgpa-hero{display:flex;align-items:center;gap:16px;padding:16px;");
        out.println("  background:linear-gradient(135deg,var(--violet-dim),var(--cyan-dim));");
        out.println("  border:1px solid rgba(124,58,237,.25);border-radius:12px;margin-bottom:14px;}");
        out.println(".cgpa-val{font-family:'Orbitron',sans-serif;font-size:2.2rem;font-weight:900;");
        out.println("  background:linear-gradient(135deg,var(--violet2),var(--cyan));");
        out.println("  -webkit-background-clip:text;-webkit-text-fill-color:transparent;line-height:1;flex-shrink:0;}");
        out.println(".cgpa-info{flex:1;}");
        out.println(".cgpa-label{font-size:.68rem;color:var(--text3);letter-spacing:.12em;text-transform:uppercase;font-family:'JetBrains Mono',monospace;margin-bottom:4px;}");
        out.println(".cgpa-sub{font-size:.8rem;color:var(--text2);}");

        // ── ATTENDANCE TABLE ──
        out.println(".att-table{width:100%;border-collapse:collapse;}");
        out.println(".att-table th{padding:8px 12px;font-family:'JetBrains Mono',monospace;font-size:.6rem;");
        out.println("  letter-spacing:.12em;color:var(--text3);text-align:center;border-bottom:1px solid var(--border);text-transform:uppercase;}");
        out.println(".att-table td{padding:9px 12px;font-size:.8rem;text-align:center;border-bottom:1px solid rgba(22,35,64,.5);}");
        out.println(".att-table tbody tr{transition:background .18s;}");
        out.println(".att-table tbody tr:hover{background:rgba(255,255,255,.025);}");
        out.println(".pct-pill{display:inline-flex;align-items:center;gap:4px;padding:2px 10px;border-radius:12px;font-family:'JetBrains Mono',monospace;font-size:.72rem;font-weight:500;}");
        out.println(".pct-good{background:var(--emerald-dim);color:var(--emerald);}");
        out.println(".pct-avg{background:var(--gold-dim);color:var(--gold);}");
        out.println(".pct-bad{background:var(--danger-dim);color:var(--danger);}");

        // monthly bar chart
        out.println(".month-bars{display:flex;align-items:flex-end;gap:6px;height:90px;margin-bottom:8px;}");
        out.println(".mbar-col{flex:1;display:flex;flex-direction:column;align-items:center;gap:3px;}");
        out.println(".mbar-val{font-family:'JetBrains Mono',monospace;font-size:.55rem;color:var(--text3);}");
        out.println(".mbar{width:100%;border-radius:3px 3px 0 0;transition:height 1s cubic-bezier(.4,0,.2,1),opacity .5s;}");
        out.println(".mbar-label{font-size:.58rem;color:var(--text3);font-family:'JetBrains Mono',monospace;white-space:nowrap;}");

        // ── NOTES CARD ──
        out.println(".notes-box{background:linear-gradient(135deg,rgba(0,217,126,.05),rgba(0,229,255,.04));");
        out.println("  border:1px solid rgba(0,217,126,.2);border-radius:12px;padding:16px;");
        out.println("  font-size:.84rem;color:var(--text2);line-height:1.7;min-height:60px;}");
        out.println(".notes-empty{color:var(--text3);font-style:italic;font-size:.8rem;}");
        out.println(".notes-icon{font-size:1rem;margin-bottom:8px;display:block;}");

        // ── QUICK STATS ROW ──
        out.println(".qstat-row{display:grid;grid-template-columns:repeat(4,1fr);gap:14px;margin-bottom:18px;animation:fadeUp .6s .05s ease both;}");
        out.println("@media(max-width:700px){.qstat-row{grid-template-columns:1fr 1fr;}}");
        out.println(".qstat{background:var(--surface);border:1px solid var(--border);border-radius:var(--r);");
        out.println("  padding:16px 18px;position:relative;overflow:hidden;transition:all .22s;}");
        out.println(".qstat:hover{border-color:var(--border2);transform:translateY(-3px);}");
        out.println(".qstat-icon{width:36px;height:36px;border-radius:10px;display:flex;align-items:center;");
        out.println("  justify-content:center;margin-bottom:10px;flex-shrink:0;}");
        out.println(".qi-cyan{background:var(--cyan-dim);}");
        out.println(".qi-violet{background:var(--violet-dim);}");
        out.println(".qi-emerald{background:var(--emerald-dim);}");
        out.println(".qi-gold{background:var(--gold-dim);}");
        out.println(".qstat-val{font-family:'Orbitron',sans-serif;font-size:1.3rem;font-weight:700;line-height:1;margin-bottom:4px;}");
        out.println(".qv-cyan{color:var(--cyan);}");
        out.println(".qv-violet{color:var(--violet2);}");
        out.println(".qv-emerald{color:var(--emerald);}");
        out.println(".qv-gold{color:var(--gold);}");
        out.println(".qstat-lbl{font-size:.68rem;color:var(--text3);letter-spacing:.08em;text-transform:uppercase;font-family:'JetBrains Mono',monospace;}");
        out.println(".qstat-glow{position:absolute;top:-20px;right:-20px;width:70px;height:70px;border-radius:50%;opacity:.08;}");
        out.println(".qg-cyan{background:var(--cyan);}");
        out.println(".qg-violet{background:var(--violet2);}");
        out.println(".qg-emerald{background:var(--emerald);}");
        out.println(".qg-gold{background:var(--gold);}");

        // ── SECTION HEADER ──
        out.println(".section-header{display:flex;align-items:center;gap:12px;margin-bottom:18px;animation:fadeUp .6s .2s ease both;}");
        out.println(".sh-line{flex:1;height:1px;background:linear-gradient(90deg,var(--border2),transparent);}");
        out.println(".sh-title{font-family:'Orbitron',sans-serif;font-size:.78rem;font-weight:700;");
        out.println("  color:var(--text3);letter-spacing:.18em;text-transform:uppercase;white-space:nowrap;}");
        out.println(".sh-dot{width:5px;height:5px;border-radius:50%;background:var(--cyan);box-shadow:0 0 6px var(--cyan);}");

        // ── FULL ATTENDANCE SECTION ──
        out.println(".full-att{animation:fadeUp .6s .25s ease both;}");

        out.println("</style>");

        // ══════════════════════════════════════════════════════
        //  JS
        // ══════════════════════════════════════════════════════
        out.println("<script>");
        out.println("window.addEventListener('load',function(){");

        // animate attendance ring
        out.println("  var r=38,circ=2*Math.PI*r;");
        out.println("  var pct=" + att + ";");
        out.println("  var offset=circ*(1-pct/100);");
        out.println("  setTimeout(function(){");
        out.println("    var fill=document.getElementById('ring-fill');");
        out.println("    if(fill){fill.style.strokeDashoffset=offset;}");
        out.println("  },200);");

        // animate progress bars (data attributes carry target widths)
        out.println("  setTimeout(function(){");
        out.println("    document.querySelectorAll('.pbar-fill[data-w]').forEach(function(el){");
        out.println("      el.style.width=el.getAttribute('data-w')+'%';");
        out.println("    });");
        out.println("  },300);");

        // animate semester card bars
        out.println("  setTimeout(function(){");
        out.println("    document.querySelectorAll('.sc-fill[data-w]').forEach(function(el){");
        out.println("      el.style.width=el.getAttribute('data-w')+'%';");
        out.println("    });");
        out.println("  },400);");

        // animate monthly bars
        out.println("  setTimeout(function(){");
        out.println("    document.querySelectorAll('.mbar[data-h]').forEach(function(el){");
        out.println("      el.style.height=el.getAttribute('data-h')+'px';");
        out.println("    });");
        out.println("  },400);");

        out.println("});");
        out.println("</script>");

        out.println("</head><body>");
        out.println("<div class='stars'></div>");
        out.println("<div class='scanlines'></div>");
        out.println("<div class='wrap'>");

        // ── TOP NAV ──
        out.println("<nav class='topnav'>");
        out.println("  <div>");
        out.println("    <div class='brand'>EDUSYNC</div>");
        out.println("    <div class='brand-sub'>STUDENT PORTAL</div>");
        out.println("  </div>");
        out.println("  <div class='nav-right'>");
        out.println("    <div class='live-dot'></div>");
        out.println("    <span class='nav-label'>LIVE SESSION</span>");
        out.println("    <a href='Login_Page.html' class='logout-btn'>LOGOUT</a>");
        out.println("  </div>");
        out.println("</nav>");

        // ── HERO ──
        out.println("<div class='hero'>");
        out.println("  <div class='hero-inner'>");
        out.println("    <div class='avatar-wrap'>");
        out.println("      <div class='avatar-ring'>");
        if (!photo.isEmpty()) {
            out.println("        <img class='avatar-img' src='data:image/jpeg;base64," + photo + "' alt='Photo'>");
        } else {
            String initial = (d.getSTUDENT_NAME() != null && !d.getSTUDENT_NAME().isEmpty())
                ? String.valueOf(d.getSTUDENT_NAME().trim().charAt(0)).toUpperCase() : "?";
            out.println("        <div class='avatar-placeholder'>" + initial + "</div>");
        }
        out.println("      </div>");
        out.println("      <div class='avatar-badge'><svg viewBox='0 0 24 24'><polyline points='20 6 9 17 4 12'/></svg></div>");
        out.println("    </div>");
        out.println("    <div class='hero-info'>");
        out.println("      <div class='hero-greeting'>WELCOME BACK</div>");
        out.println("      <div class='hero-name'>" + safe(d.getSTUDENT_NAME()) + "</div>");
        out.println("      <div class='hero-meta'>");
        if (!safe(d.getROLL_NO()).equals("—")) {
            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><rect x='5' y='2' width='14' height='20' rx='2'/><line x1='9' y1='7' x2='15' y2='7'/><line x1='9' y1='11' x2='15' y2='11'/><line x1='9' y1='15' x2='13' y2='15'/></svg>" + safe(d.getROLL_NO()) + "</span>");
        }
        if (!safe(d.getCOLLEGE()).equals("—")) {
            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><path d='M3 9l9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z'/></svg>" + safe(d.getCOLLEGE()) + "</span>");
        }
        if (!safe(d.getEMAIL()).equals("—")) {
            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><path d='M4 4h16c1.1 0 2 .9 2 2v12c0 1.1-.9 2-2 2H4c-1.1 0-2-.9-2-2V6c0-1.1.9-2 2-2z'/><polyline points='22,6 12,13 2,6'/></svg>" + safe(d.getEMAIL()) + "</span>");
        }
        if (!safe(d.getPHONE()).equals("—")) {
            out.println("        <span class='meta-chip'><svg viewBox='0 0 24 24'><path d='M22 16.92v3a2 2 0 0 1-2.18 2 19.79 19.79 0 0 1-8.63-3.07A19.5 19.5 0 0 1 4.69 12 19.79 19.79 0 0 1 1.61 3.31 2 2 0 0 1 3.6 1h3a2 2 0 0 1 2 1.72c.127.96.361 1.903.7 2.81a2 2 0 0 1-.45 2.11L7.91 8.6a16 16 0 0 0 6 6l.94-.94a2 2 0 0 1 2.11-.45c.907.339 1.85.573 2.81.7A2 2 0 0 1 22 16.92z'/></svg>" + safe(d.getPHONE()) + "</span>");
        }
        out.println("      </div>");
        out.println("    </div>");
        out.println("    <div class='hero-stats'>");
        out.println("      <div class='hstat'><div class='hstat-val'>" + att + "%</div><div class='hstat-lbl'>Attendance</div></div>");
        out.println("      <div class='hstat-divider'></div>");
        out.println("      <div class='hstat'><div class='hstat-val'>" + cgpa + "</div><div class='hstat-lbl'>Avg CGPA</div></div>");
        out.println("      <div class='hstat-divider'></div>");
        out.println("      <div class='hstat'><div class='hstat-val'>" + feePct + "%</div><div class='hstat-lbl'>Fee Paid</div></div>");
        out.println("    </div>");
        out.println("  </div>");
        out.println("</div>"); // hero

        // ── QUICK STATS ──
        out.println("<div class='qstat-row'>");

        // attendance
        String attColor = att >= 75 ? "cyan" : att >= 50 ? "gold" : "violet";
        out.println("  <div class='qstat'>");
        out.println("    <div class='qstat-glow qg-" + attColor + "'></div>");
        out.println("    <div class='qstat-icon qi-" + attColor + "'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--" + attColor + ")' stroke-width='2'><path d='M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2'/><circle cx='9' cy='7' r='4'/><path d='M23 21v-2a4 4 0 0 0-3-3.87'/><path d='M16 3.13a4 4 0 0 1 0 7.75'/></svg></div>");
        out.println("    <div class='qstat-val qv-" + attColor + "'>" + att + "%</div>");
        out.println("    <div class='qstat-lbl'>Attendance</div>");
        out.println("  </div>");

        // cgpa
        out.println("  <div class='qstat'>");
        out.println("    <div class='qstat-glow qg-violet'></div>");
        out.println("    <div class='qstat-icon qi-violet'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--violet2)' stroke-width='2'><path d='M22 10v6M2 10l10-9 10 9-10 9-10-9z'/></svg></div>");
        out.println("    <div class='qstat-val qv-violet'>" + cgpa + "</div>");
        out.println("    <div class='qstat-lbl'>Avg CGPA</div>");
        out.println("  </div>");

        // fee paid
        String feeColor = feePct >= 80 ? "emerald" : feePct >= 40 ? "gold" : "violet";
        out.println("  <div class='qstat'>");
        out.println("    <div class='qstat-glow qg-" + feeColor + "'></div>");
        out.println("    <div class='qstat-icon qi-" + feeColor + "'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--" + feeColor + ")' stroke-width='2'><rect x='1' y='4' width='22' height='16' rx='2'/><line x1='1' y1='10' x2='23' y2='10'/></svg></div>");
        out.println("    <div class='qstat-val qv-" + feeColor + "'>" + feePct + "%</div>");
        out.println("    <div class='qstat-lbl'>Fee Paid</div>");
        out.println("  </div>");

        // best semester
        out.println("  <div class='qstat'>");
        out.println("    <div class='qstat-glow qg-gold'></div>");
        out.println("    <div class='qstat-icon qi-gold'><svg width='18' height='18' viewBox='0 0 24 24' fill='none' stroke='var(--gold)' stroke-width='2'><polygon points='12 2 15.09 8.26 22 9.27 17 14.14 18.18 21.02 12 17.77 5.82 21.02 7 14.14 2 9.27 8.91 8.26 12 2'/></svg></div>");
        out.println("    <div class='qstat-val qv-gold'>" + (bestSemIdx > 0 ? "SEM " + bestSemIdx : "—") + "</div>");
        out.println("    <div class='qstat-lbl'>Best Semester</div>");
        out.println("  </div>");

        out.println("</div>"); // qstat-row

        // ── SECTION: ACADEMICS & FEE ──
        out.println("<div class='section-header'>");
        out.println("  <div class='sh-dot'></div>");
        out.println("  <div class='sh-title'>Academics & Finance</div>");
        out.println("  <div class='sh-line'></div>");
        out.println("</div>");

        out.println("<div class='grid2'>");

        // ── SEMESTER GRADES CARD ──
        out.println("<div class='card' style='animation:fadeUp .6s .18s ease both;'>");
        out.println("  <div class='card-accent ca-violet'></div>");
        out.println("  <div class='card-title'><span class='card-title-dot dot-violet'></span>Semester Performance</div>");

        // CGPA hero display
        out.println("  <div class='cgpa-hero'>");
        out.println("    <div class='cgpa-val'>" + cgpa + "</div>");
        out.println("    <div class='cgpa-info'>");
        out.println("      <div class='cgpa-label'>Overall CGPA / Average</div>");
        out.println("      <div class='cgpa-sub'>" + semCount + " semester" + (semCount != 1 ? "s" : "") + " completed"
            + (bestSemIdx > 0 ? " &nbsp;·&nbsp; Best: SEM " + bestSemIdx + " (" + (int) bestSem + ")" : "") + "</div>");
        out.println("    </div>");
        out.println("  </div>");

        // semester cards grid
        out.println("  <div class='sem-grid'>");
        for (int i = 0; i < 6; i++) {
            String sv = sems[i];
            boolean has = !sv.equals("—");
            boolean isBest = (i + 1) == bestSemIdx;
            double semD = 0; boolean numOk = false;
            try { semD = Double.parseDouble(sv); numOk = true; } catch (Exception ignored) {}
            int barW = 0;
            if (has && numOk) barW = semD > 10 ? (int) Math.min(100, semD) : (int) Math.min(100, semD * 10);

            out.print("    <div class='sc");
            if (has) out.print(" has");
            if (isBest) out.print(" best");
            out.println("'>");
            if (isBest) out.println("      <div class='best-crown'>&#9733;</div>");
            out.println("      <div class='sc-lbl'>SEM " + (i + 1) + "</div>");
            if (has) {
                out.println("      <div class='sc-val'>" + safe(sv) + "</div>");
            } else {
                out.println("      <div class='sc-val na'>N/A</div>");
            }
            out.println("      <div class='sc-bar'><div class='sc-fill' data-w='" + barW + "' style='width:0%'></div></div>");
            out.println("    </div>");
        }
        out.println("  </div>"); // sem-grid

        // overall progress bar per semester
        for (int i = 0; i < 6; i++) {
            String sv = sems[i];
            if (sv.equals("—")) continue;
            double semD = 0; boolean numOk = false;
            try { semD = Double.parseDouble(sv); numOk = true; } catch (Exception ignored) {}
            if (!numOk) continue;
            int barW = semD > 10 ? (int) Math.min(100, semD) : (int) Math.min(100, semD * 10);
            String[] barColors = {"pb-cyan","pb-violet","pb-emerald","pb-gold","pb-cyan","pb-violet"};
            out.println("  <div class='pbar-wrap'>");
            out.println("    <div class='pbar-head'><span class='pbar-label'>Semester " + (i + 1) + "</span>");
            out.println("    <span class='pbar-val' style='color:var(--text2)'>" + sv + (semD <= 10 ? " CGPA" : "%") + "</span></div>");
            out.println("    <div class='pbar-track'><div class='pbar-fill " + barColors[i] + "' data-w='" + barW + "' style='width:0%'></div></div>");
            out.println("  </div>");
        }

        out.println("</div>"); // semester card

        // ── FEE DETAILS CARD ──
        out.println("<div class='card' style='animation:fadeUp .6s .22s ease both;'>");
        out.println("  <div class='card-accent ca-cyan'></div>");
        out.println("  <div class='card-title'><span class='card-title-dot dot-cyan'></span>Fee Details</div>");

        // fee 3-col summary
        out.println("  <div class='fee3'>");
        String fTot  = feeTotal > 0 ? "₹" + String.format("%,.0f", feeTotal) : "—";
        String fPaid = feePaid  > 0 ? "₹" + String.format("%,.0f", feePaid)  : "—";
        String fDue  = feeDue   > 0 ? "₹" + String.format("%,.0f", feeDue)   : "—";
        out.println("    <div class='f3' style='--fc-clr:var(--cyan);--fc-bdr:rgba(0,229,255,.2);'><div class='f3v'>" + fTot  + "</div><div class='f3l'>Total</div></div>");
        out.println("    <div class='f3' style='--fc-clr:var(--emerald);--fc-bdr:rgba(0,217,126,.2);'><div class='f3v'>" + fPaid + "</div><div class='f3l'>Paid</div></div>");
        out.println("    <div class='f3' style='--fc-clr:var(--danger);--fc-bdr:rgba(244,63,94,.2);'><div class='f3v'>" + fDue  + "</div><div class='f3l'>Due</div></div>");
        out.println("  </div>");

        // progress bars
        out.println("  <div class='pbar-wrap'>");
        out.println("    <div class='pbar-head'><span class='pbar-label'>Payment Progress</span><span class='pbar-val' style='color:var(--emerald)'>" + feePct + "%</span></div>");
        out.println("    <div class='pbar-track'><div class='pbar-fill pb-emerald' data-w='" + feePct + "' style='width:0%'></div></div>");
        out.println("  </div>");
        out.println("  <div class='pbar-wrap'>");
        int duePct = 100 - feePct;
        out.println("    <div class='pbar-head'><span class='pbar-label'>Amount Due</span><span class='pbar-val' style='color:var(--danger)'>" + duePct + "%</span></div>");
        out.println("    <div class='pbar-track'><div class='pbar-fill pb-danger' data-w='" + duePct + "' style='width:0%'></div></div>");
        out.println("  </div>");

        // fee status indicator
        String feeStatusClass = feeDue <= 0 ? "as-good" : feePct >= 50 ? "as-avg" : "as-bad";
        String feeStatusTxt   = feeDue <= 0 ? "✓ Fully Paid" : "⚠ Balance Due";
        out.println("  <br><span class='att-status " + feeStatusClass + "'>" + feeStatusTxt + "</span>");

        // attendance ring in same card area
        out.println("  <div style='margin-top:20px;'>");
        out.println("    <div class='card-title' style='margin-bottom:12px;'><span class='card-title-dot dot-emerald'></span>Attendance Overview</div>");
        out.println("    <div class='att-wrap'>");

        // ring SVG
        double circ = 2 * Math.PI * 38;
        double offset = circ * (1 - att / 100.0);
        String ringColor = att >= 75 ? "var(--emerald)" : att >= 50 ? "var(--gold)" : "var(--danger)";

        out.println("    <svg class='ring-svg' viewBox='0 0 100 100'>");
        out.println("      <defs><linearGradient id='rg' x1='0%' y1='0%' x2='100%' y2='100%'>");
        out.println("        <stop offset='0%' stop-color='" + ringColor + "'/>");
        out.println("        <stop offset='100%' stop-color='var(--cyan)'/>");
        out.println("      </linearGradient></defs>");
        out.println("      <circle class='ring-bg' cx='50' cy='50' r='38'/>");
        out.println("      <circle id='ring-fill' class='ring-fill' cx='50' cy='50' r='38'");
        out.println("        stroke='url(#rg)'");
        out.printf ("        stroke-dasharray='%.2f'%n", circ);
        out.printf ("        stroke-dashoffset='%.2f'%n", circ);
        out.println("        transform='rotate(-90 50 50)'/>");
        out.println("      <text class='ring-text' x='50' y='47' text-anchor='middle'>" + att + "%</text>");
        out.println("      <text class='ring-sub' x='50' y='57' text-anchor='middle'>ATTENDANCE</text>");
        out.println("    </svg>");

        out.println("    <div class='att-info'>");
        String attClass = att >= 75 ? "as-good" : att >= 50 ? "as-avg" : "as-bad";
        String attTxt   = att >= 75 ? "✓ On Track" : att >= 50 ? "⚠ Below Ideal" : "✗ Critical";
        out.println("      <span class='att-status " + attClass + "'>" + attTxt + "</span>");
        String attMsg = att >= 75
            ? "Great attendance! Keep maintaining this record for exam eligibility."
            : att >= 50
            ? "Attendance below 75%. Improve soon to meet eligibility requirements."
            : "Attendance critically low. Immediate improvement required!";
        out.println("      <div class='att-note'>" + attMsg + "</div>");
        out.println("    </div>");
        out.println("    </div>"); // att-wrap
        out.println("  </div>");

        out.println("</div>"); // fee card
        out.println("</div>"); // grid2

        // ── SECTION: ATTENDANCE HISTORY ──
        out.println("<div class='section-header full-att'>");
        out.println("  <div class='sh-dot'></div>");
        out.println("  <div class='sh-title'>Attendance History</div>");
        out.println("  <div class='sh-line'></div>");
        out.println("</div>");

        out.println("<div class='grid2 full-att'>");

        // ── MONTHLY BAR CHART ──
        out.println("<div class='card' style='animation:fadeUp .6s .28s ease both;'>");
        out.println("  <div class='card-accent ca-emerald'></div>");
        out.println("  <div class='card-title'><span class='card-title-dot dot-emerald'></span>Monthly Trend</div>");
        if (list != null && !list.isEmpty()) {
            out.println("  <div class='month-bars'>");
            int maxH = 72;
            for (AttendanceRow ar : list) {
                int pct = (int) ar.overallPct;
                int barH = (int)(pct / 100.0 * maxH);
                String bc = pct >= 75 ? "var(--emerald)" : pct >= 50 ? "var(--gold)" : "var(--danger)";
                String monthShort = monthAbbr(ar.month);
                out.println("    <div class='mbar-col'>");
                out.println("      <div class='mbar-val'>" + pct + "%</div>");
                out.println("      <div class='mbar' data-h='" + barH + "' style='height:0px;background:" + bc + ";opacity:.85;'></div>");
                out.println("      <div class='mbar-label'>" + monthShort + "</div>");
                out.println("    </div>");
            }
            out.println("  </div>");
        } else {
            out.println("  <div style='color:var(--text3);font-size:.8rem;padding:20px 0;text-align:center;'>No attendance history found.</div>");
        }
        out.println("</div>"); // monthly bar card

        // ── ATTENDANCE TABLE ──
        out.println("<div class='card' style='animation:fadeUp .6s .32s ease both;overflow:auto;'>");
        out.println("  <div class='card-accent ca-gold'></div>");
        out.println("  <div class='card-title'><span class='card-title-dot dot-gold'></span>Detailed Breakdown</div>");
        out.println("  <table class='att-table'>");
        out.println("    <thead><tr>");
        out.println("      <th>Year</th><th>Month</th><th>Present</th><th>Absent</th><th>Late</th><th>Total</th><th>%</th>");
        out.println("    </tr></thead><tbody>");
        if (list != null) {
            for (AttendanceRow ar : list) {
                String pctCls = ar.overallPct >= 75 ? "pct-good" : ar.overallPct >= 50 ? "pct-avg" : "pct-bad";
                out.println("    <tr>");
                out.println("      <td style='font-family:JetBrains Mono,monospace;font-size:.72rem;color:var(--text3);'>" + ar.year + "</td>");
                out.println("      <td>" + monthName(ar.month) + "</td>");
                out.println("      <td style='color:var(--emerald);font-weight:600;'>" + ar.presentDays + "</td>");
                out.println("      <td style='color:var(--danger);'>" + ar.absentDays + "</td>");
                out.println("      <td style='color:var(--gold);'>" + ar.lateDays + "</td>");
                out.println("      <td style='color:var(--text2);'>" + ar.totalDays + "</td>");
                out.println("      <td><span class='pct-pill " + pctCls + "'>" + ar.overallPct + "%</span></td>");
                out.println("    </tr>");
            }
        }
        out.println("    </tbody></table>");
        out.println("</div>"); // att table card
        out.println("</div>"); // grid2

        // ══════════════════════════════════════════════════════
        // ── NOTES FROM COLLEGE (always visible) ──
        // ══════════════════════════════════════════════════════
        out.println("<div class='section-header' style='animation:fadeUp .6s .35s ease both;'>");
        out.println("  <div class='sh-dot'></div>");
        out.println("  <div class='sh-title'>Notes from College</div>");
        out.println("  <div class='sh-line'></div>");
        out.println("</div>");
        out.println("<div class='card' style='animation:fadeUp .6s .38s ease both;'>");
        out.println("  <div class='card-accent ca-emerald'></div>");
        out.println("  <div class='card-title'><span class='card-title-dot dot-emerald'></span>Admin Notes</div>");
        out.println("  <span class='notes-icon'>📋</span>");
        if (!notes.isEmpty()) {
            out.println("  <div class='notes-box'>" + safe(notes) + "</div>");
        } else {
            out.println("  <div class='notes-box'><span class='notes-empty'>No notes from the college administration at this time.</span></div>");
        }
        out.println("</div>");

        out.println("</div>"); // .wrap
        out.println("</body></html>");
    }

    // ══════════════════════════════════════════════════════
    //  HELPERS
    // ══════════════════════════════════════════════════════
    private String safe(String s) {
        if (s == null || s.trim().isEmpty()) return "—";
        return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;");
    }
    private String safe2(String s) {
        if (s == null || s.trim().isEmpty() || s.trim().equals("0")) return "—";
        return s.trim();
    }
    private String encode(byte[] b) {
        return (b == null) ? "" : Base64.getEncoder().encodeToString(b);
    }
    private int parseInt(String s) {
        try { return Integer.parseInt(s.trim()); } catch (Exception e) { return 0; }
    }
    private double parseDouble(String s) {
        try { return Double.parseDouble(s == null ? "0" : s.trim()); } catch (Exception e) { return 0; }
    }
    private String monthName(int m) {
        String[] names = {"January","February","March","April","May","June",
                          "July","August","September","October","November","December"};
        return (m >= 1 && m <= 12) ? names[m - 1] : String.valueOf(m);
    }
    private String monthAbbr(int m) {
        String[] names = {"Jan","Feb","Mar","Apr","May","Jun",
                          "Jul","Aug","Sep","Oct","Nov","Dec"};
        return (m >= 1 && m <= 12) ? names[m - 1] : String.valueOf(m);
    }
}

