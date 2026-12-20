<template>
  <BApp>
    <div id="app" class="app-shell">
      <div v-if="!route.meta.fullscreen" id="app-header">
        <jhi-navbar></jhi-navbar>
      </div>
      <div :class="{ 'container-fluid': !route.meta.fullscreen }">
        <div v-if="route.meta.fullscreen">
          <router-view></router-view>
        </div>
        <div v-else class="card jh-card">
          <router-view></router-view>
        </div>
        <b-modal id="login-page" focus="username" v-model="loginModalOpen" :no-footer="true" lazy>
          <template #title>
            <span data-cy="loginTitle" id="login-title">{{ t$('login.title') }}</span>
          </template>
          <login-form v-if="loginModalOpen"></login-form>
        </b-modal>
        <jhi-footer v-if="!route.meta.fullscreen"></jhi-footer>
      </div>
    </div>
  </BApp>
</template>

<script lang="ts" src="./app.component.ts"></script>
