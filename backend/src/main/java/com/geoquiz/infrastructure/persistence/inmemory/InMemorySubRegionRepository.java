package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.geography.model.SubRegion;
import com.geoquiz.domain.geography.repository.SubRegionRepository;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import com.geoquiz.domain.geography.valueobject.SubRegionCode;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemorySubRegionRepository implements SubRegionRepository {

    private final Map<SubRegionCode, SubRegion> store = new HashMap<>();

    @Override
    public Optional<SubRegion> findByCode(SubRegionCode code) {
        return Optional.ofNullable(store.get(code));
    }

    @Override
    public List<SubRegion> findByCountry(CountryCode countryCode) {
        return store.values().stream()
                .filter(sr -> sr.getParentCountryCode().equals(countryCode))
                .toList();
    }

    @Override
    public void save(SubRegion subRegion) {
        store.put(subRegion.getCode(), subRegion);
    }
}
