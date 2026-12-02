package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DocumentAccessAsserts.*;
import static com.ocmms.cmms.domain.DocumentAccessTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DocumentAccessMapperTest {

    private DocumentAccessMapper documentAccessMapper;

    @BeforeEach
    void setUp() {
        documentAccessMapper = new DocumentAccessMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDocumentAccessSample1();
        var actual = documentAccessMapper.toEntity(documentAccessMapper.toDto(expected));
        assertDocumentAccessAllPropertiesEquals(expected, actual);
    }
}
