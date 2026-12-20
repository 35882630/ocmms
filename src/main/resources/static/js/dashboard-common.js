/* global document, window */
(function () {
  function createRefresh(tasks, statusElement) {
    let running = false;

    return async function refresh() {
      if (running) return;
      running = true;
      try {
        const results = await Promise.allSettled(tasks.map(task => Promise.resolve().then(task)));
        console.log(results);
        const failed = results
          .map((result, index) => {
            if (result.status === 'fulfilled') return null;
            console.error(`Dashboard update failed: ${tasks[index].name}`, result.reason);
            return tasks[index].name;
          })
          .filter(Boolean);
        //statusElement.textContent = failed.length ? `UPDATE FAILED (${failed.length}); RETRYING AT NEXT REFRESH` : '';
        //statusElement.title = failed.join(', ');
      } finally {
        running = false;
      }
    };
  }

  function renderTicker(track, messages) {
    const fragment = document.createDocumentFragment();
    messages.forEach(message => {
      const span = document.createElement('span');
      if (typeof message.messageType === 'string' && /^[a-zA-Z0-9_-]+$/.test(message.messageType)) {
        span.className = message.messageType;
      }
      span.textContent = message.message;
      fragment.appendChild(span);
    });
    track.replaceChildren(fragment);
  }

  function renderRecognition(track, dots, items, currentIndex) {
    const activeIndex = items.length ? currentIndex % items.length : 0;
    const cards = document.createDocumentFragment();
    const indicators = document.createDocumentFragment();
    items.forEach((item, index) => {
      const card = document.createElement('div');
      card.className = `marquee-item${index === activeIndex ? ' active' : ''}`;
      card.dataset.index = index;

      const photo = document.createElement('div');
      photo.className = 'photo-wrapper';
      const image = document.createElement('img');
      image.alt = '证件照';
      image.addEventListener('error', () => {
        image.style.display = 'none';
        placeholder.style.display = 'flex';
      });
      const placeholder = document.createElement('div');
      placeholder.className = 'photo-placeholder';
      placeholder.style.display = item.avatar ? 'none' : 'flex';
      placeholder.textContent = '证件照';
      photo.append(image, placeholder);
      if (item.avatar) image.src = item.avatar;
      else image.style.display = 'none';

      const name = document.createElement('div');
      name.className = 'name';
      name.textContent = `${item.department ?? ''} · ${item.member?.fullName ?? ''}`;
      const divider = document.createElement('div');
      divider.className = 'divider';
      const bio = document.createElement('div');
      bio.className = 'bio';
      bio.textContent = item.description ?? '';
      card.append(photo, name, divider, bio);
      cards.appendChild(card);

      const dot = document.createElement('span');
      dot.className = `dot${index === activeIndex ? ' active' : ''}`;
      indicators.appendChild(dot);
    });
    track.replaceChildren(cards);
    dots.replaceChildren(indicators);
    return activeIndex;
  }

  window.DashboardCommon = { createRefresh, renderTicker, renderRecognition };
})();
