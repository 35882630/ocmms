package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AttendanceRecord;
import com.ocmms.cmms.repository.AttendanceRecordRepository;
import com.ocmms.cmms.service.AttendanceRecordService;
import com.ocmms.cmms.service.dto.AttendanceRecordDTO;
import com.ocmms.cmms.service.mapper.AttendanceRecordMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AttendanceRecord}.
 */
@Service
@Transactional
public class AttendanceRecordServiceImpl implements AttendanceRecordService {

    private static final Logger LOG = LoggerFactory.getLogger(AttendanceRecordServiceImpl.class);

    private final AttendanceRecordRepository attendanceRecordRepository;

    private final AttendanceRecordMapper attendanceRecordMapper;

    public AttendanceRecordServiceImpl(
        AttendanceRecordRepository attendanceRecordRepository,
        AttendanceRecordMapper attendanceRecordMapper
    ) {
        this.attendanceRecordRepository = attendanceRecordRepository;
        this.attendanceRecordMapper = attendanceRecordMapper;
    }

    @Override
    public AttendanceRecordDTO save(AttendanceRecordDTO attendanceRecordDTO) {
        LOG.debug("Request to save AttendanceRecord : {}", attendanceRecordDTO);
        AttendanceRecord attendanceRecord = attendanceRecordMapper.toEntity(attendanceRecordDTO);
        attendanceRecord = attendanceRecordRepository.save(attendanceRecord);
        return attendanceRecordMapper.toDto(attendanceRecord);
    }

    @Override
    public AttendanceRecordDTO update(AttendanceRecordDTO attendanceRecordDTO) {
        LOG.debug("Request to update AttendanceRecord : {}", attendanceRecordDTO);
        AttendanceRecord attendanceRecord = attendanceRecordMapper.toEntity(attendanceRecordDTO);
        attendanceRecord.setIsPersisted();
        attendanceRecord = attendanceRecordRepository.save(attendanceRecord);
        return attendanceRecordMapper.toDto(attendanceRecord);
    }

    @Override
    public Optional<AttendanceRecordDTO> partialUpdate(AttendanceRecordDTO attendanceRecordDTO) {
        LOG.debug("Request to partially update AttendanceRecord : {}", attendanceRecordDTO);

        return attendanceRecordRepository
            .findById(attendanceRecordDTO.getId())
            .map(existingAttendanceRecord -> {
                attendanceRecordMapper.partialUpdate(existingAttendanceRecord, attendanceRecordDTO);

                return existingAttendanceRecord;
            })
            .map(attendanceRecordRepository::save)
            .map(attendanceRecordMapper::toDto);
    }

    public Page<AttendanceRecordDTO> findAllWithEagerRelationships(Pageable pageable) {
        return attendanceRecordRepository.findAllWithEagerRelationships(pageable).map(attendanceRecordMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AttendanceRecordDTO> findOne(Long id) {
        LOG.debug("Request to get AttendanceRecord : {}", id);
        return attendanceRecordRepository.findOneWithEagerRelationships(id).map(attendanceRecordMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AttendanceRecord : {}", id);
        attendanceRecordRepository.deleteById(id);
    }
}
