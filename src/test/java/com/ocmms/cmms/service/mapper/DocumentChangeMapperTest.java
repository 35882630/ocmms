package com.ocmms.cmms.service.mapper;

import static com.ocmms.cmms.domain.DocumentChangeAsserts.*;
import static com.ocmms.cmms.domain.DocumentChangeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DocumentChangeMapperTest {

    private DocumentChangeMapper documentChangeMapper;

    @BeforeEach
    void setUp() {
        documentChangeMapper = new DocumentChangeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getDocumentChangeSample1();
        var actual = documentChangeMapper.toEntity(documentChangeMapper.toDto(expected));
        assertDocumentChangeAllPropertiesEquals(expected, actual);
    }
}
