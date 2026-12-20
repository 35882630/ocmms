package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OutputPerManHour;
import com.ocmms.cmms.repository.OutputPerManHourRepository;
import com.ocmms.cmms.service.OutputPerManHourService;
import com.ocmms.cmms.service.dto.OutputPerManHourDTO;
import com.ocmms.cmms.service.mapper.OutputPerManHourMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OutputPerManHour}.
 */
@Service
@Transactional
public class OutputPerManHourServiceImpl implements OutputPerManHourService {

    private static final Logger LOG = LoggerFactory.getLogger(OutputPerManHourServiceImpl.class);

    private final OutputPerManHourRepository outputPerManHourRepository;

    private final OutputPerManHourMapper outputPerManHourMapper;

    public OutputPerManHourServiceImpl(
        OutputPerManHourRepository outputPerManHourRepository,
        OutputPerManHourMapper outputPerManHourMapper
    ) {
        this.outputPerManHourRepository = outputPerManHourRepository;
        this.outputPerManHourMapper = outputPerManHourMapper;
    }

    @Override
    public OutputPerManHourDTO save(OutputPerManHourDTO outputPerManHourDTO) {
        LOG.debug("Request to save OutputPerManHour : {}", outputPerManHourDTO);
        OutputPerManHour outputPerManHour = outputPerManHourMapper.toEntity(outputPerManHourDTO);
        outputPerManHour = outputPerManHourRepository.save(outputPerManHour);
        return outputPerManHourMapper.toDto(outputPerManHour);
    }

    @Override
    public OutputPerManHourDTO update(OutputPerManHourDTO outputPerManHourDTO) {
        LOG.debug("Request to update OutputPerManHour : {}", outputPerManHourDTO);
        OutputPerManHour outputPerManHour = outputPerManHourMapper.toEntity(outputPerManHourDTO);
        outputPerManHour.setIsPersisted();
        outputPerManHour = outputPerManHourRepository.save(outputPerManHour);
        return outputPerManHourMapper.toDto(outputPerManHour);
    }

    @Override
    public Optional<OutputPerManHourDTO> partialUpdate(OutputPerManHourDTO outputPerManHourDTO) {
        LOG.debug("Request to partially update OutputPerManHour : {}", outputPerManHourDTO);

        return outputPerManHourRepository
            .findById(outputPerManHourDTO.getId())
            .map(existingOutputPerManHour -> {
                outputPerManHourMapper.partialUpdate(existingOutputPerManHour, outputPerManHourDTO);

                return existingOutputPerManHour;
            })
            .map(outputPerManHourRepository::save)
            .map(outputPerManHourMapper::toDto);
    }

    public Page<OutputPerManHourDTO> findAllWithEagerRelationships(Pageable pageable) {
        return outputPerManHourRepository.findAllWithEagerRelationships(pageable).map(outputPerManHourMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OutputPerManHourDTO> findOne(Long id) {
        LOG.debug("Request to get OutputPerManHour : {}", id);
        return outputPerManHourRepository.findOneWithEagerRelationships(id).map(outputPerManHourMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OutputPerManHour : {}", id);
        outputPerManHourRepository.deleteById(id);
    }
}
