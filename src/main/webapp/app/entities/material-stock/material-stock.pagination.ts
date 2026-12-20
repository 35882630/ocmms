export interface StockPageQuery {
  page: number;
  size: number;
  sort: string[];
}

interface StockPage<T> {
  data: T[];
  headers?: Record<string, unknown>;
}

export const STOCK_REFERENCE_PAGE_SIZE = 100;

const readTotalCount = (headers: StockPage<unknown>['headers']): number | undefined => {
  const key = Object.keys(headers ?? {}).find(header => header.toLowerCase() === 'x-total-count');
  const rawCount = key ? headers?.[key] : undefined;
  if (rawCount == null || rawCount === '') return undefined;
  const count = Number(rawCount);
  if (!Number.isSafeInteger(count) || count < 0) {
    throw new Error('The paginated API returned an invalid x-total-count header.');
  }
  return count;
};

export const retrieveAllStockPages = async <T>(
  retrieve: (query: StockPageQuery) => Promise<StockPage<T>>,
  pageSize = STOCK_REFERENCE_PAGE_SIZE,
): Promise<T[]> => {
  if (!Number.isSafeInteger(pageSize) || pageSize < 1) {
    throw new RangeError('The page size must be a positive safe integer.');
  }

  const results: T[] = [];
  const seenPages = new Set<string>();
  const seenIds = new Set<string | number>();
  let totalCount: number | undefined;

  for (let page = 0; ; page++) {
    const response = await retrieve({ page, size: pageSize, sort: ['id,asc'] });
    if (!Array.isArray(response.data)) {
      throw new Error('The paginated API returned an invalid page.');
    }

    const responseCount = readTotalCount(response.headers);
    if (responseCount == null) {
      throw new Error('The paginated API did not return x-total-count; results cannot be verified as complete.');
    }
    if (totalCount != null && responseCount !== totalCount) {
      throw new Error('The total result count changed while loading pages. Please retry.');
    }
    totalCount = responseCount;

    if (totalCount === 0) {
      if (response.data.length > 0) {
        throw new Error('The paginated API returned results while x-total-count was zero.');
      }
      return results;
    }
    if (response.data.length === 0) {
      throw new Error('The paginated API returned an incomplete result set.');
    }

    const pageSignature = JSON.stringify(response.data);
    if (seenPages.has(pageSignature)) {
      throw new Error('The paginated API repeated a page before all results were loaded.');
    }
    seenPages.add(pageSignature);
    for (const item of response.data) {
      if (item != null && typeof item === 'object' && 'id' in item && item.id != null) {
        if (seenIds.has(item.id as string | number)) {
          throw new Error('The paginated API repeated a record before all results were loaded.');
        }
        seenIds.add(item.id as string | number);
      }
    }
    results.push(...response.data);
    if (results.length > totalCount) {
      throw new Error('The paginated API returned more results than x-total-count.');
    }
    if (results.length === totalCount) return results;
  }
};
