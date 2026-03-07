package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.geography.model.SubRegion;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class InMemorySubRegionRepositoryTest {

    private InMemorySubRegionRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemorySubRegionRepository();
    }

    private SubRegion iledeFrance() {
        return new SubRegion(new SubRegionCode("IDF"), new GeoName("Île-de-France"), new CountryCode("FR"));
    }

    private SubRegion paca() {
        return new SubRegion(new SubRegionCode("PAC"), new GeoName("PACA"), new CountryCode("FR"));
    }

    private SubRegion bavaria() {
        return new SubRegion(new SubRegionCode("BAV"), new GeoName("Bavaria"), new CountryCode("DE"));
    }

    @Test
    void shouldReturnEmptyWhenNotFound() {
        assertThat(repository.findByCode(new SubRegionCode("IDF"))).isEmpty();
    }

    @Test
    void shouldSaveAndFindByCode() {
        repository.save(iledeFrance());
        assertThat(repository.findByCode(new SubRegionCode("IDF"))).isPresent();
    }

    @Test
    void shouldFindByCountry() {
        repository.save(iledeFrance());
        repository.save(paca());
        repository.save(bavaria());
        List<SubRegion> french = repository.findByCountry(new CountryCode("FR"));
        assertThat(french).hasSize(2);
        assertThat(french).allMatch(sr -> sr.getParentCountryCode().value().equals("FR"));
    }

    @Test
    void shouldReturnEmptyListForUnknownCountry() {
        assertThat(repository.findByCountry(new CountryCode("JP"))).isEmpty();
    }
}
