package com.example.backend.controller;

import com.example.backend.dto.CrbEmssDto;
import com.example.backend.service.CrbEmssService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/crbEmss")
public class CrbEmssController {

    private final CrbEmssService crbEmssService;

    public CrbEmssController(CrbEmssService crbEmssService) {
        this.crbEmssService = crbEmssService;
    }

    @GetMapping("/getSgg.do")
    public ResponseEntity<List<CrbEmssDto.Sgg>> getCrbEmssList() {
        return ResponseEntity.ok(crbEmssService.getCrbEmssList());
    }

    @GetMapping("/getBjd.do")
    public ResponseEntity<List<CrbEmssDto.Bjd>> getBjdList(@RequestParam String sggCode) {
        return ResponseEntity.ok(crbEmssService.getBjdList(sggCode));
    }

    @GetMapping("/getUseYm.do")
    public ResponseEntity<List<String>> getUseYmList(
            @RequestParam String energyType,
            @RequestParam String pnuCode) {
        return ResponseEntity.ok(crbEmssService.getUseYmList(energyType, pnuCode));
    }

    @GetMapping("/getParcelGeom.do")
    public ResponseEntity<CrbEmssDto.ParcelGeom> getParcelGeom(@RequestParam String pnu) {
        CrbEmssDto.ParcelGeom result = crbEmssService.getParcelGeom(pnu);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/getParcelByPnu.do")
    public ResponseEntity<CrbEmssDto.ParcelCoordResult> getParcelByPnu(
            @RequestParam String pnu,
            @RequestParam String useYm) {
        CrbEmssDto.ParcelCoordResult result = crbEmssService.getParcelByPnu(pnu, useYm);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/getGasParcelByPnu.do")
    public ResponseEntity<CrbEmssDto.GasParcelResult> getGasParcelByPnu(
            @RequestParam String pnu,
            @RequestParam String useYm) {
        CrbEmssDto.GasParcelResult result = crbEmssService.getGasParcelByPnu(pnu, useYm);
        if (result == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(result);
    }

}
