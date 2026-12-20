package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.repository.OrganizationMemberRepository;
import com.ocmms.cmms.service.OrganizationMemberService;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.mapper.OrganizationMemberMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OrganizationMember}.
 */
@Service
@Transactional
public class OrganizationMemberServiceImpl implements OrganizationMemberService {

    private static final Logger LOG = LoggerFactory.getLogger(OrganizationMemberServiceImpl.class);

    private final OrganizationMemberRepository organizationMemberRepository;

    private final OrganizationMemberMapper organizationMemberMapper;

    public OrganizationMemberServiceImpl(
        OrganizationMemberRepository organizationMemberRepository,
        OrganizationMemberMapper organizationMemberMapper
    ) {
        this.organizationMemberRepository = organizationMemberRepository;
        this.organizationMemberMapper = organizationMemberMapper;
    }

    @Override
    public OrganizationMemberDTO save(OrganizationMemberDTO organizationMemberDTO) {
        LOG.debug("Request to save OrganizationMember : {}", organizationMemberDTO);
        OrganizationMember organizationMember = organizationMemberMapper.toEntity(organizationMemberDTO);
        organizationMember = organizationMemberRepository.save(organizationMember);
        return organizationMemberMapper.toDto(organizationMember);
    }

    @Override
    public OrganizationMemberDTO update(OrganizationMemberDTO organizationMemberDTO) {
        LOG.debug("Request to update OrganizationMember : {}", organizationMemberDTO);
        OrganizationMember organizationMember = organizationMemberMapper.toEntity(organizationMemberDTO);
        organizationMember.setIsPersisted();
        organizationMember = organizationMemberRepository.save(organizationMember);
        return organizationMemberMapper.toDto(organizationMember);
    }

    @Override
    public Optional<OrganizationMemberDTO> partialUpdate(OrganizationMemberDTO organizationMemberDTO) {
        LOG.debug("Request to partially update OrganizationMember : {}", organizationMemberDTO);

        return organizationMemberRepository
            .findById(organizationMemberDTO.getId())
            .map(existingOrganizationMember -> {
                organizationMemberMapper.partialUpdate(existingOrganizationMember, organizationMemberDTO);

                return existingOrganizationMember;
            })
            .map(organizationMemberRepository::save)
            .map(organizationMemberMapper::toDto);
    }

    public Page<OrganizationMemberDTO> findAllWithEagerRelationships(Pageable pageable) {
        return organizationMemberRepository.findAllWithEagerRelationships(pageable).map(organizationMemberMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OrganizationMemberDTO> findOne(Long id) {
        LOG.debug("Request to get OrganizationMember : {}", id);
        return organizationMemberRepository.findOneWithEagerRelationships(id).map(organizationMemberMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OrganizationMember : {}", id);
        organizationMemberRepository.deleteById(id);
    }
}
