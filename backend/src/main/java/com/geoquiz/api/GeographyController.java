package com.geoquiz.api;

import com.geoquiz.application.geography.dto.CountryDto;
import com.geoquiz.application.geography.usecase.GetAllCountriesUseCase;
import com.geoquiz.application.geography.usecase.GetCountriesByContinentUseCase;
import com.geoquiz.application.geography.usecase.GetCountryUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
public class GeographyController {

    private final GetAllCountriesUseCase getAllCountriesUseCase;
    private final GetCountryUseCase getCountryUseCase;
    private final GetCountriesByContinentUseCase getCountriesByContinentUseCase;

    public GeographyController(GetAllCountriesUseCase getAllCountriesUseCase,
                               GetCountryUseCase getCountryUseCase,
                               GetCountriesByContinentUseCase getCountriesByContinentUseCase) {
        this.getAllCountriesUseCase = getAllCountriesUseCase;
        this.getCountryUseCase = getCountryUseCase;
        this.getCountriesByContinentUseCase = getCountriesByContinentUseCase;
    }

    @GetMapping
    public List<CountryDto> getAll(@RequestParam(required = false) String continent) {
        if (continent != null) {
            return getCountriesByContinentUseCase.execute(continent);
        }
        return getAllCountriesUseCase.execute();
    }

    @GetMapping("/{code}")
    public ResponseEntity<CountryDto> getByCode(@PathVariable String code) {
        return getCountryUseCase.execute(code)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
