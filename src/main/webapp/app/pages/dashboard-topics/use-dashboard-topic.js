import { onBeforeUnmount, onMounted, ref, watch } from 'vue';

export function useDashboardTopic(endpoint, refreshInterval, onData) {
  const error = ref('');
  let request;
  let timer;
  let mounted = false;

  async function refresh() {
    if (request) return;
    const activeRequest = new AbortController();
    request = activeRequest;
    const name = endpoint();
    try {
      const response = await fetch(`/api/dashboard/${name}`, {
        headers: { 'Content-Type': 'application/json' },
        signal: activeRequest.signal,
      });
      if (!response.ok) throw new Error(`HTTP ${response.status}`);
      const data = await response.json();
      activeRequest.signal.throwIfAborted();
      onData(data);
      error.value = '';
    } catch (cause) {
      if (!activeRequest.signal.aborted) {
        console.error(`${name} API request failed:`, cause);
        error.value = '数据更新失败';
      }
    } finally {
      if (request === activeRequest) request = undefined;
    }
  }

  function restart() {
    request?.abort();
    request = undefined;
    clearInterval(timer);
    error.value = '';
    void refresh();
    timer = setInterval(refresh, refreshInterval());
  }

  watch([endpoint, refreshInterval], () => {
    if (mounted) restart();
  });
  onMounted(() => {
    mounted = true;
    restart();
  });
  onBeforeUnmount(() => {
    mounted = false;
    request?.abort();
    clearInterval(timer);
  });
  return { error };
}
