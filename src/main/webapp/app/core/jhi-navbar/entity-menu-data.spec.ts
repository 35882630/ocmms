import { describe, expect, it } from 'vitest';

import { filterEntityMenuConfiguration, flattenEntityMenuEntries, type EntityMenuConfiguration } from './entity-menu-data';

describe('filterEntityMenuConfiguration', () => {
  const configuration: EntityMenuConfiguration = {
    groups: [
      { id: 1, code: 'assets', labelKey: 'groups.assets', authorities: 'ROLE_USER,ROLE_ADMIN', displayOrder: 0, active: true },
      { id: 2, code: 'hidden', labelKey: 'groups.hidden', authorities: 'ROLE_ADMIN', displayOrder: 1, active: true },
    ],
    subgroups: [
      {
        id: 10,
        code: 'records',
        groupId: 1,
        groupCode: 'assets',
        labelKey: 'subgroups.records',
        authorities: '',
        displayOrder: 0,
        active: true,
      },
      {
        id: 20,
        code: 'restricted',
        groupId: 1,
        groupCode: 'assets',
        labelKey: 'subgroups.restricted',
        authorities: 'ROLE_ADMIN',
        displayOrder: 1,
        active: true,
      },
      {
        id: 30,
        code: 'hidden',
        groupId: 2,
        groupCode: 'hidden',
        labelKey: 'subgroups.hidden',
        authorities: '',
        displayOrder: 0,
        active: true,
      },
    ],
    entries: [
      {
        id: 100,
        path: '/asset-status',
        labelKey: 'entities.assetStatus',
        subgroupId: 10,
        subgroupCode: 'records',
        groupCode: 'assets',
        authorities: 'ROLE_USER',
        displayOrder: 0,
        newWindow: false,
        active: true,
      },
      {
        id: 101,
        path: '/home.html',
        labelKey: 'entities.digitalDashboard',
        subgroupId: 10,
        subgroupCode: 'records',
        groupCode: 'assets',
        authorities: '',
        displayOrder: 1,
        newWindow: true,
        active: true,
      },
      {
        id: 102,
        path: '/restricted',
        labelKey: 'entities.restricted',
        subgroupId: 20,
        subgroupCode: 'restricted',
        groupCode: 'assets',
        authorities: '',
        displayOrder: 0,
        newWindow: false,
        active: true,
      },
      {
        id: 103,
        path: '/disabled',
        labelKey: 'entities.disabled',
        subgroupId: 10,
        subgroupCode: 'records',
        groupCode: 'assets',
        authorities: '',
        displayOrder: 2,
        newWindow: false,
        active: false,
      },
    ],
  };

  it('requires each hierarchy level to pass and accepts any matching authority on that level', () => {
    const visible = filterEntityMenuConfiguration(configuration, ['ROLE_USER']);

    expect(visible.groups.map(group => group.code)).toEqual(['assets']);
    expect(visible.subgroups.map(subgroup => subgroup.code)).toEqual(['records']);
    expect(flattenEntityMenuEntries(visible).map(entry => entry.path)).toEqual(['/asset-status', '/home.html']);
  });

  it('hides groups and subgroups without any visible entries', () => {
    const visible = filterEntityMenuConfiguration(configuration, ['ROLE_ADMIN']);

    expect(visible.groups.map(group => group.code)).toEqual(['assets']);
    expect(visible.subgroups.map(subgroup => subgroup.code)).toEqual(['records', 'restricted']);
    expect(flattenEntityMenuEntries(visible).map(entry => entry.path)).toEqual(['/home.html', '/restricted']);
  });
});
