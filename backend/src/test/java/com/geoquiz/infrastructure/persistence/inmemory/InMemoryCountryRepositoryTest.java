package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class InMemoryCountryRepositoryTest {

    private InMemoryCountryRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryCountryRepository();
    }

    private Country france() {
        return new Country(new CountryCode("FR"), new GeoName("France"), new Capital(new GeoName("Paris")), Continent.EUROPE);
    }

    private Country germany() {
        return new Country(new CountryCode("DE"), new GeoName("Germany"), new Capital(new GeoName("Berlin")), Continent.EUROPE);
    }

    private Country japan() {
        return new Country(new CountryCode("JP"), new GeoName("Japan"), new Capital(new GeoName("Tokyo")), Continent.ASIA);
    }

    @Test
    void shouldReturnEmptyWhenNotFound() {
        assertThat(repository.findByCode(new CountryCode("FR"))).isEmpty();
    }

    @Test
    void shouldSaveAndFindByCode() {
        repository.save(france());
        assertThat(repository.findByCode(new CountryCode("FR"))).isPresent();
    }

    @Test
    void shouldFindAll() {
        repository.save(france());
        repository.save(germany());
        assertThat(repository.findAll()).hasSize(2);
    }

    @Test
    void shouldFindByContinent() {
        repository.save(france());
        repository.save(germany());
        repository.save(japan());
        List<Country> europe = repository.findByContinent(Continent.EUROPE);
        assertThat(europe).hasSize(2);
        assertThat(europe).allMatch(c -> c.getContinent() == Continent.EUROPE);
    }

    @Test
    void shouldOverwriteOnSaveWithSameCode() {
        repository.save(france());
        Country updated = new Country(new CountryCode("FR"), new GeoName("République française"), new Capital(new GeoName("Paris")), Continent.EUROPE);
        repository.save(updated);
        assertThat(repository.findAll()).hasSize(1);
        assertThat(repository.findByCode(new CountryCode("FR")).get().getName().value()).isEqualTo("République française");
    }
}
