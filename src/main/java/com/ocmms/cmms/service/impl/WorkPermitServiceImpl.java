package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.repository.WorkPermitRepository;
import com.ocmms.cmms.service.WorkPermitService;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import com.ocmms.cmms.service.mapper.WorkPermitMapper;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WorkPermit}.
 */
@Service
@Transactional
public class WorkPermitServiceImpl implements WorkPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(WorkPermitServiceImpl.class);

    private final WorkPermitRepository workPermitRepository;

    private final WorkPermitMapper workPermitMapper;

    public WorkPermitServiceImpl(WorkPermitRepository workPermitRepository, WorkPermitMapper workPermitMapper) {
        this.workPermitRepository = workPermitRepository;
        this.workPermitMapper = workPermitMapper;
    }

    @Override
    public WorkPermitDTO save(WorkPermitDTO workPermitDTO) {
        LOG.debug("Request to save WorkPermit : {}", workPermitDTO);
        WorkPermit workPermit = workPermitMapper.toEntity(workPermitDTO);
        workPermit = workPermitRepository.save(workPermit);
        return workPermitMapper.toDto(workPermit);
    }

    @Override
    public WorkPermitDTO update(WorkPermitDTO workPermitDTO) {
        LOG.debug("Request to update WorkPermit : {}", workPermitDTO);
        WorkPermit workPermit = workPermitMapper.toEntity(workPermitDTO);
        workPermit.setIsPersisted();
        workPermit = workPermitRepository.save(workPermit);
        return workPermitMapper.toDto(workPermit);
    }

    @Override
    public Optional<WorkPermitDTO> partialUpdate(WorkPermitDTO workPermitDTO) {
        LOG.debug("Request to partially update WorkPermit : {}", workPermitDTO);

        return workPermitRepository
            .findById(workPermitDTO.getId())
            .map(existingWorkPermit -> {
                workPermitMapper.partialUpdate(existingWorkPermit, workPermitDTO);

                return existingWorkPermit;
            })
            .map(workPermitRepository::save)
            .map(workPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<WorkPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all WorkPermits");
        return workPermitRepository.findAll(pageable).map(workPermitMapper::toDto);
    }

    public Page<WorkPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return workPermitRepository.findAllWithEagerRelationships(pageable).map(workPermitMapper::toDto);
    }

    /**
     *  Get all the workPermits where HotWorkPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereHotWorkPermitIsNull() {
        LOG.debug("Request to get all workPermits where HotWorkPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getHotWorkPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where ConfinedSpacePermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereConfinedSpacePermitIsNull() {
        LOG.debug("Request to get all workPermits where ConfinedSpacePermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getConfinedSpacePermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where WorkAtHeightPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereWorkAtHeightPermitIsNull() {
        LOG.debug("Request to get all workPermits where WorkAtHeightPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getWorkAtHeightPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where ElectricalWorkPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereElectricalWorkPermitIsNull() {
        LOG.debug("Request to get all workPermits where ElectricalWorkPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getElectricalWorkPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where ExcavationPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereExcavationPermitIsNull() {
        LOG.debug("Request to get all workPermits where ExcavationPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getExcavationPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where LowTemperatureWorkPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereLowTemperatureWorkPermitIsNull() {
        LOG.debug("Request to get all workPermits where LowTemperatureWorkPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getLowTemperatureWorkPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where RadiationWorkPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereRadiationWorkPermitIsNull() {
        LOG.debug("Request to get all workPermits where RadiationWorkPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getRadiationWorkPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     *  Get all the workPermits where LiftingWorkPermit is {@code null}.
     *  @return the list of entities.
     */
    @Transactional(readOnly = true)
    public List<WorkPermitDTO> findAllWhereLiftingWorkPermitIsNull() {
        LOG.debug("Request to get all workPermits where LiftingWorkPermit is null");
        return StreamSupport.stream(workPermitRepository.findAll().spliterator(), false)
            .filter(workPermit -> workPermit.getLiftingWorkPermit() == null)
            .map(workPermitMapper::toDto)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WorkPermitDTO> findOne(Long id) {
        LOG.debug("Request to get WorkPermit : {}", id);
        return workPermitRepository.findOneWithEagerRelationships(id).map(workPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WorkPermit : {}", id);
        workPermitRepository.deleteById(id);
    }
}
