package com.geoquiz.application.geography.usecase;

import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.infrastructure.persistence.inmemory.InMemoryCountryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GetCountriesByContinentUseCaseTest {

    private InMemoryCountryRepository repository;
    private GetCountriesByContinentUseCase useCase;

    @BeforeEach
    void setUp() {
        repository = new InMemoryCountryRepository();
        useCase = new GetCountriesByContinentUseCase(repository);
    }

    @Test
    void shouldFilterByContinent() {
        repository.save(new Country(new CountryCode("FR"), new GeoName("France"), new Capital(new GeoName("Paris")), Continent.EUROPE));
        repository.save(new Country(new CountryCode("JP"), new GeoName("Japan"), new Capital(new GeoName("Tokyo")), Continent.ASIA));

        assertThat(useCase.execute("EUROPE")).hasSize(1)
                .first().satisfies(dto -> assertThat(dto.code()).isEqualTo("FR"));
    }

    @Test
    void shouldBeCaseInsensitive() {
        repository.save(new Country(new CountryCode("FR"), new GeoName("France"), new Capital(new GeoName("Paris")), Continent.EUROPE));
        assertThat(useCase.execute("europe")).hasSize(1);
    }

    @Test
    void shouldThrowOnInvalidContinent() {
        assertThatThrownBy(() -> useCase.execute("INVALID"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
