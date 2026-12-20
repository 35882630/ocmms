import { describe, expect, it, vi } from 'vitest';
import source from '../../../resources/static/js/dashboard-common.js?raw';

interface DashboardCommon {
  createRefresh(tasks: (() => Promise<void>)[], status: HTMLElement): () => Promise<void>;
  renderTicker(track: HTMLElement, messages: { messageType: string; message: string }[]): void;
  renderRecognition(
    track: HTMLElement,
    dots: HTMLElement,
    items: { avatar?: string; department: string; member: { fullName: string }; description: string }[],
    index: number,
  ): number;
}

const common = new Function('window', 'document', `${source}; return window.DashboardCommon;`)(window, document) as DashboardCommon;

describe('dashboard shared behavior', () => {
  it('updates independent widgets after a failure and skips overlapping refreshes', async () => {
    let finish: () => void = () => {};
    const pending = new Promise<void>(resolve => (finish = resolve));
    const failed = vi.fn(async function failingWidget() {
      throw new Error('offline');
    });
    const healthy = vi.fn(async function healthyWidget() {
      await pending;
    });
    const status = document.createElement('div');
    const log = vi.spyOn(console, 'error').mockImplementation(() => {});
    const refresh = common.createRefresh([failed, healthy], status);

    const first = refresh();
    await refresh();
    finish();
    await first;

    expect(failed).toHaveBeenCalledOnce();
    expect(healthy).toHaveBeenCalledOnce();
    expect(status.textContent).toContain('UPDATE FAILED (1)');
    expect(status.title).toBe(failed.name);
    expect(log).toHaveBeenCalled();
    failed.mockResolvedValue(undefined);
    await refresh();
    expect(status.textContent).toBe('');
    expect(status.title).toBe('');
    log.mockRestore();
  });

  it('renders ticker and recognition content as text and keeps the selected item in range', () => {
    const track = document.createElement('div');
    const dots = document.createElement('div');
    common.renderTicker(track, [{ messageType: 'NOTICE', message: '<img src=x onerror=alert(1)>' }]);
    expect(track.querySelector('img')).toBeNull();
    expect(track.textContent).toBe('<img src=x onerror=alert(1)>');

    const index = common.renderRecognition(
      track,
      dots,
      [{ department: '<b>Ops</b>', member: { fullName: 'Name' }, description: '<script>bad()</script>' }],
      4,
    );
    expect(index).toBe(0);
    expect(track.querySelector('.marquee-item.active')).not.toBeNull();
    expect(track.querySelector('script, b')).toBeNull();
    expect(track.querySelector('.bio')?.textContent).toBe('<script>bad()</script>');
    expect((track.querySelector('.photo-placeholder') as HTMLElement).style.display).toBe('flex');
    expect(dots.querySelector('.dot.active')).not.toBeNull();
  });
});
