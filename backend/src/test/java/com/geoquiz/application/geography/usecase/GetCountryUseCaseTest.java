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

class GetCountryUseCaseTest {

    private InMemoryCountryRepository repository;
    private GetCountryUseCase useCase;

    @BeforeEach
    void setUp() {
        repository = new InMemoryCountryRepository();
        useCase = new GetCountryUseCase(repository);
    }

    @Test
    void shouldReturnEmptyWhenNotFound() {
        assertThat(useCase.execute("FR")).isEmpty();
    }

    @Test
    void shouldReturnCountryDto() {
        repository.save(new Country(new CountryCode("FR"), new GeoName("France"), new Capital(new GeoName("Paris")), Continent.EUROPE));
        assertThat(useCase.execute("FR")).isPresent()
                .get().satisfies(dto -> {
                    assertThat(dto.code()).isEqualTo("FR");
                    assertThat(dto.name()).isEqualTo("France");
                });
    }
}
