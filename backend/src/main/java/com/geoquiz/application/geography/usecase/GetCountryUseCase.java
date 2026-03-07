package com.geoquiz.application.geography.usecase;

import com.geoquiz.application.geography.dto.CountryDto;
import com.geoquiz.domain.geography.repository.CountryRepository;
import com.geoquiz.domain.geography.valueobject.CountryCode;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GetCountryUseCase {

    private final CountryRepository countryRepository;

    public GetCountryUseCase(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    public Optional<CountryDto> execute(String code) {
        return countryRepository.findByCode(new CountryCode(code))
                .map(country -> new CountryDto(
                        country.getCode().value(),
                        country.getName().value(),
                        country.getCapital().cityName().value(),
                        country.getContinent().name(),
                        country.getSubRegionCodes().size()
                ));
    }
}
