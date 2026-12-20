package com.ocmms.cmms.service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public record EntityMenuConfigurationDTO(List<Group> groups, List<Subgroup> subgroups, List<Entry> entries) {
    public record Group(
        Long id,
        @NotBlank @Size(max = 50) String code,
        @NotBlank @Size(max = 200) String labelKey,
        @Size(max = 2000) String authorities,
        @Min(0) int displayOrder,
        boolean active
    ) {}

    public record Subgroup(
        Long id,
        @NotBlank @Size(max = 50) String code,
        @NotNull Long groupId,
        String groupCode,
        @NotBlank @Size(max = 200) String labelKey,
        @Size(max = 2000) String authorities,
        @Min(0) int displayOrder,
        boolean active
    ) {}

    public record Entry(
        Long id,
        @NotBlank @Size(max = 256) String path,
        @NotBlank @Size(max = 200) String labelKey,
        @NotNull Long subgroupId,
        String subgroupCode,
        String groupCode,
        @Size(max = 2000) String authorities,
        @Min(0) int displayOrder,
        boolean newWindow,
        boolean active
    ) {}
}
