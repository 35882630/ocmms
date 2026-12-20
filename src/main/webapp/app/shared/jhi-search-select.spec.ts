import axios from 'axios';
import { afterEach, describe, expect, it, vi } from 'vitest';
import { flushPromises, mount } from '@vue/test-utils';
import { defineComponent, h, ref } from 'vue';

import JhiSearchSelect from './jhi-search-select.vue';

const mountSelect = (options: Array<{ value: unknown; label: string }>, props: Record<string, unknown> = {}) =>
  mount(JhiSearchSelect, {
    attachTo: document.body,
    props,
    slots: {
      default: () => options.map(option => h('option', { value: option.value }, option.label)),
    },
  });

describe('JhiSearchSelect', () => {
  afterEach(() => {
    document.body.innerHTML = '';
    vi.restoreAllMocks();
    vi.useRealTimers();
  });

  it('filters local options without regard to case and selects with the keyboard', async () => {
    const guardHouse = { id: 1, name: 'MAIN GUARD HOUSE' };
    const otherOption = { id: 2, name: 'WAREHOUSE' };
    const wrapper = mountSelect(
      [
        { value: null, label: '' },
        { value: guardHouse, label: 'MAIN GUARD HOUSE' },
        { value: otherOption, label: 'WAREHOUSE' },
      ],
      { id: 'asset-owner' },
    );

    const input = wrapper.get('input[role="combobox"]');
    await input.trigger('focus');
    await input.setValue('guard house');

    const options = wrapper.findAll('[role="option"]');
    expect(options).toHaveLength(1);
    expect(options[0].text()).toBe('MAIN GUARD HOUSE');

    await input.trigger('keydown', { key: 'ArrowDown' });
    expect(options[0].attributes('id')).toBe(input.attributes('aria-activedescendant'));
    await input.trigger('keydown', { key: 'Enter' });

    expect(wrapper.emitted('update:modelValue')?.[0]).toEqual([guardHouse]);
    wrapper.unmount();
  });

  it('shows selected multi-value items as removable chips without highlighting them in the list', async () => {
    const selected = { id: 1, name: 'Pump A' };
    const other = { id: 2, name: 'Pump B' };
    const wrapper = mountSelect(
      [
        { value: selected, label: 'Pump A' },
        { value: other, label: 'Pump B' },
      ],
      { multiple: true, modelValue: [{ id: 1, name: 'Pump A' }] },
    );

    expect(wrapper.findAll('.jhi-search-select__tag-label').map(tag => tag.text())).toEqual(['Pump A']);
    await wrapper.get('input[role="combobox"]').trigger('focus');

    const selectedOption = wrapper.get('[role="option"][aria-selected="true"]');
    expect(selectedOption.text()).toBe('Pump A');
    expect(selectedOption.classes()).not.toContain('is-active');
    expect(selectedOption.classes()).not.toContain('is-selected');

    await wrapper.get('.jhi-search-select__remove').trigger('click');
    expect(wrapper.emitted('update:modelValue')?.[0]).toEqual([[]]);
    wrapper.unmount();
  });

  it('associates the combobox with its visible field label', async () => {
    const option = { id: 1, name: 'Owner' };
    const FormField = defineComponent({
      components: { JhiSearchSelect },
      setup() {
        return { selected: ref(null), option };
      },
      template: `
        <div class="mb-3">
          <label for="old-owner-id">Owner</label>
          <JhiSearchSelect id="owner-input" v-model="selected">
            <option :value="option">Owner</option>
          </JhiSearchSelect>
        </div>
      `,
    });
    const wrapper = mount(FormField, { attachTo: document.body });

    await flushPromises();

    expect(wrapper.get('label').attributes('for')).toBe('owner-input');
    expect(wrapper.get(`#${wrapper.get('input').attributes('aria-controls')}`).exists()).toBe(true);
    wrapper.unmount();
  });

  it('debounces Criteria queries and exposes a retry when the API fails', async () => {
    vi.useFakeTimers();
    const get = vi
      .spyOn(axios, 'get')
      .mockRejectedValueOnce(new Error('request failed'))
      .mockResolvedValueOnce({
        data: [{ id: 7, description: 'Main guard house' }],
        headers: { 'x-total-count': '1' },
      } as never);
    const wrapper = mountSelect([{ value: { id: 1, description: 'Local option' }, label: 'Local option' }], {
      searchUrl: 'api/equipment',
      searchFields: 'description',
      labelFields: 'description',
    });

    const input = wrapper.get('input[role="combobox"]');
    await input.trigger('focus');
    await input.setValue('GUARD');
    await vi.advanceTimersByTimeAsync(250);
    await flushPromises();

    expect(get).toHaveBeenCalledTimes(1);
    expect(get).toHaveBeenCalledWith(
      'api/equipment',
      expect.objectContaining({
        params: expect.objectContaining({
          page: 0,
          size: 50,
          sort: 'id,asc',
          'description.contains': 'GUARD',
        }),
      }),
    );
    expect(wrapper.get('[role="alert"]').exists()).toBe(true);

    await wrapper.get('.btn-link').trigger('click');
    await flushPromises();
    expect(wrapper.find('[role="alert"]').exists()).toBe(false);
    expect(wrapper.get('[role="option"]').text()).toBe('Main guard house');
    wrapper.unmount();
  });

  it('loads every user page before filtering the list locally', async () => {
    vi.useFakeTimers();
    const firstPage = Array.from({ length: 100 }, (_, index) => ({
      id: index + 1,
      login: `user-${index + 1}`,
      email: `user-${index + 1}@example.com`,
    }));
    const lastUsers = Array.from({ length: 51 }, (_, index) => ({
      id: index + 101,
      login: `last-user-${index + 1}`,
      email: `needle-${index + 1}@example.com`,
    }));
    const get = vi.spyOn(axios, 'get').mockImplementation(async (_url, config) => {
      const page = (config?.params as { page: number }).page;
      return (
        page === 0 ? { data: firstPage, headers: { 'x-total-count': '151' } } : { data: lastUsers, headers: { 'x-total-count': '151' } }
      ) as never;
    });
    const wrapper = mountSelect([{ value: firstPage[0], label: firstPage[0].login }], {
      searchUrl: 'api/users',
      searchAll: true,
      searchSort: 'login',
      labelFields: 'login',
      localSearchFields: 'login,firstName,lastName,email',
    });

    const input = wrapper.get('input[role="combobox"]');
    await input.trigger('focus');
    await input.setValue('needle');
    await vi.advanceTimersByTimeAsync(250);
    await flushPromises();

    expect(get).toHaveBeenCalledTimes(2);
    expect(get).toHaveBeenNthCalledWith(1, 'api/users', expect.objectContaining({ params: { page: 0, size: 100, sort: 'login,asc' } }));
    expect(get).toHaveBeenNthCalledWith(2, 'api/users', expect.objectContaining({ params: { page: 1, size: 100, sort: 'login,asc' } }));
    expect(wrapper.findAll('[role="option"]')).toHaveLength(50);
    expect(wrapper.get('[role="option"]').text()).toBe('last-user-1');
    await wrapper.get('.jhi-search-select__load-more').trigger('click');
    expect(wrapper.findAll('[role="option"]')).toHaveLength(51);
    wrapper.unmount();
  });
});
