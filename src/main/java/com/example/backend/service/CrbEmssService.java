package com.example.backend.service;

import com.example.backend.dto.CrbEmssDto;
import com.example.backend.mapper.CrbEmssMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CrbEmssService {

    private static final Map<String, String> TABLE_MAP = Map.of(
            "elec",    "tb_crb_energy_usage_elec",
            "gas",     "tb_crb_energy_usage_gas"
    );

    private final CrbEmssMapper crbEmssMapper;

    public CrbEmssService(CrbEmssMapper crbEmssMapper) {
        this.crbEmssMapper = crbEmssMapper;
    }

    public List<CrbEmssDto.Sgg> getCrbEmssList() {
        return crbEmssMapper.findCrbEmssList();
    }

    public List<CrbEmssDto.Bjd> getBjdList(String sggCode) {
        return crbEmssMapper.findBjdList(sggCode);
    }

    public List<String> getUseYmList(String energyType, String pnuCode) {
        String tableName = TABLE_MAP.get(energyType);
        if (tableName == null) return List.of();
        return crbEmssMapper.findUseYmList(tableName, pnuCode);
    }

    public CrbEmssDto.ParcelCoordResult getParcelByPnu(String pnu, String useYm) {
        return crbEmssMapper.findParcelByPnu(pnu, useYm);
    }

    public CrbEmssDto.GasParcelResult getGasParcelByPnu(String pnu, String useYm) {
        return crbEmssMapper.findGasParcelByPnu(pnu, useYm);
    }

    public CrbEmssDto.ParcelGeom getParcelGeom(String pnu) {
        return crbEmssMapper.findParcelGeom(pnu);
    }

}
