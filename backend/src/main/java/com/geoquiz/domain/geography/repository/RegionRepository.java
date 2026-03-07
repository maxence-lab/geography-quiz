package com.geoquiz.domain.geography.repository;

import com.geoquiz.domain.geography.model.GeoRegion;
import com.geoquiz.domain.geography.valueobject.RegionCode;

import java.util.List;
import java.util.Optional;

public interface RegionRepository {
    Optional<GeoRegion> findByCode(RegionCode code);
    List<GeoRegion> findAll();
    void save(GeoRegion region);
}
