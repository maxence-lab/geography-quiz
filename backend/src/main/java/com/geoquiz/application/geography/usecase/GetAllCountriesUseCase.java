package com.geoquiz.application.geography.usecase;

import com.geoquiz.application.geography.dto.CountryDto;
import com.geoquiz.domain.geography.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetAllCountriesUseCase {

    private final CountryRepository countryRepository;

    public GetAllCountriesUseCase(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public List<CountryDto> execute() {
        return countryRepository.findAll().stream()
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
