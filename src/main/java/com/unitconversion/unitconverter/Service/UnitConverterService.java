package com.unitconversion.unitconverter.Service;

import com.unitconversion.unitconverter.Dto.UnitConverterDto;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class UnitConverterService {

    private static final Map<String, Double> lengthToMeter = Map.of(
            "millimeter", 0.001,
            "centimeter", 0.01,
            "meter", 1.0,
            "kilometer", 1000.0,
            "inch", 0.0254,
            "foot", 0.3048,
            "yard", 0.9144,
            "mile", 1609.34
    );

    public double convertLength(UnitConverterDto unitConverterDto) {
        // Example: Convert mm -> cm
        //convert basevalue -> meter (ie: mm -> meter)
        double baseValue = unitConverterDto.getValue() * lengthToMeter.get(unitConverterDto.getFromUnit());
        // convert meter -> targetvalue (ie: meter -> cm)
        double convertedValue = baseValue / lengthToMeter.get(unitConverterDto.getToUnit());
        return convertedValue;
    }

    public static final Map<String, Double> weightToKilogram = Map.of(
            "milligram", 0.000001,
            "gram", 0.001,
            "kilogram", 1.0,
            "ounce", 0.0283495,
            "pound", 0.453592
    );

    public double convertWeight(UnitConverterDto unitConverterDto) {
        double baseValue = unitConverterDto.getValue() * weightToKilogram.get(unitConverterDto.getFromUnit());
        double convertedValue = baseValue / weightToKilogram.get(unitConverterDto.getToUnit());
        return convertedValue;
    }

    public double convertTemperature(UnitConverterDto unitConverterDto) {

        double result;

        switch (unitConverterDto.getFromUnit()) {
            case "celsius":
                switch (unitConverterDto.getToUnit()) {
                    case "celsius":
                        result = (unitConverterDto.getValue());
                        break;
                    case "fahrenheit":
                        result = (unitConverterDto.getValue() * 9 / 5) + 32;
                        break;
                    case "kelvin":
                        result = unitConverterDto.getValue() + 273.15;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid toUnit");
                }
                break;

            case "fahrenheit":
                switch (unitConverterDto.getToUnit()) {
                    case "celsius":
                        result = (unitConverterDto.getValue() - 32) * 5 / 9;
                        break;
                    case "fahrenheit":
                        result = (unitConverterDto.getValue());
                        break;
                    case "kelvin":
                        result = (unitConverterDto.getValue() - 32) * 5 / 9 + 273.15;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid toUnit");
                }
                break;

            case "kelvin":
                switch (unitConverterDto.getToUnit()) {
                    case "celsius":
                        result = unitConverterDto.getValue() - 273.15;
                        break;
                    case "fahrenheit":
                        result = (unitConverterDto.getValue() - 273.15) * 9 / 5 + 32;
                        break;
                    case "kelvin":
                        result = unitConverterDto.getValue();
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid toUnit");
                }
                break;

            default:
                throw new IllegalArgumentException("Invalid FromUnit");
        }
        return result;
    }
}
