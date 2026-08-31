/**
 * SkillSwap — Main JavaScript Utilities (SAFE VERSION)
 */

// ── Alert System ──────────────────────────────────────────
const AlertUtil = {
  icons: {
    success: '✓',
    danger:  '✕',
    info:    'ℹ',
    warning: '⚠'
  },

  show(type, message, containerId = 'alertContainer', duration = 4000) {
    const container = document.getElementById(containerId);
    if (!container) return;

    const alert = document.createElement('div');
    alert.className = `alert alert-${type}`;
    alert.innerHTML = `<span>${this.icons[type] || 'ℹ'}</span><span>${message}</span>`;
    container.appendChild(alert);

    if (duration > 0) {
      setTimeout(() => {
        alert.style.opacity = '0';
        alert.style.transform = 'translateY(-8px)';
        alert.style.transition = 'all 0.3s ease';
        setTimeout(() => {
          if (alert && alert.parentNode) {
            alert.parentNode.removeChild(alert);
          }
        }, 300);
      }, duration);
    }

    return alert;
  }
};

// ── Query String Parser ───────────────────────────────────
function getQueryParam(key) {
  try {
    const url = new URLSearchParams(window.location.search);
    return url.get(key);
  } catch (e) {
    return null;
  }
}

// ── Handle URL-based Alerts ───────────────────────────────
function handleURLAlerts() {
  const messages = {
    registered:        ['success', 'Account created! Please log in.'],
    skill_added:       ['success', 'Skill added successfully!'],
    skill_deleted:     ['success', 'Skill removed.'],
    request_sent:      ['success', 'Swap request sent!'],
    status_updated:    ['success', 'Request status updated.'],
    feedback_submitted:['success', 'Feedback submitted!'],

    required:          ['danger',  'Please fill in all required fields.'],
    password_mismatch: ['danger',  'Passwords do not match.'],
    weak_password:     ['danger',  'Password must be at least 6 characters.'],
    email_exists:      ['danger',  'Email is already registered.'],
    username_exists:   ['danger',  'Username already taken.'],
    invalid:           ['danger',  'Invalid email or password.'],
    db_error:          ['danger',  'Database error. Please try again.'],
    server:            ['danger',  'Server error. Please try again.'],
    skill_required:    ['danger',  'Please fill in all skill fields.'],
    send_failed:       ['danger',  'Failed to send request.'],
    invalid_rating:    ['danger',  'Please select a rating between 1-5.'],
    feedback_exists:   ['warning', 'You have already submitted feedback.'],
    delete_failed:     ['danger',  'Could not delete skill.'],
  };

  const error   = getQueryParam('error');
  const success = getQueryParam('success');
  const key     = error || success;

  if (key && messages[key]) {
    const [type, msg] = messages[key];
    AlertUtil.show(type, msg);
  }
}

// ── Modal System ──────────────────────────────────────────
const Modal = {
  open(id) {
    const el = document.getElementById(id);
    if (!el) return;

    el.style.display = 'flex';
    document.body.style.overflow = 'hidden';
  },

  close(id) {
    const el = document.getElementById(id);
    if (!el) return;

    el.style.display = 'none';
    document.body.style.overflow = '';
  },

  closeOnOverlay(event, id) {
    if (event.target === event.currentTarget) {
      this.close(id);
    }
  }
};

// Close modal on overlay click
document.addEventListener('click', function(e) {
  if (e.target && e.target.classList.contains('modal-overlay')) {
    e.target.style.display = 'none';
    document.body.style.overflow = '';
  }
});

// Close modal on ESC
document.addEventListener('keydown', function(e) {
  if (e.key === 'Escape') {
    const modals = document.querySelectorAll('.modal-overlay');
    if (!modals) return;

    modals.forEach(m => {
      m.style.display = 'none';
    });

    document.body.style.overflow = '';
  }
});

// ── Tabs ──────────────────────────────────────────────────
function initTabs(tabGroupId) {
  const container = document.getElementById(tabGroupId);
  if (!container) return;

  const buttons = container.querySelectorAll('.tab-btn');
  const panels  = document.querySelectorAll('.tab-panel');

  if (!buttons.length || !panels.length) return;

  buttons.forEach(btn => {
    btn.addEventListener('click', () => {

      buttons.forEach(b => b.classList.remove('active'));
      panels.forEach(p => p.classList.add('hidden'));

      btn.classList.add('active');

      const tabId = btn.getAttribute('data-tab');
      if (!tabId) return;

      const target = document.getElementById(tabId);
      if (target) target.classList.remove('hidden');
    });
  });
}

// ── Star Rating ───────────────────────────────────────────
function initStarRating(inputId = 'ratingInput') {
  const stars = document.querySelectorAll('.star-input');
  const input = document.getElementById(inputId);

  if (!stars.length || !input) return;

  stars.forEach(star => {

    star.addEventListener('click', () => {
      const val = parseInt(star.getAttribute('data-value'));
      if (isNaN(val)) return;

      input.value = val;

      stars.forEach(s => {
        const v = parseInt(s.getAttribute('data-value'));
        s.classList.toggle('filled', v <= val);
      });
    });

    star.addEventListener('mouseenter', () => {
      const val = parseInt(star.getAttribute('data-value'));
      if (isNaN(val)) return;

      stars.forEach(s => {
        const v = parseInt(s.getAttribute('data-value'));
        s.classList.toggle('filled', v <= val);
      });
    });

  });

  const starContainer = document.querySelector('.star-rating');
  if (starContainer) {
    starContainer.addEventListener('mouseleave', () => {
      const val = parseInt(input.value) || 0;

      stars.forEach(s => {
        const v = parseInt(s.getAttribute('data-value'));
        s.classList.toggle('filled', v <= val);
      });
    });
  }
}

// ── Animate on Scroll ─────────────────────────────────────
function initScrollAnimations() {

  if (!('IntersectionObserver' in window)) return;

  const observer = new IntersectionObserver((entries, obs) => {
    entries.forEach(entry => {
      if (entry.isIntersecting) {
        entry.target.style.animationPlayState = 'running';
        obs.unobserve(entry.target);
      }
    });
  }, { threshold: 0.1 });

  const elements = document.querySelectorAll('.card, .user-card, .request-card, .stat-card');

  elements.forEach(el => {
    el.style.animationPlayState = 'paused';
    observer.observe(el);
  });
}

// ── Format Date ───────────────────────────────────────────
function formatDate(dateStr) {
  if (!dateStr) return '—';

  const d = new Date(dateStr);
  if (isNaN(d.getTime())) return '—';

  return d.toLocaleDateString('en-IN', {
    day: 'numeric',
    month: 'short',
    year: 'numeric'
  });
}

// ── Confirm Action ────────────────────────────────────────
function confirmAction(message) {
  return window.confirm(message);
}

// ── Navbar active link ────────────────────────────────────
function setActiveNavLink() {
  const path = window.location.pathname.split('/').pop();

  const links = document.querySelectorAll('.nav-link');
  if (!links.length) return;

  links.forEach(link => {
    const href = link.getAttribute('href') || '';
    if (path && href.includes(path)) {
      link.classList.add('active');
    }
  });
}

// ── Init on DOM ready ─────────────────────────────────────
document.addEventListener('DOMContentLoaded', () => {
  handleURLAlerts();
  setActiveNavLink();
  initScrollAnimations();
  initStarRating();

  // Optional: init tabs if used
  // initTabs('yourTabContainerId');
});