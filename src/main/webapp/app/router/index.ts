import { createRouter as createVueRouter, createWebHistory } from 'vue-router';

const Home = () => import('@/core/home/home.vue');
const Error = () => import('@/core/error/error.vue');
const PlantDashboard = () => import('@/pages/plant-dashboard/plant-dashboard.vue');
const HomeDisplay = () => import('@/pages/home-display/home-display.vue');
const EhssDashboard = () => import('@/pages/ehss-dashboard/ehss-dashboard.vue');
const AttendanceEvents = () => import('@/pages/attendance-events/attendance-events.vue');
const DashboardCarousel = () => import('@/pages/dashboard-carousel/carousel.vue');
const VisitorRegistration = () => import('@/pages/visitor-registration/visitor-registration.vue');
import account from '@/router/account';
import admin from '@/router/admin';
import entities from '@/router/entities';
import pages from '@/router/pages';

export const createRouter = () =>
  createVueRouter({
    history: createWebHistory(),
    routes: [
      {
        path: '/',
        name: 'Home',
        component: Home,
      },
      {
        path: '/home.html',
        redirect: { name: 'Home' },
      },
      {
        path: '/dashboard-carousel',
        name: 'DashboardCarousel',
        component: DashboardCarousel,
        meta: { fullscreen: true, hideRibbon: true },
      },
      {
        path: '/plant-dashboard',
        name: 'PlantDashboard',
        component: PlantDashboard,
        meta: { fullscreen: true },
      },
      {
        path: '/home-display',
        name: 'HomeDisplay',
        component: HomeDisplay,
        meta: { fullscreen: true },
      },
      {
        path: '/ehss-dashboard',
        alias: '/ehss.html',
        name: 'EhssDashboard',
        component: EhssDashboard,
        meta: { fullscreen: true },
      },
      {
        path: '/attendance-events',
        alias: '/acsevent.html',
        name: 'AttendanceEvents',
        component: AttendanceEvents,
        meta: { fullscreen: true },
      },
      {
        path: '/visitor-registration',
        name: 'VisitorRegistration',
        component: VisitorRegistration,
      },
      {
        path: '/forbidden',
        name: 'Forbidden',
        component: Error,
        meta: { error403: true },
      },
      {
        path: '/not-found',
        name: 'NotFound',
        component: Error,
        meta: { error404: true },
      },
      ...account,
      ...admin,
      entities,
      ...pages,
    ],
  });

const router = createRouter();

router.beforeResolve(async to => {
  if (!to.matched.length) {
    return { path: '/not-found' };
  }
  return true;
});

export default router;
