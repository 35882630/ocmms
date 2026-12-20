export interface EntityMenuGroup {
  id: number | null;
  code: string;
  labelKey: string;
  authorities: string;
  displayOrder: number;
  active: boolean;
}

export interface EntityMenuSubgroup {
  id: number | null;
  code: string;
  groupId: number;
  groupCode: string;
  labelKey: string;
  authorities: string;
  displayOrder: number;
  active: boolean;
}

export interface EntityMenuItem {
  id: number | null;
  path: string;
  labelKey: string;
  subgroupId: number;
  subgroupCode: string;
  groupCode: string;
  authorities: string;
  displayOrder: number;
  newWindow: boolean;
  active: boolean;
}

export interface EntityMenuConfiguration {
  groups: EntityMenuGroup[];
  subgroups: EntityMenuSubgroup[];
  entries: EntityMenuItem[];
}

export type EntityMenuEntry = EntityMenuItem;

export function createEmptyEntityMenuConfiguration(): EntityMenuConfiguration {
  return { groups: [], subgroups: [], entries: [] };
}

export function filterEntityMenuConfiguration(
  configuration: EntityMenuConfiguration,
  authorities: readonly string[],
): EntityMenuConfiguration {
  const allowedGroups = configuration.groups.filter(group => group.active && hasRequiredAuthority(group.authorities, authorities));
  const allowedGroupIds = new Set(allowedGroups.map(group => group.id));
  const allowedSubgroups = configuration.subgroups.filter(
    subgroup => subgroup.active && allowedGroupIds.has(subgroup.groupId) && hasRequiredAuthority(subgroup.authorities, authorities),
  );
  const allowedSubgroupIds = new Set(allowedSubgroups.map(subgroup => subgroup.id));
  const visibleEntries = configuration.entries.filter(
    entry => entry.active && allowedSubgroupIds.has(entry.subgroupId) && hasRequiredAuthority(entry.authorities, authorities),
  );
  const subgroupsWithEntries = new Set(visibleEntries.map(entry => entry.subgroupId));
  const visibleSubgroups = allowedSubgroups.filter(subgroup => subgroupsWithEntries.has(subgroup.id));
  const groupsWithEntries = new Set(visibleSubgroups.map(subgroup => subgroup.groupId));

  return {
    groups: allowedGroups.filter(group => groupsWithEntries.has(group.id)),
    subgroups: visibleSubgroups,
    entries: visibleEntries,
  };
}

export function flattenEntityMenuEntries(configuration: EntityMenuConfiguration): EntityMenuEntry[] {
  const groupCodes = new Set(configuration.groups.map(group => group.code));
  const subgroupCodes = new Set(configuration.subgroups.map(subgroup => subgroup.code));
  return configuration.entries.filter(entry => groupCodes.has(entry.groupCode) && subgroupCodes.has(entry.subgroupCode));
}

function hasRequiredAuthority(requiredAuthorities: string, userAuthorities: readonly string[]): boolean {
  if (!requiredAuthorities?.trim()) {
    return true;
  }

  return requiredAuthorities
    .split(/[,\s]+/)
    .filter(Boolean)
    .some(authority => userAuthorities.includes(authority));
}
