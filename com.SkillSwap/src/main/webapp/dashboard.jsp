<%
    String user = (String) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.html?error=invalid");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"/>
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Dashboard — SkillSwap</title>
  <link rel="stylesheet" href="css/style.css"/>
  <style>
    .dashboard-grid {
      display: grid;
      grid-template-columns: 300px 1fr;
      gap: 2rem;
      align-items: start;
    }
    @media (max-width: 900px) {
      .dashboard-grid { grid-template-columns: 1fr; }
    }

    .profile-card {
      background: var(--bg-card);
      border-radius: var(--radius-xl);
      border: 1px solid var(--border);
      padding: 28px;
      box-shadow: var(--shadow-sm);
      position: sticky;
      top: 88px;
      animation: fadeInUp 0.4s ease both;
    }
    .profile-header { text-align: center; margin-bottom: 1.4rem; }
    .profile-avatar {
      width: 82px; height: 82px; border-radius: 50%;
      background: linear-gradient(135deg, var(--primary), var(--accent));
      display: flex; align-items: center; justify-content: center;
      font-family: var(--font-display); font-size: 2rem; font-weight: 700;
      color: white; margin: 0 auto 1rem;
      box-shadow: 0 8px 24px rgba(45,212,191,0.35);
      animation: float 6s ease-in-out infinite;
    }
    .profile-name  { font-family:var(--font-display); font-size:1.15rem; font-weight:700; }
    .profile-user  { color:var(--text-muted); font-size:0.82rem; }
    .profile-loc   { color:var(--text-secondary); font-size:0.85rem; margin-top:4px; }
    .profile-rating {
      display:flex; align-items:center; justify-content:center;
      gap:6px; margin-top:8px;
    }
    .profile-stats {
      display: grid; grid-template-columns: 1fr 1fr;
      gap: 10px; margin-top: 1.2rem;
    }
    .profile-stat {
      background: var(--bg);
      border-radius: var(--radius-sm);
      padding: 12px; text-align: center;
      border: 1px solid var(--border);
    }
    .profile-stat-num {
      font-family:var(--font-display); font-size:1.4rem;
      font-weight:700; color:var(--primary-dark);
    }
    .profile-stat-lbl {
      font-size:0.72rem; color:var(--text-muted); font-weight:500;
      text-transform:uppercase; letter-spacing:0.04em;
    }

    .add-skill-toggle {
      background: var(--primary-light);
      border: 1.5px dashed var(--border-strong);
      border-radius: var(--radius-md);
      padding: 14px 18px; cursor: pointer;
      text-align: center; font-size: 0.88rem; font-weight: 600;
      color: var(--primary-dark); transition: var(--transition);
      display: flex; align-items: center; justify-content: center; gap: 6px;
    }
    .add-skill-toggle:hover { background: var(--primary); color: white; }

    .skill-form-panel {
      background: var(--bg);
      border: 1px solid var(--border);
      border-radius: var(--radius-md);
      padding: 20px; margin-top: 10px;
      animation: fadeInDown 0.3s ease;
    }

    .skills-container {
      display: flex; flex-wrap: wrap; gap: 8px;
      min-height: 36px;
    }
    .no-skills {
      font-size:0.82rem; color:var(--text-muted); font-style:italic;
    }

    .quick-nav {
      display: flex; flex-direction: column; gap: 4px;
      margin-top: 1.2rem; border-top: 1px solid var(--border);
      padding-top: 1.2rem;
    }
    .quick-nav-link {
      display: flex; align-items: center; gap: 10px;
      padding: 10px 12px; border-radius: var(--radius-sm);
      font-size: 0.88rem; font-weight: 500; color: var(--text-secondary);
      transition: var(--transition); text-decoration: none;
    }
    .quick-nav-link:hover {
      background: var(--primary-light); color: var(--primary-dark);
    }
    .quick-nav-link .nav-icon { font-size: 1rem; }
  </style>
</head>
<body>

  <nav class="navbar">
    <a href="dashboard.jsp" class="navbar-brand">
      <div class="logo-icon">⇄</div>SkillSwap
    </a>
    <ul class="navbar-nav">
      <li><a href="dashboard.jsp"  class="nav-link active">Dashboard</a></li>
      <li><a href="browse.html"    class="nav-link">Browse</a></li>
      <li><a href="requests.html"  class="nav-link">Requests</a></li>
      <li>
        <a href="<%= request.getContextPath() %>/LogoutServlet"
           class="btn btn-secondary btn-sm">Sign Out</a>
      </li>
    </ul>
  </nav>

  <div class="page-wrapper">
    <div id="alertContainer"></div>

    <div class="page-header">
      <h1 class="page-title">My Dashboard</h1>
      <p class="page-subtitle">Manage your skills and track your swaps</p>
    </div>

    <div class="dashboard-grid">

      <!-- ── Left: Profile Sidebar ── -->
      <aside>
        <div class="profile-card">
          <div class="profile-header">
            <div class="profile-avatar" id="profileAvatar">?</div>
            <div class="profile-name"   id="profileName">Loading...</div>
            <div class="profile-user"   id="profileUsername">@username</div>
            <div class="profile-loc"    id="profileLocation"></div>
            <div class="profile-rating">
              <span style="color:var(--warning)">★</span>
              <span id="profileRating" style="font-weight:600">0.0</span>
              <span class="text-muted" style="font-size:0.78rem">rating</span>
            </div>
          </div>

          <div class="profile-stats">
            <div class="profile-stat">
              <div class="profile-stat-num" id="statOffered">0</div>
              <div class="profile-stat-lbl">Skills Offered</div>
            </div>
            <div class="profile-stat">
              <div class="profile-stat-num" id="statWanted">0</div>
              <div class="profile-stat-lbl">Skills Wanted</div>
            </div>
            <div class="profile-stat">
              <div class="profile-stat-num" id="statSwaps">0</div>
              <div class="profile-stat-lbl">Swaps Done</div>
            </div>
            <div class="profile-stat">
              <div class="profile-stat-num" id="statPending">0</div>
              <div class="profile-stat-lbl">Pending</div>
            </div>
          </div>

          <div class="quick-nav">
            <a href="browse.html" class="quick-nav-link">
              <span class="nav-icon">🔍</span> Browse Users
            </a>
            <a href="requests.html" class="quick-nav-link">
              <span class="nav-icon">📨</span> My Requests
            </a>
            <a href="<%= request.getContextPath() %>/LogoutServlet"
               class="quick-nav-link">
              <span class="nav-icon">🚪</span> Sign Out
            </a>
          </div>
        </div>
      </aside>

      <!-- ── Right: Main Content ── -->
      <main>

        <!-- Add Skill Section -->
        <div class="add-skill-toggle" id="toggleSkillForm">
</div>

          <!-- ✅ Single toggle button with correct ID -->
          <div class="add-skill-toggle" id="addSkillBtn">
            + Add New Skill
          </div>

          <div class="skill-form-panel hidden" id="skillFormPanel">
            <form action="skill" method="POST">
              <input type="hidden" name="action" value="add"/>
              <div style="display:grid;grid-template-columns:1fr 1fr;gap:14px">
                <div class="form-group">
                  <label class="form-label">Skill Name *</label>
                  <input type="text" name="skillName" class="form-control"
                         placeholder="e.g. Python, Cooking, Guitar"
                         required maxlength="100"/>
                </div>
                <div class="form-group">
                  <label class="form-label">Category *</label>
                  <select name="category" class="form-control" required>
                    <option value="">Select Category</option>
                    <option>Technology</option>
                    <option>Design</option>
                    <option>Business</option>
                    <option>Language</option>
                    <option>Music</option>
                    <option>Cooking</option>
                    <option>Sports &amp; Fitness</option>
                    <option>Arts &amp; Crafts</option>
                    <option>Academic</option>
                    <option>Other</option>
                  </select>
                </div>
                <div class="form-group">
                  <label class="form-label">Type *</label>
                  <select name="type" class="form-control" required>
                    <option value="">I want to...</option>
                    <option value="OFFER">Offer (I can teach)</option>
                    <option value="WANT">Want (I want to learn)</option>
                  </select>
                </div>
                <div class="form-group">
                  <label class="form-label">Proficiency Level</label>
                  <select name="proficiency" class="form-control">
                    <option value="Beginner">Beginner</option>
                    <option value="Intermediate" selected>Intermediate</option>
                    <option value="Expert">Expert</option>
                  </select>
                </div>
              </div>
              <div class="form-group">
                <label class="form-label">Description (optional)</label>
                <textarea name="description" class="form-control" rows="2"
                          placeholder="Briefly describe your skill..."
                          maxlength="300"></textarea>
              </div>
              <div style="display:flex;gap:10px">
                <button type="submit" class="btn btn-primary">Add Skill</button>
                <!-- ✅ correct cancel button ID -->
                <button type="button" class="btn btn-secondary"
                        id="cancelSkillBtn">Cancel</button>
              </div>
            </form>
          </div>
        </div>

        <!-- Skills I Offer -->
        <div class="card mb-3">
          <div class="section-header">
            <div class="section-title">Skills I Offer</div>
            <span class="badge badge-offer" id="offerCount">0</span>
          </div>
          <div class="skills-container" id="offeredSkills">
            <span class="no-skills">No skills offered yet. Add one above!</span>
          </div>
        </div>

        <!-- Skills I Want -->
        <div class="card mb-3">
          <div class="section-header">
            <div class="section-title">Skills I Want</div>
            <span class="badge badge-want" id="wantCount">0</span>
          </div>
          <div class="skills-container" id="wantedSkills">
            <span class="no-skills">No skills wanted yet. Add one above!</span>
          </div>
        </div>

        <!-- Bio -->
        <div class="card">
          <div class="section-header">
            <div class="section-title">About Me</div>
          </div>
          <p id="profileBio"
             style="color:var(--text-secondary);font-size:0.93rem;line-height:1.7">
            No bio added yet.
          </p>
        </div>

      </main>
    </div>
  </div>

  <footer>
    <strong style="font-family:var(--font-display);color:var(--primary-dark)">
      SkillSwap
    </strong>
    — Peer-to-Peer Skill Exchange
  </footer>

  <script src="js/main.js"></script>
  <script>

    // ── Toggle Skill Form ────────────────────────────────
    function toggleSkillForm() {
      const panel    = document.getElementById('skillFormPanel');
      const btn      = document.getElementById('addSkillBtn');
      const isHidden = panel.classList.toggle('hidden');
      btn.textContent = isHidden ? '+ Add New Skill' : '✕ Cancel';
    }

    // Attach listeners after DOM loads
    document.addEventListener('DOMContentLoaded', function () {
      document.getElementById('addSkillBtn')
              .addEventListener('click', toggleSkillForm);
      document.getElementById('cancelSkillBtn')
              .addEventListener('click', toggleSkillForm);
    });

    // ── Load dashboard data ──────────────────────────────
    async function loadDashboard() {
      try {
        const res = await fetch('api/dashboard');
        if (!res.ok) {
          window.location.href = 'login.html';
          return;
        }

        const data = await res.json();
        const u    = data.user || {};

        // Profile
        document.getElementById('profileAvatar').textContent =
          u.fullName ? u.fullName.charAt(0).toUpperCase() : '?';
        document.getElementById('profileName').textContent =
          u.fullName || 'User';
        document.getElementById('profileUsername').textContent =
          '@' + (u.username || '');
        document.getElementById('profileLocation').textContent =
          u.location || '';
        document.getElementById('profileRating').textContent =
          parseFloat(u.rating || 0).toFixed(1);
        document.getElementById('profileBio').textContent =
          u.bio || 'No bio added yet.';

        // Stats
        const offered = data.offeredSkills || [];
        const wanted  = data.wantedSkills  || [];

        document.getElementById('statOffered').textContent  = offered.length;
        document.getElementById('statWanted').textContent   = wanted.length;
        document.getElementById('statSwaps').textContent    = u.totalSwaps || 0;
        document.getElementById('statPending').textContent  = data.pendingCount || 0;
        document.getElementById('offerCount').textContent   = offered.length;
        document.getElementById('wantCount').textContent    = wanted.length;

        // Skills
        renderSkills('offeredSkills', offered, 'badge-offer');
        renderSkills('wantedSkills',  wanted,  'badge-want');

      } catch (err) {
        console.error('Dashboard load error:', err);
        window.location.href = 'login.html';
      }
    }

    // ── Render skill chips ───────────────────────────────
    function renderSkills(containerId, skills, chipClass) {
      const container = document.getElementById(containerId);

      if (!skills || skills.length === 0) {
        container.innerHTML =
          '<span class="no-skills">No skills added yet.</span>';
        return;
      }

      let html = '';
      skills.forEach(s => {
        html += `
          <form action="skill" method="POST" style="display:inline"
                onsubmit="return confirm('Remove this skill?')">
            <input type="hidden" name="action"  value="delete"/>
            <input type="hidden" name="skillId" value="\${s.skillId}"/>
            <button type="submit"
                    class="skill-chip \${chipClass}"
                    title="\${escHtml(s.proficiencyLevel || '')}">
              \${escHtml(s.skillName)}
              <span class="chip-delete">✕</span>
            </button>
          </form>`;
      });

      container.innerHTML = html;
    }

    // ── HTML escape ──────────────────────────────────────
    function escHtml(str) {
      if (!str) return '';
      return str
        .replace(/&/g,  "&amp;")
        .replace(/</g,  "&lt;")
        .replace(/>/g,  "&gt;")
        .replace(/"/g,  "&quot;")
        .replace(/'/g,  "&#039;");
    }

    window.onload = loadDashboard;

  </script>
</body>
</html>