package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AccessMember;
import com.ocmms.cmms.repository.AccessMemberRepository;
import com.ocmms.cmms.service.AccessMemberService;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.mapper.AccessMemberMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AccessMember}.
 */
@Service
@Transactional
public class AccessMemberServiceImpl implements AccessMemberService {

    private static final Logger LOG = LoggerFactory.getLogger(AccessMemberServiceImpl.class);

    private final AccessMemberRepository accessMemberRepository;

    private final AccessMemberMapper accessMemberMapper;

    public AccessMemberServiceImpl(AccessMemberRepository accessMemberRepository, AccessMemberMapper accessMemberMapper) {
        this.accessMemberRepository = accessMemberRepository;
        this.accessMemberMapper = accessMemberMapper;
    }

    @Override
    public AccessMemberDTO save(AccessMemberDTO accessMemberDTO) {
        LOG.debug("Request to save AccessMember : {}", accessMemberDTO);
        AccessMember accessMember = accessMemberMapper.toEntity(accessMemberDTO);
        accessMember = accessMemberRepository.save(accessMember);
        return accessMemberMapper.toDto(accessMember);
    }

    @Override
    public AccessMemberDTO update(AccessMemberDTO accessMemberDTO) {
        LOG.debug("Request to update AccessMember : {}", accessMemberDTO);
        AccessMember accessMember = accessMemberMapper.toEntity(accessMemberDTO);
        accessMember.setIsPersisted();
        accessMember = accessMemberRepository.save(accessMember);
        return accessMemberMapper.toDto(accessMember);
    }

    @Override
    public Optional<AccessMemberDTO> partialUpdate(AccessMemberDTO accessMemberDTO) {
        LOG.debug("Request to partially update AccessMember : {}", accessMemberDTO);

        return accessMemberRepository
            .findById(accessMemberDTO.getId())
            .map(existingAccessMember -> {
                accessMemberMapper.partialUpdate(existingAccessMember, accessMemberDTO);

                return existingAccessMember;
            })
            .map(accessMemberRepository::save)
            .map(accessMemberMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AccessMemberDTO> findOne(Long id) {
        LOG.debug("Request to get AccessMember : {}", id);
        return accessMemberRepository.findById(id).map(accessMemberMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AccessMember : {}", id);
        accessMemberRepository.deleteById(id);
    }
}
