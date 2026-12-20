import { type Ref, onBeforeUnmount } from 'vue';

type EntityTableFilters = Record<string, string>;

const filtersByPath = new Map<string, EntityTableFilters>();
const handlersByPath = new Map<string, () => void>();

const normalizePath = (path: string) => path.replace(/\/+$/, '') || '/';

export const getEntityTableFilters = (path = window.location.pathname): EntityTableFilters => filtersByPath.get(normalizePath(path)) ?? {};

export const getCurrentEntityTableFilterParams = (): EntityTableFilters => getEntityTableFilters();

export const hasEntityTableFilterHandler = (path = window.location.pathname): boolean => handlersByPath.has(normalizePath(path));

export const registerEntityTableFilterHandler = (page: Ref<number>, retrieve: () => unknown): void => {
  const path = normalizePath(window.location.pathname);
  handlersByPath.set(path, () => {
    if (page.value === 1) {
      void retrieve();
    } else {
      page.value = 1;
    }
  });

  onBeforeUnmount(() => {
    handlersByPath.delete(path);
  });
};

export const applyEntityTableFilters = (filters: EntityTableFilters, path = window.location.pathname): void => {
  const normalizedPath = normalizePath(path);
  filtersByPath.set(normalizedPath, filters);
  handlersByPath.get(normalizedPath)?.();
};
