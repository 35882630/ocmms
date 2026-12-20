package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.TableColumn;
import com.ocmms.cmms.repository.TableColumnRepository;
import com.ocmms.cmms.service.TableColumnService;
import com.ocmms.cmms.service.dto.TableColumnDTO;
import com.ocmms.cmms.service.mapper.TableColumnMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.TableColumn}.
 */
@Service
@Transactional
public class TableColumnServiceImpl implements TableColumnService {

    private static final Logger LOG = LoggerFactory.getLogger(TableColumnServiceImpl.class);

    private final TableColumnRepository tableColumnRepository;

    private final TableColumnMapper tableColumnMapper;

    public TableColumnServiceImpl(TableColumnRepository tableColumnRepository, TableColumnMapper tableColumnMapper) {
        this.tableColumnRepository = tableColumnRepository;
        this.tableColumnMapper = tableColumnMapper;
    }

    @Override
    public TableColumnDTO save(TableColumnDTO tableColumnDTO) {
        LOG.debug("Request to save TableColumn : {}", tableColumnDTO);
        TableColumn tableColumn = tableColumnMapper.toEntity(tableColumnDTO);
        tableColumn = tableColumnRepository.save(tableColumn);
        return tableColumnMapper.toDto(tableColumn);
    }

    @Override
    public TableColumnDTO update(TableColumnDTO tableColumnDTO) {
        LOG.debug("Request to update TableColumn : {}", tableColumnDTO);
        TableColumn tableColumn = tableColumnMapper.toEntity(tableColumnDTO);
        tableColumn.setIsPersisted();
        tableColumn = tableColumnRepository.save(tableColumn);
        return tableColumnMapper.toDto(tableColumn);
    }

    @Override
    public Optional<TableColumnDTO> partialUpdate(TableColumnDTO tableColumnDTO) {
        LOG.debug("Request to partially update TableColumn : {}", tableColumnDTO);

        return tableColumnRepository
            .findById(tableColumnDTO.getId())
            .map(existingTableColumn -> {
                tableColumnMapper.partialUpdate(existingTableColumn, tableColumnDTO);

                return existingTableColumn;
            })
            .map(tableColumnRepository::save)
            .map(tableColumnMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<TableColumnDTO> findOne(Long id) {
        LOG.debug("Request to get TableColumn : {}", id);
        return tableColumnRepository.findById(id).map(tableColumnMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete TableColumn : {}", id);
        tableColumnRepository.deleteById(id);
    }
}
