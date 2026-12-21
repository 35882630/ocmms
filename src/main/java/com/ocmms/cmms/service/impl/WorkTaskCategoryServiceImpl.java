package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkTaskCategory;
import com.ocmms.cmms.repository.WorkTaskCategoryRepository;
import com.ocmms.cmms.service.WorkTaskCategoryService;
import com.ocmms.cmms.service.dto.WorkTaskCategoryDTO;
import com.ocmms.cmms.service.mapper.WorkTaskCategoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkTaskCategory}.
 */
@Service
@Transactional
public class WorkTaskCategoryServiceImpl implements WorkTaskCategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkTaskCategoryServiceImpl.class);

    private final WorkTaskCategoryRepository workTaskCategoryRepository;

    private final WorkTaskCategoryMapper workTaskCategoryMapper;

    public WorkTaskCategoryServiceImpl(
        WorkTaskCategoryRepository workTaskCategoryRepository,
        WorkTaskCategoryMapper workTaskCategoryMapper
    ) {
        this.workTaskCategoryRepository = workTaskCategoryRepository;
        this.workTaskCategoryMapper = workTaskCategoryMapper;
    }

    @Override
    public WorkTaskCategoryDTO save(WorkTaskCategoryDTO workTaskCategoryDTO) {
        LOG.debug("Request to save WorkTaskCategory : {}", workTaskCategoryDTO);
        WorkTaskCategory workTaskCategory = workTaskCategoryMapper.toEntity(workTaskCategoryDTO);
        workTaskCategory = workTaskCategoryRepository.save(workTaskCategory);
        return workTaskCategoryMapper.toDto(workTaskCategory);
    }

    @Override
    public WorkTaskCategoryDTO update(WorkTaskCategoryDTO workTaskCategoryDTO) {
        LOG.debug("Request to update WorkTaskCategory : {}", workTaskCategoryDTO);
        WorkTaskCategory workTaskCategory = workTaskCategoryMapper.toEntity(workTaskCategoryDTO);
        if (workTaskCategoryDTO.getShowInDropdown() == null) {
            workTaskCategoryRepository
                .findById(workTaskCategoryDTO.getId())
                .ifPresent(existing -> workTaskCategory.setShowInDropdown(existing.getShowInDropdown()));
        }
        workTaskCategory.setIsPersisted();
        WorkTaskCategory savedWorkTaskCategory = workTaskCategoryRepository.save(workTaskCategory);
        return workTaskCategoryMapper.toDto(savedWorkTaskCategory);
    }

    @Override
    public Optional<WorkTaskCategoryDTO> partialUpdate(WorkTaskCategoryDTO workTaskCategoryDTO) {
        LOG.debug("Request to partially update WorkTaskCategory : {}", workTaskCategoryDTO);

        return workTaskCategoryRepository
            .findById(workTaskCategoryDTO.getId())
            .map(existingWorkTaskCategory -> {
                workTaskCategoryMapper.partialUpdate(existingWorkTaskCategory, workTaskCategoryDTO);

                return existingWorkTaskCategory;
            })
            .map(workTaskCategoryRepository::save)
            .map(workTaskCategoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkTaskCategoryDTO> findOne(Long id) {
        LOG.debug("Request to get WorkTaskCategory : {}", id);
        return workTaskCategoryRepository.findById(id).map(workTaskCategoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkTaskCategory : {}", id);
        workTaskCategoryRepository.deleteById(id);
    }
}
