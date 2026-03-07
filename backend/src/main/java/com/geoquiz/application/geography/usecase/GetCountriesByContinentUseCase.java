package com.geoquiz.application.geography.usecase;

import com.geoquiz.application.geography.dto.CountryDto;
import com.geoquiz.domain.geography.repository.CountryRepository;
import com.geoquiz.domain.geography.valueobject.Continent;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetCountriesByContinentUseCase {

    private final CountryRepository countryRepository;

    public GetCountriesByContinentUseCase(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public List<CountryDto> execute(String continent) {
        Continent continentEnum = Continent.valueOf(continent.toUpperCase());
        return countryRepository.findByContinent(continentEnum).stream()
                .map(country -> new CountryDto(
                        country.getCode().value(),
                        country.getName().value(),
                        country.getCapital().cityName().value(),
                        country.getContinent().name(),
                        country.getSubRegionCodes().size()
                ))
                .toList();
    }
}
