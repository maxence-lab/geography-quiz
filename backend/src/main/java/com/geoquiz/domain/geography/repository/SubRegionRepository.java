package com.geoquiz.domain.geography.repository;

import com.geoquiz.domain.geography.model.SubRegion;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;

import java.util.List;
import java.util.Optional;

public interface SubRegionRepository {
    Optional<SubRegion> findByCode(SubRegionCode code);
    List<SubRegion> findByCountry(CountryCode countryCode);
    void save(SubRegion subRegion);
}
