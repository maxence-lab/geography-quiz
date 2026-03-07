package com.geoquiz.domain.geography.model;

import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.GeoName;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;

import java.util.Objects;

public class SubRegion {

    private final SubRegionCode code;
    private GeoName name;
    private final CountryCode parentCountryCode;

    public SubRegion(SubRegionCode code, GeoName name, CountryCode parentCountryCode) {
        this.code = Objects.requireNonNull(code, "SubRegionCode cannot be null");
        this.name = Objects.requireNonNull(name, "GeoName cannot be null");
        this.parentCountryCode = Objects.requireNonNull(parentCountryCode, "parentCountryCode cannot be null");
    }

    public SubRegionCode getCode() { return code; }
    public GeoName getName() { return name; }
    public CountryCode getParentCountryCode() { return parentCountryCode; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SubRegion other)) return false;
        return code.equals(other.code);
    }

    @Override
    public int hashCode() {
        return code.hashCode();
    }
}
