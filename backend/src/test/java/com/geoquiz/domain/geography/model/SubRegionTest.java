package com.geoquiz.domain.geography.model;

import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SubRegionTest {

    private SubRegion iledeFrance() {
        return new SubRegion(
                new SubRegionCode("IDF"),
                new GeoName("Île-de-France"),
                new CountryCode("FR")
        );
    }

    @Test
    void shouldCreateSubRegion() {
        SubRegion sr = iledeFrance();
        assertThat(sr.getCode().value()).isEqualTo("IDF");
        assertThat(sr.getName().value()).isEqualTo("Île-de-France");
        assertThat(sr.getParentCountryCode().value()).isEqualTo("FR");
    }

    @Test
    void shouldThrowOnNullCode() {
        assertThatThrownBy(() -> new SubRegion(null, new GeoName("X"), new CountryCode("FR")))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnNullName() {
        assertThatThrownBy(() -> new SubRegion(new SubRegionCode("IDF"), null, new CountryCode("FR")))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnNullParentCode() {
        assertThatThrownBy(() -> new SubRegion(new SubRegionCode("IDF"), new GeoName("X"), null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldBeEqualByCode() {
        SubRegion a = new SubRegion(new SubRegionCode("IDF"), new GeoName("Île-de-France"), new CountryCode("FR"));
        SubRegion b = new SubRegion(new SubRegionCode("IDF"), new GeoName("Autre nom"), new CountryCode("DE"));
        assertThat(a).isEqualTo(b);
    }

    @Test
    void shouldNotBeEqualForDifferentCode() {
        SubRegion a = iledeFrance();
        SubRegion b = new SubRegion(new SubRegionCode("PAC"), new GeoName("PACA"), new CountryCode("FR"));
        assertThat(a).isNotEqualTo(b);
    }
}
