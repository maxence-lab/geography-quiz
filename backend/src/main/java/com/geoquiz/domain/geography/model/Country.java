package com.geoquiz.domain.geography.model;

import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Country {

    private final CountryCode code;
    private GeoName name;
    private Capital capital;
    private final Continent continent;
    private final List<SubRegionCode> subRegionCodes;

    public Country(CountryCode code, GeoName name, Capital capital, Continent continent) {
        this.code = Objects.requireNonNull(code, "CountryCode cannot be null");
        this.name = Objects.requireNonNull(name, "GeoName cannot be null");
        this.capital = Objects.requireNonNull(capital, "Capital cannot be null");
        this.continent = Objects.requireNonNull(continent, "Continent cannot be null");
        this.subRegionCodes = new ArrayList<>();
    }

    public CountryCode getCode() { return code; }
    public GeoName getName() { return name; }
    public Capital getCapital() { return capital; }
    public Continent getContinent() { return continent; }

    public List<SubRegionCode> getSubRegionCodes() {
        return Collections.unmodifiableList(subRegionCodes);
    }

    public void addSubRegion(SubRegionCode subRegionCode) {
        Objects.requireNonNull(subRegionCode, "SubRegionCode cannot be null");
        subRegionCodes.add(subRegionCode);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Country other)) return false;
        return code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }
}
