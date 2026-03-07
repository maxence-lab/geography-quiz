package com.geoquiz.api;

import com.geoquiz.application.geography.dto.CountryDto;
import com.geoquiz.application.geography.usecase.GetAllCountriesUseCase;
import com.geoquiz.application.geography.usecase.GetCountriesByContinentUseCase;
import com.geoquiz.application.geography.usecase.GetCountryUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GeographyController.class)
class GeographyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GetAllCountriesUseCase getAllCountriesUseCase;

    @MockitoBean
    private GetCountryUseCase getCountryUseCase;

    @MockitoBean
    private GetCountriesByContinentUseCase getCountriesByContinentUseCase;

    private final CountryDto france = new CountryDto("FR", "France", "Paris", "EUROPE", 0);

    @Test
    void shouldReturnAllCountries() throws Exception {
        when(getAllCountriesUseCase.execute()).thenReturn(List.of(france));

        mockMvc.perform(get("/api/countries"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("FR"))
                .andExpect(jsonPath("$[0].name").value("France"))
                .andExpect(jsonPath("$[0].capital").value("Paris"));
    }

    @Test
    void shouldFilterByContinentWhenParamProvided() throws Exception {
        when(getCountriesByContinentUseCase.execute("EUROPE")).thenReturn(List.of(france));

        mockMvc.perform(get("/api/countries").param("continent", "EUROPE"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("FR"));
    }

    @Test
    void shouldReturnCountryByCode() throws Exception {
        when(getCountryUseCase.execute("FR")).thenReturn(Optional.of(france));

        mockMvc.perform(get("/api/countries/FR"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("FR"));
    }

    @Test
    void shouldReturn404WhenCountryNotFound() throws Exception {
        when(getCountryUseCase.execute("XX")).thenReturn(Optional.empty());

        mockMvc.perform(get("/api/countries/XX"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldReturn400OnInvalidContinent() throws Exception {
        when(getCountriesByContinentUseCase.execute("INVALID"))
                .thenThrow(new IllegalArgumentException("Invalid continent"));

        mockMvc.perform(get("/api/countries").param("continent", "INVALID"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").exists());
    }
}
