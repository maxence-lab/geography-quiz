package com.geoquiz.infrastructure.persistence.inmemory;

import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.repository.CountryRepository;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryCountryRepository implements CountryRepository {

    private final Map<CountryCode, Country> store = new HashMap<>();

    @Override
    public Optional<Country> findByCode(CountryCode code) {
        return Optional.ofNullable(store.get(code));
    }

    @Override
    public List<Country> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public List<Country> findByContinent(Continent continent) {
        return store.values().stream()
                .filter(c -> c.getContinent() == continent)
                .toList();
    }

    @Override
    public void save(Country country) {
        store.put(country.getCode(), country);
    }
}
