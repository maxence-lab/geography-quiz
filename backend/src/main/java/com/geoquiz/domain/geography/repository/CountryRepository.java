package com.geoquiz.domain.geography.repository;

import com.geoquiz.domain.geography.model.Country;
import com.geoquiz.domain.geography.valueobject.Continent;
import com.geoquiz.domain.geography.valueobject.CountryCode;

import java.util.List;
import java.util.Optional;

public interface CountryRepository {
    Optional<Country> findByCode(CountryCode code);
    List<Country> findAll();
    List<Country> findByContinent(Continent continent);
    void save(Country country);
}
