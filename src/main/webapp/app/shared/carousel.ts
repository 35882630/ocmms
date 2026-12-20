export const MAX_CAROUSEL_INTERVAL_SECONDS = 2147483;
export const MAX_CAROUSEL_ITEMS = 50;

export interface DashboardCarouselItem {
  route: string;
  intervalSeconds: number;
}

export interface DashboardCarousel {
  items: DashboardCarouselItem[];
}

export const DEFAULT_CAROUSEL_SETTINGS: DashboardCarousel = {
  items: [
    { route: '/plant-dashboard', intervalSeconds: 25 },
    { route: '/home-display', intervalSeconds: 15 },
    { route: '/ehss-dashboard', intervalSeconds: 15 },
  ],
};

export function isCarouselRoute(route: unknown): route is string {
  if (
    typeof route !== 'string' ||
    route.length > 1024 ||
    !route.startsWith('/') ||
    route.startsWith('//') ||
    /[\\\s<>"{}|^`]/.test(route) ||
    /%(?![\da-f]{2})/i.test(route)
  ) {
    return false;
  }
  try {
    const url = new URL(route, window.location.origin);
    const path = decodeURIComponent(url.pathname);
    return (
      url.origin === window.location.origin &&
      !path.startsWith('//') &&
      !path.includes('\\') &&
      !Array.from(path).some(character => character.charCodeAt(0) < 32 || character.charCodeAt(0) === 127) &&
      path.replace(/\/+$/, '') !== '/dashboard-carousel'
    );
  } catch {
    return false;
  }
}

export function isDashboardCarousel(value: unknown): value is DashboardCarousel {
  if (!value || typeof value !== 'object' || !('items' in value) || !Array.isArray(value.items)) return false;
  return (
    value.items.length > 0 &&
    value.items.length <= MAX_CAROUSEL_ITEMS &&
    value.items.every(item => {
      if (!item || typeof item !== 'object' || !isCarouselRoute(item.route)) return false;
      const seconds = item.intervalSeconds;
      return typeof seconds === 'number' && Number.isInteger(seconds) && seconds >= 1 && seconds <= MAX_CAROUSEL_INTERVAL_SECONDS;
    })
  );
}
