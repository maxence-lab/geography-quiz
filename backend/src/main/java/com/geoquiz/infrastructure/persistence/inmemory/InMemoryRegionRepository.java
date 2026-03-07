package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.geography.model.GeoRegion;
import com.geoquiz.domain.geography.repository.RegionRepository;
import com.geoquiz.domain.geography.valueobject.RegionCode;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryRegionRepository implements RegionRepository {

    private final Map<RegionCode, GeoRegion> store = new HashMap<>();

    @Override
    public Optional<GeoRegion> findByCode(RegionCode code) {
        return Optional.ofNullable(store.get(code));
    }

    @Override
    public List<GeoRegion> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public void save(GeoRegion region) {
        store.put(region.getCode(), region);
    }
}
