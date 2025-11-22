package com.unitconversion.unitconverter.Controller;

import com.unitconversion.unitconverter.Dto.UnitConverterDto;
import com.unitconversion.unitconverter.Service.UnitConverterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class UnitConverterController {
    @Autowired
    UnitConverterService unitConverterService;

    @PostMapping("/lengthconverter")
    public ResponseEntity<Double> convertLength(@RequestBody UnitConverterDto unitConverterDto){
        double result = unitConverterService.convertLength(unitConverterDto);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/weightconverter")
    public ResponseEntity<Double> convertWeight(@RequestBody UnitConverterDto unitConverterDto){
        double result = unitConverterService.convertWeight(unitConverterDto);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/temperatureconverter")
    public ResponseEntity<Double> convertTemperature(@RequestBody UnitConverterDto unitConverterDto){
        double result = unitConverterService.convertTemperature(unitConverterDto);
        return ResponseEntity.ok(result);
    }
}
