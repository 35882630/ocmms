<template>
  <PublicHome v-if="!authenticated" />
  <AuthenticatedHome v-else />
</template>

<script lang="ts" src="./home.component.ts"></script>
