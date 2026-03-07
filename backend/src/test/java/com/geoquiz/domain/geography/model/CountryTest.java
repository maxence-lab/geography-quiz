package com.geoquiz.domain.geography.model;

import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CountryTest {

    private Country france() {
        return new Country(
                new CountryCode("FR"),
                new GeoName("France"),
                new Capital(new GeoName("Paris")),
                Continent.EUROPE
        );
    }

    @Test
    void shouldCreateCountry() {
        Country country = france();
        assertThat(country.getCode().value()).isEqualTo("FR");
        assertThat(country.getName().value()).isEqualTo("France");
        assertThat(country.getCapital().cityName().value()).isEqualTo("Paris");
        assertThat(country.getContinent()).isEqualTo(Continent.EUROPE);
    }

    @Test
    void shouldStartWithEmptySubRegions() {
        assertThat(france().getSubRegionCodes()).isEmpty();
    }

    @Test
    void shouldAddSubRegion() {
        Country country = france();
        country.addSubRegion(new SubRegionCode("IDF"));
        assertThat(country.getSubRegionCodes()).containsExactly(new SubRegionCode("IDF"));
    }

    @Test
    void shouldAddMultipleSubRegions() {
        Country country = france();
        country.addSubRegion(new SubRegionCode("IDF"));
        country.addSubRegion(new SubRegionCode("PAC"));
        assertThat(country.getSubRegionCodes()).hasSize(2);
    }

    @Test
    void shouldReturnUnmodifiableSubRegionList() {
        Country country = france();
        assertThatThrownBy(() -> country.getSubRegionCodes().add(new SubRegionCode("IDF")))
                .isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void shouldThrowOnNullSubRegion() {
        assertThatThrownBy(() -> france().addSubRegion(null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnNullCode() {
        assertThatThrownBy(() -> new Country(null, new GeoName("X"), new Capital(new GeoName("Y")), Continent.EUROPE))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnNullCapital() {
        assertThatThrownBy(() -> new Country(new CountryCode("FR"), new GeoName("France"), null, Continent.EUROPE))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldBeEqualByCode() {
        Country a = france();
        Country b = new Country(new CountryCode("FR"), new GeoName("Autre"), new Capital(new GeoName("Lyon")), Continent.AFRICA);
        assertThat(a).isEqualTo(b);
    }

    @Test
    void shouldNotBeEqualForDifferentCode() {
        Country a = france();
        Country b = new Country(new CountryCode("DE"), new GeoName("Germany"), new Capital(new GeoName("Berlin")), Continent.EUROPE);
        assertThat(a).isNotEqualTo(b);
    }
}
