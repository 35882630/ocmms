<template>
  <main class="home-dashboard" aria-labelledby="dashboard-title">
    <header class="home-dashboard__header">
      <div>
        <h1 id="dashboard-title">{{ t$('home.dashboard.title') }}</h1>
        <p v-if="username">{{ t$('home.dashboard.greeting', { username }) }}</p>
      </div>
      <button
        type="button"
        class="btn btn-outline-secondary"
        :disabled="isLoading || lotoLoading || !!submittingLotoId"
        @click="loadDashboard"
      >
        {{ t$('home.dashboard.refresh') }}
      </button>
    </header>

    <div v-if="isLoading" class="home-dashboard__state" role="status">
      <span class="spinner-border spinner-border-sm" aria-hidden="true"></span>
      {{ t$('home.dashboard.loading') }}
    </div>
    <div v-else-if="loadError" class="alert alert-warning" role="alert">
      <span>{{ t$('home.dashboard.error') }}</span>
      <button type="button" class="btn btn-sm btn-outline-secondary ms-3" @click="loadDashboard">
        {{ t$('home.dashboard.retry') }}
      </button>
    </div>
    <div v-else class="home-dashboard__grid">
      <section class="home-dashboard__section home-dashboard__tasks" aria-labelledby="tasks-title">
        <div class="home-dashboard__section-heading">
          <h2 id="tasks-title">{{ t$('home.dashboard.tasks.title') }}</h2>
          <router-link :to="{ name: 'WorkTask' }">{{ t$('home.dashboard.tasks.viewAll') }}</router-link>
        </div>
        <ul v-if="dashboard.tasks.length" class="home-dashboard__list">
          <li v-for="task in dashboard.tasks" :key="task.id">
            <router-link :to="{ name: 'WorkTaskView', params: { workTaskId: task.id } }" class="home-dashboard__item">
              <span class="home-dashboard__item-title">
                {{ task.description || task.taskNumber || t$('home.dashboard.tasks.untitled') }}
              </span>
              <span v-if="task.taskNumber" class="home-dashboard__item-meta">{{ task.taskNumber }}</span>
              <time v-if="task.plannedCompletionDate" class="home-dashboard__item-meta">
                {{ t$('home.dashboard.tasks.due') }} {{ formatDateShort(task.plannedCompletionDate) }}
              </time>
            </router-link>
          </li>
        </ul>
        <p v-else class="home-dashboard__empty">{{ t$('home.dashboard.tasks.empty') }}</p>
      </section>

      <section class="home-dashboard__section home-dashboard__notices" aria-labelledby="notices-title">
        <div class="home-dashboard__section-heading">
          <h2 id="notices-title">{{ t$('home.dashboard.notices.title') }}</h2>
          <router-link :to="{ name: 'ShortMessage' }">{{ t$('home.dashboard.notices.viewAll') }}</router-link>
        </div>
        <ul v-if="dashboard.notices.length" class="home-dashboard__list">
          <li v-for="notice in dashboard.notices" :key="notice.id">
            <div class="home-dashboard__notice">
              <span class="badge" :class="notice.messageType === 'ALARM' ? 'text-bg-danger' : 'text-bg-secondary'">
                {{ t$(`home.noticeType.${notice.messageType}`) }}
              </span>
              <p>{{ notice.message }}</p>
              <time v-if="notice.createdDate" class="home-dashboard__item-meta">{{ formatDateShort(notice.createdDate) }}</time>
            </div>
          </li>
        </ul>
        <p v-else class="home-dashboard__empty">{{ t$('home.dashboard.notices.empty') }}</p>
      </section>

      <section class="home-dashboard__section home-dashboard__approvals" aria-labelledby="approvals-title">
        <div class="home-dashboard__section-heading">
          <h2 id="approvals-title">{{ t$('home.dashboard.approvals.title') }}</h2>
          <router-link :to="{ name: 'WorkPermitApproval' }">{{ t$('home.dashboard.approvals.viewAll') }}</router-link>
        </div>
        <ul v-if="dashboard.approvals.length" class="home-dashboard__list">
          <li v-for="approval in dashboard.approvals" :key="approval.id">
            <router-link
              :to="{ name: 'WorkPermitApprovalView', params: { workPermitApprovalId: approval.id } }"
              class="home-dashboard__item"
            >
              <span class="home-dashboard__item-title">{{ approval.permitTitle || approval.permitNumber }}</span>
              <span class="home-dashboard__item-meta">{{ approval.permitNumber }}</span>
              <time class="home-dashboard__item-meta">{{ formatDateShort(approval.assignedAt) }}</time>
            </router-link>
          </li>
        </ul>
        <p v-else class="home-dashboard__empty">{{ t$('home.dashboard.approvals.empty') }}</p>
      </section>

      <section class="home-dashboard__section home-dashboard__loto" aria-labelledby="loto-title">
        <div class="home-dashboard__section-heading">
          <h2 id="loto-title">{{ t$('home.dashboard.loto.title') }}</h2>
        </div>
        <p v-if="lotoSubmitted" class="alert alert-success" role="status">{{ t$('home.dashboard.loto.submitted') }}</p>
        <p v-if="lotoLoading" class="home-dashboard__state" role="status">{{ t$('home.dashboard.loading') }}</p>
        <div v-else-if="lotoError" class="alert alert-warning" role="alert">
          {{ t$('home.dashboard.loto.error') }}
          <button type="button" class="btn btn-sm btn-outline-secondary ms-3" @click="loadLotoTasks">
            {{ t$('home.dashboard.retry') }}
          </button>
        </div>
        <ul v-else-if="lotoTasks.length" class="home-dashboard__list">
          <li v-for="task in lotoTasks" :key="task.id">
            <router-link
              :to="{ name: 'LotoLabelInformationView', params: { lotoLabelInformationId: task.labelId } }"
              class="home-dashboard__item"
            >
              <span class="home-dashboard__item-title">{{ task.labelTag || `${t$('home.dashboard.loto.label')} #${task.labelId}` }}</span>
              <span class="home-dashboard__item-meta">{{ task.name }}</span>
              <time v-if="task.createTime" class="home-dashboard__item-meta">{{ formatDateShort(task.createTime) }}</time>
            </router-link>
            <div v-if="task.hazardousPointIds.length" class="home-dashboard__points">
              {{ t$('home.dashboard.loto.hazardousPoints') }}:
              <router-link
                v-for="pointId in task.hazardousPointIds"
                :key="pointId"
                :to="{ name: 'LotoHazardousPointView', params: { lotoHazardousPointId: pointId } }"
                >#{{ pointId }}</router-link
              >
            </div>
            <form class="home-dashboard__loto-form" @submit.prevent="submitLotoTask(task)">
              <div>
                <label class="form-label" :for="`loto-comment-${task.id}`">{{ t$('home.dashboard.loto.comment') }}</label>
                <textarea
                  :id="`loto-comment-${task.id}`"
                  v-model="lotoForms[task.id].comment"
                  class="form-control"
                  rows="2"
                  :disabled="!!submittingLotoId"
                ></textarea>
              </div>
              <div>
                <label class="form-label" :for="`loto-action-${task.id}`">{{ t$('home.dashboard.loto.action') }}</label>
                <select
                  :id="`loto-action-${task.id}`"
                  v-model="lotoForms[task.id].approvalAction"
                  class="form-select"
                  required
                  :disabled="!!submittingLotoId"
                >
                  <option value="" disabled>{{ t$('home.dashboard.loto.selectAction') }}</option>
                  <option value="APPROVE">{{ t$('home.dashboard.loto.approve') }}</option>
                  <option value="REJECT" :disabled="task.taskDefinitionKey === 'devSubmit'">{{ t$('home.dashboard.loto.reject') }}</option>
                </select>
                <small v-if="task.taskDefinitionKey === 'devSubmit'" class="text-body-secondary">
                  {{ t$('home.dashboard.loto.submitOnly') }}
                </small>
              </div>
              <p v-if="lotoSubmitErrorId === task.id" class="alert alert-warning mb-0" role="alert">
                {{ t$('home.dashboard.loto.submitError') }}
              </p>
              <button type="submit" class="btn btn-primary" :disabled="!!submittingLotoId || !lotoForms[task.id].approvalAction">
                {{ t$(submittingLotoId === task.id ? 'home.dashboard.loto.submitting' : 'home.dashboard.loto.submit') }}
              </button>
            </form>
          </li>
        </ul>
        <p v-else class="home-dashboard__empty">{{ t$('home.dashboard.loto.empty') }}</p>
      </section>
    </div>
  </main>
</template>

<script lang="ts" src="./home-authenticated.component.ts"></script>

<style scoped lang="scss">
.home-dashboard {
  display: grid;
  gap: 2rem;
}

.home-dashboard__header,
.home-dashboard__section-heading {
  display: flex;
  flex-wrap: wrap;
  align-items: center;
  justify-content: space-between;
  gap: 1rem;
}

.home-dashboard__header h1 {
  margin: 0;
  font-size: 1.75rem;
  font-weight: 600;
}

.home-dashboard__header p {
  margin: 0.5rem 0 0;
  color: var(--bs-secondary-color);
}

.home-dashboard__header .btn {
  min-height: 2.75rem;
}

.home-dashboard__grid {
  display: grid;
  grid-template-columns: minmax(0, 1.2fr) minmax(18rem, 0.8fr);
  grid-template-areas:
    'tasks notices'
    'tasks approvals'
    'loto loto';
  gap: 2.5rem;
}

.home-dashboard__tasks {
  grid-area: tasks;
}

.home-dashboard__notices {
  grid-area: notices;
}

.home-dashboard__approvals {
  grid-area: approvals;
}

.home-dashboard__loto {
  grid-area: loto;
}

.home-dashboard__points {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  padding: 0 0.25rem 0.9rem;
}

.home-dashboard__loto-form {
  display: grid;
  gap: 0.75rem;
  padding: 0 0.25rem 1rem;
}

.home-dashboard__loto-form button {
  justify-self: start;
}

.home-dashboard__section {
  min-width: 0;
}

.home-dashboard__section h2 {
  margin: 0;
  font-size: 1.125rem;
  font-weight: 600;
}

.home-dashboard__section-heading {
  margin-bottom: 0.75rem;
  padding-bottom: 0.75rem;
  border-bottom: 1px solid var(--bs-border-color);
}

.home-dashboard__section-heading a {
  font-size: 0.875rem;
  text-underline-offset: 0.15em;
}

.home-dashboard__list {
  margin: 0;
  padding: 0;
  list-style: none;
}

.home-dashboard__list > li {
  border-bottom: 1px solid var(--bs-border-color);
}

.home-dashboard__item {
  display: grid;
  gap: 0.4rem;
  padding: 0.9rem 0.25rem;
  color: var(--bs-body-color);
  text-decoration: none;
}

.home-dashboard__item:hover {
  color: var(--bs-link-color);
}

.home-dashboard__item:focus-visible,
.home-dashboard__section-heading a:focus-visible,
.home-dashboard__header button:focus-visible {
  outline: 2px solid var(--bs-primary);
  outline-offset: 2px;
}

.home-dashboard__item-title {
  font-weight: 600;
  overflow-wrap: anywhere;
}

.home-dashboard__item-meta {
  color: var(--bs-secondary-color);
  font-size: 0.875rem;
}

.home-dashboard__notice {
  display: grid;
  grid-template-columns: auto minmax(0, 1fr);
  gap: 0.65rem 0.75rem;
  align-items: start;
  padding: 0.9rem 0.25rem;
}

.home-dashboard__notice p {
  min-width: 0;
  margin: 0;
  overflow-wrap: anywhere;
}

.home-dashboard__notice time {
  grid-column: 2;
}

.home-dashboard__empty,
.home-dashboard__state {
  min-height: 3rem;
  margin: 0;
  color: var(--bs-secondary-color);
}

.home-dashboard__state {
  display: flex;
  align-items: center;
  gap: 0.75rem;
}

@media (max-width: 767.98px) {
  .home-dashboard__grid {
    grid-template-columns: minmax(0, 1fr);
    grid-template-areas:
      'tasks'
      'notices'
      'approvals'
      'loto';
    gap: 2rem;
  }
}
</style>
