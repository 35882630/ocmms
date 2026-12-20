import { describe, expect, it } from 'vitest';

import { createRouter } from './index';

describe('router compatibility routes', () => {
  it('redirects the legacy home page to the application home route', async () => {
    const router = createRouter();
    await router.push('/home.html');

    expect(router.currentRoute.value.name).toBe('Home');
    expect(router.currentRoute.value.path).toBe('/');
  });

  it('exposes the converted pages as fullscreen routes', () => {
    const router = createRouter();
    for (const [path, name] of [
      ['/dashboard-carousel', 'DashboardCarousel'],
      ['/home-display', 'HomeDisplay'],
      ['/ehss-dashboard', 'EhssDashboard'],
      ['/attendance-events', 'AttendanceEvents'],
      ['/ehss.html', 'EhssDashboard'],
      ['/acsevent.html', 'AttendanceEvents'],
    ]) {
      const route = router.resolve(path);
      expect(route.name).toBe(name);
      expect(route.meta.fullscreen).toBe(true);
    }
    expect(router.resolve('/dashboard-carousel').meta.hideRibbon).toBe(true);
  });

  it('exposes material stock management to authenticated users', () => {
    const route = createRouter().resolve('/material-stock');
    expect(route.name).toBe('MaterialStock');
    expect(route.meta.authorities).toContain('ROLE_USER');
  });
});
