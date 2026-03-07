package com.geoquiz.domain.geography.model;

import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.RegionCode;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class GeoRegionTest {

    private GeoRegion frenchPolynesia() {
        return new GeoRegion(
                new RegionCode("PF"),
                new GeoName("French Polynesia"),
                GeoEntityType.OVERSEAS_TERRITORY,
                new CountryCode("FR"),
                new Capital(new GeoName("Papeete")),
                Continent.OCEANIA
        );
    }

    @Test
    void shouldCreateGeoRegion() {
        GeoRegion region = frenchPolynesia();
        assertThat(region.getCode().value()).isEqualTo("PF");
        assertThat(region.getName().value()).isEqualTo("French Polynesia");
        assertThat(region.getType()).isEqualTo(GeoEntityType.OVERSEAS_TERRITORY);
        assertThat(region.getParentCode().value()).isEqualTo("FR");
        assertThat(region.getCapital().cityName().value()).isEqualTo("Papeete");
        assertThat(region.getContinent()).isEqualTo(Continent.OCEANIA);
    }

    @Test
    void shouldAllowNullParentCode() {
        GeoRegion region = new GeoRegion(
                new RegionCode("AQ"),
                new GeoName("Antarctica"),
                GeoEntityType.ISLAND,
                null,
                null,
                Continent.ANTARCTICA
        );
        assertThat(region.getParentCode()).isNull();
        assertThat(region.getCapital()).isNull();
    }

    @Test
    void shouldThrowOnNullCode() {
        assertThatThrownBy(() -> new GeoRegion(null, new GeoName("X"), GeoEntityType.ISLAND, null, null, Continent.ASIA))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldThrowOnNullContinent() {
        assertThatThrownBy(() -> new GeoRegion(new RegionCode("PF"), new GeoName("X"), GeoEntityType.ISLAND, null, null, null))
                .isInstanceOf(NullPointerException.class);
    }

    @Test
    void shouldBeEqualByCode() {
        GeoRegion a = frenchPolynesia();
        GeoRegion b = new GeoRegion(new RegionCode("PF"), new GeoName("Autre"), GeoEntityType.ISLAND, null, null, Continent.ASIA);
        assertThat(a).isEqualTo(b);
    }

    @Test
    void shouldNotBeEqualForDifferentCode() {
        GeoRegion a = frenchPolynesia();
        GeoRegion b = new GeoRegion(new RegionCode("NC"), new GeoName("New Caledonia"), GeoEntityType.OVERSEAS_TERRITORY, new CountryCode("FR"), null, Continent.OCEANIA);
        assertThat(a).isNotEqualTo(b);
    }
}
