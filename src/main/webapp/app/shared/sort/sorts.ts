import { getCurrentEntityTableFilterParams } from '@/shared/entity-table-filters';

export default function buildPaginationQueryOpts(paginationQuery) {
  const criteriaQuery = Object.entries(getCurrentEntityTableFilterParams())
    .map(([paramName, paramValue]) => `${paramName}=${encodeURIComponent(paramValue)}`)
    .join('&');

  if (paginationQuery) {
    const pagination = Object.entries(paginationQuery)
      .map(([paramName, paramValue]) => {
        if (Array.isArray(paramValue)) {
          return paramValue.map(eachValue => `${paramName}=${eachValue}`).join('&');
        }
        return `${paramName}=${paramValue}`;
      })
      .join('&');
    return [criteriaQuery, pagination].filter(Boolean).join('&');
  }
  return criteriaQuery;
}
