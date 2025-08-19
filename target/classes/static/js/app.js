// Lightweight UI interactions: ripple, toasts, search/sort, modal helpers, skeletons, charts
(function () {
  document.addEventListener('click', function (e) {
    const btn = e.target.closest('.btn');
    if (!btn) return;
    // ripple
    const circle = document.createElement('span');
    circle.className = 'ripple';
    const rect = btn.getBoundingClientRect();
    circle.style.left = (e.clientX - rect.left) + 'px';
    circle.style.top = (e.clientY - rect.top) + 'px';
    btn.appendChild(circle);
    setTimeout(() => circle.remove(), 600);
  });

  // Bootstrap toast convenience
  window.showToast = function (message, variant = 'bg-success') {
    const root = document.getElementById('toast-root');
    if (!root) return;
    const wrapper = document.createElement('div');
    wrapper.innerHTML = `
      <div class="toast align-items-center text-white ${variant}" role="alert" aria-live="assertive" aria-atomic="true" data-bs-delay="2500">
        <div class="d-flex">
          <div class="toast-body">${message}</div>
          <button type="button" class="btn-close btn-close-white me-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
        </div>
      </div>`;
    const toast = wrapper.firstElementChild;
    root.appendChild(toast);
    const bsToast = new bootstrap.Toast(toast);
    bsToast.show();
    toast.addEventListener('hidden.bs.toast', () => toast.remove());
  };

  // flash toasts
  document.addEventListener('DOMContentLoaded', function () {
    const el = document.querySelector('[data-toast-success]');
    if (el) showToast(el.getAttribute('data-toast-success'), 'bg-success');
  });

  // table search and sort (basic)
  window.initTableTools = function (tableSelector, searchInputSelector) {
    const table = document.querySelector(tableSelector);
    const search = document.querySelector(searchInputSelector);
    if (!table || !search) return;
    const rows = Array.from(table.querySelectorAll('tbody tr'));
    search.addEventListener('input', () => {
      const q = search.value.toLowerCase();
      rows.forEach(r => {
        const text = r.innerText.toLowerCase();
        r.style.display = text.includes(q) ? '' : 'none';
      });
    });
    // sortable headers
    table.querySelectorAll('th').forEach((th, idx) => {
      th.style.cursor = 'pointer';
      th.addEventListener('click', () => {
        const sorted = rows.sort((a, b) => {
          const ta = a.children[idx]?.innerText.trim().toLowerCase() || '';
          const tb = b.children[idx]?.innerText.trim().toLowerCase() || '';
          return ta.localeCompare(tb, undefined, { numeric: true });
        });
        const tbody = table.querySelector('tbody');
        tbody.innerHTML = '';
        sorted.forEach(r => tbody.appendChild(r));
      });
    });
  };

  // charts init
  window.renderBar = function (ctx, labels, data) {
    return new Chart(ctx, {
      type: 'bar',
      data: { labels, datasets: [{ label: 'Average Score', data, backgroundColor: '#5b9cff' }] },
      options: { animation: { duration: 800 }, scales: { y: { beginAtZero: true, suggestedMax: 100 } } }
    });
  };
  window.renderLine = function (ctx, labels, data) {
    return new Chart(ctx, {
      type: 'line',
      data: { labels, datasets: [{ label: 'Average Score', data, borderColor: '#26d07c', tension: .35 }] },
      options: { animation: { duration: 800 }, scales: { y: { beginAtZero: true, suggestedMax: 100 } } }
    });
  };
})();
