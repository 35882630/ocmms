<template>
  <div class="home-public">
    <section class="home-public__intro" aria-labelledby="home-title">
      <div class="home-public__copy">
        <p class="home-public__eyebrow">{{ t$('home.public.eyebrow') }}</p>
        <h1 id="home-title">{{ t$('home.public.title') }}</h1>
        <p class="home-public__description">{{ t$('home.public.description') }}</p>
        <div class="home-public__actions">
          <button type="button" class="btn btn-primary" @click="showLogin">{{ t$('home.public.login') }}</button>
          <router-link to="/register" class="btn btn-outline-secondary">{{ t$('home.public.register') }}</router-link>
        </div>
      </div>

      <section class="home-public__capabilities" :aria-label="t$('home.public.capabilitiesTitle')">
        <h2>{{ t$('home.public.capabilitiesTitle') }}</h2>
        <ul>
          <li>{{ t$('home.public.capabilities.assets') }}</li>
          <li>{{ t$('home.public.capabilities.inspection') }}</li>
          <li>{{ t$('home.public.capabilities.workOrders') }}</li>
          <li>{{ t$('home.public.capabilities.permits') }}</li>
        </ul>
      </section>
    </section>

    <section class="home-public__updates" aria-labelledby="home-updates-title">
      <div class="home-public__section-heading">
        <h2 id="home-updates-title">{{ t$('home.public.updates.title') }}</h2>
      </div>

      <p v-if="isLoading" class="home-public__state" role="status">
        <span class="spinner-border spinner-border-sm" aria-hidden="true"></span>
        {{ t$('home.public.updates.loading') }}
      </p>
      <div v-else-if="loadError" class="alert alert-warning" role="alert">
        <span>{{ t$('home.public.updates.error') }}</span>
        <button type="button" class="btn btn-sm btn-outline-secondary ms-3" @click="loadNotices">
          {{ t$('home.public.updates.retry') }}
        </button>
      </div>
      <p v-else-if="notices.length === 0" class="home-public__state">{{ t$('home.public.updates.empty') }}</p>
      <ul v-else class="home-public__notice-list">
        <li v-for="notice in notices" :key="notice.id">
          <span class="badge" :class="notice.messageType === 'ALARM' ? 'text-bg-danger' : 'text-bg-secondary'">
            {{ t$(`home.noticeType.${notice.messageType}`) }}
          </span>
          <p>{{ notice.message }}</p>
          <time v-if="notice.createdDate" :datetime="new Date(notice.createdDate).toISOString()">
            {{ formatDateShort(notice.createdDate) }}
          </time>
        </li>
      </ul>
    </section>
  </div>
</template>

<script lang="ts" src="./home-public.component.ts"></script>

<style scoped lang="scss">
.home-public {
  display: grid;
  gap: 3rem;
}

.home-public__intro {
  display: grid;
  grid-template-columns: minmax(0, 1.4fr) minmax(16rem, 0.8fr);
  gap: 3rem;
  align-items: center;
  padding-block: 1.5rem 2rem;
}

.home-public__copy {
  max-width: 48rem;
}

.home-public__eyebrow {
  margin-bottom: 0.75rem;
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
  font-weight: 600;
  letter-spacing: 0.04em;
}

.home-public h1 {
  margin-bottom: 1rem;
  font-size: clamp(2rem, 4vw, 3.25rem);
  font-weight: 500;
  line-height: 1.15;
  text-wrap: balance;
}

.home-public__description {
  max-width: 58ch;
  margin-bottom: 1.5rem;
  color: var(--bs-secondary-color);
  font-size: 1.125rem;
  line-height: 1.6;
}

.home-public__actions {
  display: flex;
  flex-wrap: wrap;
  gap: 0.75rem;
}

.home-public__actions .btn {
  min-height: 2.75rem;
  padding-inline: 1.25rem;
}

.home-public__capabilities {
  padding-inline-start: 1.5rem;
  border-inline-start: 1px solid var(--bs-border-color);
}

.home-public__capabilities h2,
.home-public__updates h2 {
  margin-bottom: 1rem;
  font-size: 1.125rem;
  font-weight: 600;
}

.home-public__capabilities ul {
  display: grid;
  gap: 0.75rem;
  margin: 0;
  padding: 0;
  list-style: none;
}

.home-public__capabilities li {
  line-height: 1.5;
}

.home-public__updates {
  padding-top: 1.5rem;
  border-top: 1px solid var(--bs-border-color);
}

.home-public__state {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  min-height: 3rem;
  margin: 0;
  color: var(--bs-secondary-color);
}

.home-public__notice-list {
  margin: 0;
  padding: 0;
  list-style: none;
}

.home-public__notice-list li {
  display: grid;
  grid-template-columns: auto minmax(0, 1fr) auto;
  gap: 1rem;
  align-items: start;
  padding-block: 1rem;
  border-bottom: 1px solid var(--bs-border-color);
}

.home-public__notice-list li:first-child {
  padding-top: 0.25rem;
}

.home-public__notice-list p {
  min-width: 0;
  margin: 0;
  overflow-wrap: anywhere;
}

.home-public__notice-list time {
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
  white-space: nowrap;
}

@media (max-width: 767.98px) {
  .home-public {
    gap: 2rem;
  }

  .home-public__intro {
    grid-template-columns: minmax(0, 1fr);
    gap: 2rem;
    padding-block: 1rem;
  }

  .home-public__capabilities {
    padding-inline-start: 1rem;
  }

  .home-public__notice-list li {
    grid-template-columns: auto minmax(0, 1fr);
    gap: 0.75rem;
  }

  .home-public__notice-list time {
    grid-column: 2;
  }
}
</style>
