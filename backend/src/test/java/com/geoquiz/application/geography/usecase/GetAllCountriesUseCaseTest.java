package com.geoquiz.application.geography.usecase;

import com.geoquiz.application.geography.dto.CountryDto;
import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.infrastructure.persistence.inmemory.InMemoryCountryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class GetAllCountriesUseCaseTest {

    private InMemoryCountryRepository repository;
    private GetAllCountriesUseCase useCase;

    @BeforeEach
    void setUp() {
        repository = new InMemoryCountryRepository();
        useCase = new GetAllCountriesUseCase(repository);
    }

    @Test
    void shouldReturnEmptyWhenNoCountries() {
        assertThat(useCase.execute()).isEmpty();
    }

    @Test
    void shouldReturnAllCountriesAsDtos() {
        repository.save(new Country(new CountryCode("FR"), new GeoName("France"), new Capital(new GeoName("Paris")), Continent.EUROPE));
        repository.save(new Country(new CountryCode("DE"), new GeoName("Germany"), new Capital(new GeoName("Berlin")), Continent.EUROPE));

        List<CountryDto> result = useCase.execute();

        assertThat(result).hasSize(2);
        assertThat(result).extracting(CountryDto::code).containsExactlyInAnyOrder("FR", "DE");
    }

    @Test
    void shouldMapAllDtoFields() {
        repository.save(new Country(new CountryCode("FR"), new GeoName("France"), new Capital(new GeoName("Paris")), Continent.EUROPE));

        CountryDto dto = useCase.execute().get(0);

        assertThat(dto.code()).isEqualTo("FR");
        assertThat(dto.name()).isEqualTo("France");
        assertThat(dto.capital()).isEqualTo("Paris");
        assertThat(dto.continent()).isEqualTo("EUROPE");
        assertThat(dto.subRegionCount()).isEqualTo(0);
    }
}
