package com.ocmms.cmms.service;

import com.ocmms.cmms.domain.*; // for static metamodels
import com.ocmms.cmms.domain.TotalFinishedGoods;
import com.ocmms.cmms.repository.TotalFinishedGoodsRepository;
import com.ocmms.cmms.service.criteria.TotalFinishedGoodsCriteria;
import com.ocmms.cmms.service.dto.TotalFinishedGoodsDTO;
import com.ocmms.cmms.service.mapper.TotalFinishedGoodsMapper;
import jakarta.persistence.criteria.JoinType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tech.jhipster.service.QueryService;

/**
 * Service for executing complex queries for {@link TotalFinishedGoods} entities in the database.
 * The main input is a {@link TotalFinishedGoodsCriteria} which gets converted to {@link Specification},
 * in a way that all the filters must apply.
 * It returns a {@link Page} of {@link TotalFinishedGoodsDTO} which fulfills the criteria.
 */
@Service
@Transactional(readOnly = true)
public class TotalFinishedGoodsQueryService extends QueryService<TotalFinishedGoods> {

    private static final Logger LOG = LoggerFactory.getLogger(TotalFinishedGoodsQueryService.class);

    private final TotalFinishedGoodsRepository totalFinishedGoodsRepository;

    private final TotalFinishedGoodsMapper totalFinishedGoodsMapper;

    public TotalFinishedGoodsQueryService(
        TotalFinishedGoodsRepository totalFinishedGoodsRepository,
        TotalFinishedGoodsMapper totalFinishedGoodsMapper
    ) {
        this.totalFinishedGoodsRepository = totalFinishedGoodsRepository;
        this.totalFinishedGoodsMapper = totalFinishedGoodsMapper;
    }

    /**
     * Return a {@link Page} of {@link TotalFinishedGoodsDTO} which matches the criteria from the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @param page The page, which should be returned.
     * @return the matching entities.
     */
    @Transactional(readOnly = true)
    public Page<TotalFinishedGoodsDTO> findByCriteria(TotalFinishedGoodsCriteria criteria, Pageable page) {
        LOG.debug("find by criteria : {}, page: {}", criteria, page);
        final Specification<TotalFinishedGoods> specification = createSpecification(criteria);
        return totalFinishedGoodsRepository.findAll(specification, page).map(totalFinishedGoodsMapper::toDto);
    }

    /**
     * Return the number of matching entities in the database.
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the number of matching entities.
     */
    @Transactional(readOnly = true)
    public long countByCriteria(TotalFinishedGoodsCriteria criteria) {
        LOG.debug("count by criteria : {}", criteria);
        final Specification<TotalFinishedGoods> specification = createSpecification(criteria);
        return totalFinishedGoodsRepository.count(specification);
    }

    /**
     * Function to convert {@link TotalFinishedGoodsCriteria} to a {@link Specification}
     * @param criteria The object which holds all the filters, which the entities should match.
     * @return the matching {@link Specification} of the entity.
     */
    protected Specification<TotalFinishedGoods> createSpecification(TotalFinishedGoodsCriteria criteria) {
        Specification<TotalFinishedGoods> specification = Specification.unrestricted();
        specification = specification.and((root, query, builder) -> {
            if (Long.class != query.getResultType()) {
                root.fetch(TotalFinishedGoods_.uom, JoinType.LEFT);
                root.fetch(TotalFinishedGoods_.dashboardSubTopic, JoinType.LEFT);
            }
            return null;
        });
        if (criteria != null) {
            // This has to be called first, because the distinct method returns null
            specification = specification.and(
                Specification.allOf(
                    Boolean.TRUE.equals(criteria.getDistinct()) ? distinct(criteria.getDistinct()) : Specification.unrestricted(),
                    buildRangeSpecification(criteria.getId(), TotalFinishedGoods_.id),
                    buildRangeSpecification(criteria.getDataRecordTime(), TotalFinishedGoods_.dataRecordTime),
                    buildRangeSpecification(criteria.getResultValue(), TotalFinishedGoods_.resultValue),
                    buildStringSpecification(criteria.getMemo(), TotalFinishedGoods_.memo),
                    buildStringSpecification(criteria.getCreatedBy(), TotalFinishedGoods_.createdBy),
                    buildRangeSpecification(criteria.getCreatedDate(), TotalFinishedGoods_.createdDate),
                    buildStringSpecification(criteria.getLastModifiedBy(), TotalFinishedGoods_.lastModifiedBy),
                    buildRangeSpecification(criteria.getLastModifiedDate(), TotalFinishedGoods_.lastModifiedDate),
                    buildSpecification(criteria.getUomId(), root ->
                        root.join(TotalFinishedGoods_.uom, JoinType.LEFT).get(UnitOfMeasure_.id)
                    ),
                    buildSpecification(criteria.getDashboardSubTopicId(), root ->
                        root.join(TotalFinishedGoods_.dashboardSubTopic, JoinType.LEFT).get(DashboardSubTopic_.id)
                    )
                )
            );
        }
        return specification;
    }
}
