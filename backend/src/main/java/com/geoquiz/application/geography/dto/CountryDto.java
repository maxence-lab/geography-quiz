package com.geoquiz.application.geography.dto;

public record CountryDto(
        String code,
        String name,
        String capital,
        String continent,
        int subRegionCount
) {}
