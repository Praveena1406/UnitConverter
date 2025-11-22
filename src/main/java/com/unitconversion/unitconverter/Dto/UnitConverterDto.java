package com.unitconversion.unitconverter.Dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UnitConverterDto {
    private double value;
    private String fromUnit;
    private String toUnit;
}
