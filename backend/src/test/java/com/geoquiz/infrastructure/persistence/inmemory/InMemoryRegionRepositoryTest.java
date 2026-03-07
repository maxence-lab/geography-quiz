package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.geography.model.GeoEntityType;
import com.geoquiz.domain.geography.model.GeoRegion;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.RegionCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryRegionRepositoryTest {

    private InMemoryRegionRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryRegionRepository();
    }

    private GeoRegion frenchPolynesia() {
        return new GeoRegion(new RegionCode("PF"), new GeoName("French Polynesia"),
                GeoEntityType.OVERSEAS_TERRITORY, new CountryCode("FR"), null, Continent.OCEANIA);
    }

    @Test
    void shouldReturnEmptyWhenNotFound() {
        assertThat(repository.findByCode(new RegionCode("PF"))).isEmpty();
    }

    @Test
    void shouldSaveAndFindByCode() {
        repository.save(frenchPolynesia());
        assertThat(repository.findByCode(new RegionCode("PF"))).isPresent();
    }

    @Test
    void shouldFindAll() {
        repository.save(frenchPolynesia());
        assertThat(repository.findAll()).hasSize(1);
    }
}
