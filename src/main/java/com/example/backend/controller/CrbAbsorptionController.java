package com.example.backend.controller;

import com.example.backend.dto.CrbAbsorptionDto;
import com.example.backend.service.CrbAbsorptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/crbAbsorption")
public class CrbAbsorptionController {

    private final CrbAbsorptionService crbAbsorptionService;

    public CrbAbsorptionController(CrbAbsorptionService crbAbsorptionService) {
        this.crbAbsorptionService = crbAbsorptionService;
    }

    @GetMapping("/getForestGeom.do")
    public ResponseEntity<CrbAbsorptionDto.ForestGeom> getForestGeom(@RequestParam Long gid) {
        CrbAbsorptionDto.ForestGeom result = crbAbsorptionService.getForestGeom(gid);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

}
