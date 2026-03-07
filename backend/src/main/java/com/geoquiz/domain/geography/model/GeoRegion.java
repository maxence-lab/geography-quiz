package com.geoquiz.domain.geography.model;

import com.geoquiz.domain.geography.valueobject.Capital;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.RegionCode;

import java.util.Objects;

public class GeoRegion {

    private final RegionCode code;
    private GeoName name;
    private final GeoEntityType type;
    private final CountryCode parentCode;
    private Capital capital;
    private final Continent continent;

    public GeoRegion(RegionCode code, GeoName name, GeoEntityType type, CountryCode parentCode, Capital capital, Continent continent) {
        this.code = Objects.requireNonNull(code, "RegionCode cannot be null");
        this.name = Objects.requireNonNull(name, "GeoName cannot be null");
        this.type = Objects.requireNonNull(type, "GeoEntityType cannot be null");
        this.parentCode = parentCode; // nullable
        this.capital = capital;       // nullable
        this.continent = Objects.requireNonNull(continent, "Continent cannot be null");
    }

    public RegionCode getCode() { return code; }
    public GeoName getName() { return name; }
    public GeoEntityType getType() { return type; }
    public CountryCode getParentCode() { return parentCode; }
    public Capital getCapital() { return capital; }
    public Continent getContinent() { return continent; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof GeoRegion other)) return false;
        return code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }
}
