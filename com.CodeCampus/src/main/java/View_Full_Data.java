import java.io.IOException;
import java.io.PrintWriter;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import Model.Service;
import Model.codecampus_Data;

@WebServlet("/View_Full_Data")
public class View_Full_Data extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Service n = new Service();
        Vector<codecampus_Data> users = n.Fetch_Full_Data();

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter O = response.getWriter();

        O.println("<!DOCTYPE html>");
        O.println("<html lang='en'><head><meta charset='UTF-8'>");
        O.println("<meta name='viewport' content='width=device-width,initial-scale=1.0'>");
        O.println("<title>CodeCampus – Admin Panel</title>");
        O.println("<link href='https://fonts.googleapis.com/css2?family=Syne:wght@400;600;700;800&family=DM+Sans:ital,wght@0,300;0,400;0,500;1,400&display=swap' rel='stylesheet'>");
        O.println("<link rel='stylesheet' href='https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css'>");

        /* ═══════════════════════════════ CSS ═══════════════════════════════ */
        O.println("<style>");
        O.println("*{margin:0;padding:0;box-sizing:border-box;}");
        O.println(":root{");
        O.println("  --bg:#07090f;");
        O.println("  --surface:#0e1118;");
        O.println("  --card:#13171f;");
        O.println("  --border:#1e2535;");
        O.println("  --accent:#00d4ff;");
        O.println("  --accent2:#0066ff;");
        O.println("  --green:#00e676;");
        O.println("  --red:#ff4f4f;");
        O.println("  --yellow:#ffd740;");
        O.println("  --text:#e8edf5;");
        O.println("  --muted:#4a5568;");
        O.println("  --muted2:#718096;");
        O.println("  --font-head:'Syne',sans-serif;");
        O.println("  --font-body:'DM Sans',sans-serif;");
        O.println("}");

        O.println("body{background:var(--bg);color:var(--text);font-family:var(--font-body);min-height:100vh;}");

        // Grain overlay
        O.println("body::after{content:'';position:fixed;inset:0;pointer-events:none;z-index:999;opacity:.03;");
        O.println("background-image:url(\"data:image/svg+xml,%3Csvg viewBox='0 0 200 200' xmlns='http://www.w3.org/2000/svg'%3E%3Cfilter id='n'%3E%3CfeTurbulence type='fractalNoise' baseFrequency='0.85' numOctaves='4'/%3E%3C/filter%3E%3Crect width='100%25' height='100%25' filter='url(%23n)'/%3E%3C/svg%3E\");}");

        // Header
        O.println("header{background:rgba(10,12,20,0.9);backdrop-filter:blur(20px);border-bottom:1px solid var(--border);padding:0 36px;height:70px;display:flex;align-items:center;justify-content:space-between;position:sticky;top:0;z-index:100;}");
        O.println(".logo{font-family:var(--font-head);font-size:20px;font-weight:800;letter-spacing:-.02em;}");
        O.println(".logo .cc{background:linear-gradient(90deg,var(--accent),var(--accent2));-webkit-background-clip:text;-webkit-text-fill-color:transparent;}");
        O.println(".logo .admin-badge{font-size:10px;font-weight:600;letter-spacing:.12em;text-transform:uppercase;color:var(--muted2);margin-left:10px;background:var(--border);padding:3px 8px;border-radius:4px;vertical-align:middle;}");
        O.println(".header-right{display:flex;align-items:center;gap:16px;font-size:13px;color:var(--muted2);}");
        O.println(".stat-pill{background:var(--card);border:1px solid var(--border);border-radius:8px;padding:6px 14px;font-family:var(--font-head);font-size:13px;}");
        O.println(".stat-pill span{color:var(--accent);font-weight:700;}");

        // Page wrapper
        O.println(".wrapper{max-width:1600px;margin:0 auto;padding:36px;}");

        // Top bar
        O.println(".topbar{display:flex;align-items:center;justify-content:space-between;margin-bottom:28px;gap:16px;flex-wrap:wrap;}");
        O.println(".page-title{font-family:var(--font-head);font-size:26px;font-weight:800;letter-spacing:-.02em;}");
        O.println(".page-title small{display:block;font-size:13px;font-weight:400;color:var(--muted2);margin-top:2px;font-family:var(--font-body);}");

        // Search box
        O.println(".search-wrap{display:flex;align-items:center;gap:12px;flex:1;max-width:600px;}");
        O.println(".search-box{position:relative;flex:1;}");
        O.println(".search-box i{position:absolute;left:14px;top:50%;transform:translateY(-50%);color:var(--muted2);font-size:14px;pointer-events:none;}");
        O.println(".search-box input{width:100%;background:var(--card);border:1px solid var(--border);border-radius:10px;padding:11px 14px 11px 40px;color:var(--text);font-family:var(--font-body);font-size:14px;outline:none;transition:.2s;}");
        O.println(".search-box input::placeholder{color:var(--muted);}");
        O.println(".search-box input:focus{border-color:var(--accent);box-shadow:0 0 0 3px rgba(0,212,255,.08);}");

        // Filter pills
        O.println(".filter-row{display:flex;gap:8px;flex-wrap:wrap;margin-bottom:20px;}");
        O.println(".filter-btn{padding:7px 16px;border-radius:20px;border:1px solid var(--border);background:var(--card);color:var(--muted2);font-size:12px;font-family:var(--font-head);font-weight:600;cursor:pointer;transition:.2s;letter-spacing:.03em;}");
        O.println(".filter-btn:hover{border-color:var(--accent);color:var(--accent);}");
        O.println(".filter-btn.active{background:rgba(0,212,255,.1);border-color:var(--accent);color:var(--accent);}");

        // Results count
        O.println(".results-count{font-size:13px;color:var(--muted2);margin-bottom:16px;}");
        O.println(".results-count span{color:var(--accent);font-weight:600;}");

        // Table container
        O.println(".table-wrap{background:var(--card);border:1px solid var(--border);border-radius:16px;overflow:hidden;}");
        O.println("table{width:100%;border-collapse:collapse;font-size:13px;}");

        // Table head
        O.println("thead tr{background:var(--surface);border-bottom:1px solid var(--border);}");
        O.println("thead th{padding:14px 16px;font-family:var(--font-head);font-size:10px;font-weight:700;letter-spacing:.1em;text-transform:uppercase;color:var(--muted2);text-align:left;white-space:nowrap;}");
        O.println("thead th i{margin-right:6px;color:var(--accent);opacity:.7;}");

        // Table body
        O.println("tbody tr{border-bottom:1px solid var(--border);transition:.15s;cursor:default;}");
        O.println("tbody tr:last-child{border-bottom:none;}");
        O.println("tbody tr:hover{background:rgba(0,212,255,.03);}");
        O.println("tbody td{padding:14px 16px;vertical-align:middle;color:var(--text);}");

        // Special cells
        O.println(".name-cell{display:flex;align-items:center;gap:10px;}");
        O.println(".thumb{width:36px;height:36px;border-radius:50%;object-fit:cover;border:2px solid var(--border);cursor:pointer;transition:.2s;}");
        O.println(".thumb:hover{border-color:var(--accent);transform:scale(1.1);}");
        O.println(".thumb-placeholder{width:36px;height:36px;border-radius:50%;background:linear-gradient(135deg,var(--accent2),var(--accent));display:flex;align-items:center;justify-content:center;font-family:var(--font-head);font-weight:700;font-size:13px;color:#fff;flex-shrink:0;}");
        O.println(".name-text{font-weight:500;}");
        O.println(".name-text small{display:block;color:var(--muted2);font-size:11px;}");

        O.println(".badge{display:inline-block;padding:3px 10px;border-radius:20px;font-size:11px;font-family:var(--font-head);font-weight:600;letter-spacing:.03em;}");
        O.println(".badge-blue{background:rgba(0,102,255,.15);color:#5b8ff9;border:1px solid rgba(0,102,255,.25);}");
        O.println(".badge-green{background:rgba(0,230,118,.12);color:var(--green);border:1px solid rgba(0,230,118,.25);}");
        O.println(".badge-yellow{background:rgba(255,215,64,.12);color:var(--yellow);border:1px solid rgba(255,215,64,.25);}");

        O.println(".doc-btn{display:inline-flex;align-items:center;gap:5px;padding:5px 10px;border-radius:6px;font-size:11px;font-family:var(--font-head);font-weight:600;cursor:pointer;border:1px solid var(--border);background:var(--surface);color:var(--muted2);text-decoration:none;transition:.2s;margin:2px;}");
        O.println(".doc-btn:hover{border-color:var(--accent);color:var(--accent);}");

        O.println(".meet-link{color:var(--accent);text-decoration:none;font-size:12px;display:inline-flex;align-items:center;gap:5px;}");
        O.println(".meet-link:hover{text-decoration:underline;}");

        O.println(".no-data{text-align:center;padding:60px;color:var(--muted);}");
        O.println(".no-data i{font-size:40px;margin-bottom:12px;display:block;opacity:.3;}");

        // Hidden row class
        O.println(".hidden{display:none!important;}");

        // Lightbox
        O.println(".lightbox{position:fixed;inset:0;background:rgba(0,0,0,.92);z-index:500;display:none;align-items:center;justify-content:center;backdrop-filter:blur(10px);}");
        O.println(".lightbox.open{display:flex;}");
        O.println(".lightbox img{max-width:90vw;max-height:90vh;border-radius:12px;box-shadow:0 30px 80px rgba(0,0,0,.8);}");
        O.println(".lightbox-close{position:fixed;top:20px;right:24px;font-size:28px;color:#fff;cursor:pointer;opacity:.7;transition:.2s;background:none;border:none;}");
        O.println(".lightbox-close:hover{opacity:1;transform:rotate(90deg);}");

        O.println("@keyframes fadeIn{from{opacity:0;transform:translateY(10px);}to{opacity:1;transform:translateY(0);}}");
        O.println("tbody tr{animation:fadeIn .3s ease both;}");
        for (int i = 1; i <= 20; i++) {
            O.println("tbody tr:nth-child(" + i + "){animation-delay:" + (i * 0.03) + "s;}");
        }

        O.println("</style></head><body>");

        /* ═══════════════════════════════ HEADER ═══════════════════════════════ */
        O.println("<header>");
        O.println("<div class='logo'><span class='cc'>CodeCampus</span><span class='admin-badge'>Admin</span></div>");
        O.println("<div class='header-right'>");
        O.println("<div class='stat-pill'>Total Students: <span id='totalCount'>" + (users != null ? users.size() : 0) + "</span></div>");
        O.println("<div class='stat-pill'><i class='fa fa-circle' style='color:var(--green);font-size:8px;margin-right:6px;'></i>Live</div>");
        O.println("</div></header>");

        /* ═══════════════════════════════ WRAPPER ═══════════════════════════════ */
        O.println("<div class='wrapper'>");

        // Top bar
        O.println("<div class='topbar'>");
        O.println("<div class='page-title'>Student Records<small>Manage and search all registered students</small></div>");
        O.println("<div class='search-wrap'>");
        O.println("<div class='search-box'><i class='fa fa-search'></i>");
        O.println("<input type='text' id='searchInput' placeholder='Search by name, email, phone, course, age, class time…' oninput='filterTable()'>");
        O.println("</div></div></div>");

        // Filter pills
        O.println("<div class='filter-row'>");
        O.println("<button class='filter-btn active' onclick='setFilter(\"all\",this)'>All</button>");
        O.println("<button class='filter-btn' onclick='setFilter(\"name\",this)'><i class='fa fa-user'></i> Name</button>");
        O.println("<button class='filter-btn' onclick='setFilter(\"email\",this)'><i class='fa fa-envelope'></i> Email</button>");
        O.println("<button class='filter-btn' onclick='setFilter(\"mobile\",this)'><i class='fa fa-phone'></i> Phone</button>");
        O.println("<button class='filter-btn' onclick='setFilter(\"course\",this)'><i class='fa fa-book'></i> Course</button>");
        O.println("<button class='filter-btn' onclick='setFilter(\"age\",this)'><i class='fa fa-calendar'></i> Age</button>");
        O.println("<button class='filter-btn' onclick='setFilter(\"time\",this)'><i class='fa fa-clock'></i> Class Time</button>");
        O.println("</div>");

        O.println("<div class='results-count'>Showing <span id='resultNum'>" + (users != null ? users.size() : 0) + "</span> students</div>");

        /* ═══════════════════════════════ TABLE ═══════════════════════════════ */
        O.println("<div class='table-wrap'>");
        O.println("<table id='studentTable'>");
        O.println("<thead><tr>");
        O.println("<th><i class='fa fa-user'></i>Student</th>");
        O.println("<th><i class='fa fa-user-tie'></i>Father</th>");
        O.println("<th><i class='fa fa-envelope'></i>Email</th>");
        O.println("<th><i class='fa fa-phone'></i>Mobile</th>");
        O.println("<th><i class='fa fa-cake-candles'></i>DOB / Age</th>");
        O.println("<th><i class='fa fa-venus-mars'></i>Gender</th>");
        O.println("<th><i class='fa fa-building-columns'></i>College</th>");
        O.println("<th><i class='fa fa-book-open'></i>Course</th>");
        O.println("<th><i class='fa fa-id-card'></i>Aadhaar</th>");
        O.println("<th><i class='fa fa-clock'></i>Class Time</th>");
        O.println("<th><i class='fa fa-video'></i>Meet Link</th>");
        O.println("<th><i class='fa fa-file'></i>Documents</th>");
        O.println("</tr></thead>");
        O.println("<tbody id='tableBody'>");

        if (users != null) {
            for (codecampus_Data d : users) {

                // Pre-encode images
                String photoB64 = "", memoB64 = "", resumeB64 = "";

                try {
                    if (d.getPhotoImage() != null) {
                        byte[] b = d.getPhotoImage().readAllBytes();
                        photoB64 = java.util.Base64.getEncoder().encodeToString(b);
                    }
                } catch (Exception ignored) {}

                try {
                    if (d.getMemoImage() != null) {
                        byte[] b = d.getMemoImage().readAllBytes();
                        memoB64 = java.util.Base64.getEncoder().encodeToString(b);
                    }
                } catch (Exception ignored) {}

                try {
                    if (d.getResumeImage() != null) {
                        byte[] b = d.getResumeImage().readAllBytes();
                        resumeB64 = java.util.Base64.getEncoder().encodeToString(b);
                    }
                } catch (Exception ignored) {}

                String name       = d.getFullName()      != null ? d.getFullName()      : "";
                String father     = d.getFatherName()    != null ? d.getFatherName()    : "";
                String email      = d.getEmail()         != null ? d.getEmail()         : "";
                String mobile     = d.getMobile()        != null ? d.getMobile()        : "";
                String dob        = d.getDob()           != null ? d.getDob()           : "";
                String gender     = d.getGender()        != null ? d.getGender()        : "";
                String college    = d.getCollegeName()   != null ? d.getCollegeName()   : "";
                String course     = d.getCourse()        != null ? d.getCourse()        : "";
                String aadhaar    = d.getAadhaarNumber() != null ? d.getAadhaarNumber() : "";
                String classTime  = d.getClassTime()     != null ? d.getClassTime()     : "";
                String gLink      = d.getG_link()        != null ? d.getG_link()        : "#";
                String age        = String.valueOf(d.getAge());

                // Data attributes for JS search
                O.println("<tr data-name='" + name.toLowerCase() + "' " +
                          "data-email='" + email.toLowerCase() + "' " +
                          "data-mobile='" + mobile + "' " +
                          "data-course='" + course.toLowerCase() + "' " +
                          "data-age='" + age + "' " +
                          "data-time='" + classTime + "'>");

                // Name + photo
                O.println("<td><div class='name-cell'>");
                if (!photoB64.isEmpty()) {
                    O.println("<img class='thumb' src='data:image/jpeg;base64," + photoB64 + "' onclick=\"openLightbox('data:image/jpeg;base64," + photoB64 + "')\" title='View photo'>");
                } else {
                    String init = name.length() > 0 ? name.substring(0,1).toUpperCase() : "?";
                    O.println("<div class='thumb-placeholder'>" + init + "</div>");
                }
                O.println("<div class='name-text'>" + name + "<small>" + college + "</small></div>");
                O.println("</div></td>");

                O.println("<td>" + father + "</td>");
                O.println("<td><a href='mailto:" + email + "' style='color:var(--accent);text-decoration:none;font-size:12px;'>" + email + "</a></td>");
                O.println("<td>" + mobile + "</td>");
                O.println("<td>" + dob + "<br><span class='badge badge-yellow'>" + age + " yrs</span></td>");

                // Gender badge
                String genderBadge = gender.equalsIgnoreCase("Male") ? "badge-blue" : "badge-green";
                O.println("<td><span class='badge " + genderBadge + "'>" + gender + "</span></td>");

                O.println("<td style='font-size:12px;max-width:160px;'>" + college + "</td>");
                O.println("<td><span class='badge badge-blue'>" + course + "</span></td>");
                O.println("<td style='font-family:monospace;font-size:12px;letter-spacing:.05em;'>" + aadhaar + "</td>");
                O.println("<td><span class='badge badge-green'><i class='fa fa-clock' style='margin-right:4px;'></i>" + classTime + "</span></td>");

                // Meet link
                O.println("<td>");
                if (!gLink.equals("#") && !gLink.isEmpty()) {
                    O.println("<a class='meet-link' href='" + gLink + "' target='_blank'><i class='fa fa-video'></i>Join</a>");
                } else {
                    O.println("<span style='color:var(--muted);font-size:12px;'>—</span>");
                }
                O.println("</td>");

                // Documents
                O.println("<td>");
                if (!photoB64.isEmpty()) {
                    O.println("<a class='doc-btn' onclick=\"openLightbox('data:image/jpeg;base64," + photoB64 + "')\"><i class='fa fa-image'></i>Photo</a>");
                }
                if (!memoB64.isEmpty()) {
                    O.println("<a class='doc-btn' onclick=\"openLightbox('data:image/jpeg;base64," + memoB64 + "')\"><i class='fa fa-file-image'></i>Memo</a>");
                    O.println("<a class='doc-btn' href='data:image/jpeg;base64," + memoB64 + "' download='memo_" + name.replaceAll(" ","_") + "'><i class='fa fa-download'></i></a>");
                }
                if (!resumeB64.isEmpty()) {
                    O.println("<a class='doc-btn' onclick=\"openLightbox('data:image/jpeg;base64," + resumeB64 + "')\"><i class='fa fa-file-lines'></i>Resume</a>");
                    O.println("<a class='doc-btn' href='data:image/jpeg;base64," + resumeB64 + "' download='resume_" + name.replaceAll(" ","_") + "'><i class='fa fa-download'></i></a>");
                }
                if (photoB64.isEmpty() && memoB64.isEmpty() && resumeB64.isEmpty()) {
                    O.println("<span style='color:var(--muted);font-size:12px;'>No docs</span>");
                }
                O.println("</td>");

                O.println("</tr>");
            }
        }

        O.println("</tbody></table>");

        // Empty state (shown via JS when no results)
        O.println("<div class='no-data hidden' id='noData'><i class='fa fa-magnifying-glass'></i>No students found matching your search.</div>");

        O.println("</div>"); // table-wrap
        O.println("</div>"); // wrapper

        /* ═══════════════════════════════ LIGHTBOX ═══════════════════════════════ */
        O.println("<div class='lightbox' id='lightbox' onclick='closeLightbox()'>");
        O.println("<button class='lightbox-close' onclick='closeLightbox()'>&#x2715;</button>");
        O.println("<img id='lightboxImg' src='' alt='document'>");
        O.println("</div>");

        /* ═══════════════════════════════ JS ═══════════════════════════════ */
        O.println("<script>");

        O.println("let currentFilter = 'all';");

        O.println("function setFilter(f, btn){");
        O.println("  currentFilter = f;");
        O.println("  document.querySelectorAll('.filter-btn').forEach(b => b.classList.remove('active'));");
        O.println("  btn.classList.add('active');");
        O.println("  filterTable();");
        O.println("}");

        O.println("function filterTable(){");
        O.println("  const q = document.getElementById('searchInput').value.toLowerCase().trim();");
        O.println("  const rows = document.querySelectorAll('#tableBody tr');");
        O.println("  let visible = 0;");
        O.println("  rows.forEach(row => {");
        O.println("    let match = false;");
        O.println("    if(!q){ match = true; }");
        O.println("    else if(currentFilter === 'all'){");
        O.println("      match = row.dataset.name.includes(q) || row.dataset.email.includes(q) ||");
        O.println("              row.dataset.mobile.includes(q) || row.dataset.course.includes(q) ||");
        O.println("              row.dataset.age.includes(q) || row.dataset.time.includes(q);");
        O.println("    } else {");
        O.println("      match = (row.dataset[currentFilter] || '').includes(q);");
        O.println("    }");
        O.println("    row.classList.toggle('hidden', !match);");
        O.println("    if(match) visible++;");
        O.println("  });");
        O.println("  document.getElementById('resultNum').textContent = visible;");
        O.println("  document.getElementById('noData').classList.toggle('hidden', visible > 0);");
        O.println("  document.querySelector('.table-wrap table').style.display = visible > 0 ? '' : 'none';");
        O.println("}");

        O.println("function openLightbox(src){");
        O.println("  document.getElementById('lightboxImg').src = src;");
        O.println("  document.getElementById('lightbox').classList.add('open');");
        O.println("}");

        O.println("function closeLightbox(){");
        O.println("  document.getElementById('lightbox').classList.remove('open');");
        O.println("}");

        O.println("document.addEventListener('keydown', e => { if(e.key === 'Escape') closeLightbox(); });");

        O.println("</script></body></html>");
    }
}
//--------------------------------------------------------new-code------------------------------------------------------------------------


