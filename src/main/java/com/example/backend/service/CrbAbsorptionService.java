package com.example.backend.service;

import com.example.backend.dto.CrbAbsorptionDto;
import com.example.backend.mapper.CrbAbsorptionMapper;
import org.springframework.stereotype.Service;

@Service
public class CrbAbsorptionService {

    private final CrbAbsorptionMapper crbAbsorptionMapper;

    public CrbAbsorptionService(CrbAbsorptionMapper crbAbsorptionMapper) {
        this.crbAbsorptionMapper = crbAbsorptionMapper;
    }

    public CrbAbsorptionDto.ForestGeom getForestGeom(Long gid) {
        return crbAbsorptionMapper.findForestGeom(gid);
    }

}
