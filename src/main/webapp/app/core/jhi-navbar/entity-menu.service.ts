import axios from 'axios';

import type { EntityMenuConfiguration, EntityMenuGroup, EntityMenuItem, EntityMenuSubgroup } from './entity-menu-data';

const configApi = 'api/entity-menu/config';
const adminApi = 'api/admin/entity-menu';

export default class EntityMenuService {
  getVisibleConfiguration(): Promise<EntityMenuConfiguration> {
    return axios.get<EntityMenuConfiguration>(configApi).then(response => response.data);
  }

  getAdminConfiguration(): Promise<EntityMenuConfiguration> {
    return axios.get<EntityMenuConfiguration>(`${adminApi}/config`).then(response => response.data);
  }

  saveGroup(group: EntityMenuGroup): Promise<EntityMenuGroup> {
    return group.id
      ? axios.put(`${adminApi}/groups/${group.id}`, group).then(response => response.data)
      : axios.post(`${adminApi}/groups`, group).then(response => response.data);
  }

  deleteGroup(id: number): Promise<void> {
    return axios.delete(`${adminApi}/groups/${id}`).then(() => undefined);
  }

  saveSubgroup(subgroup: EntityMenuSubgroup): Promise<EntityMenuSubgroup> {
    return subgroup.id
      ? axios.put(`${adminApi}/subgroups/${subgroup.id}`, subgroup).then(response => response.data)
      : axios.post(`${adminApi}/subgroups`, subgroup).then(response => response.data);
  }

  deleteSubgroup(id: number): Promise<void> {
    return axios.delete(`${adminApi}/subgroups/${id}`).then(() => undefined);
  }

  saveEntry(entry: EntityMenuItem): Promise<EntityMenuItem> {
    return entry.id
      ? axios.put(`${adminApi}/entries/${entry.id}`, entry).then(response => response.data)
      : axios.post(`${adminApi}/entries`, entry).then(response => response.data);
  }

  deleteEntry(id: number): Promise<void> {
    return axios.delete(`${adminApi}/entries/${id}`).then(() => undefined);
  }
}
