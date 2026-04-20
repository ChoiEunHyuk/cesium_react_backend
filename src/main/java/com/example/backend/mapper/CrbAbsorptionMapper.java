package com.example.backend.mapper;

import com.example.backend.dto.CrbAbsorptionDto;
import org.apache.ibatis.annotations.Param;

public interface CrbAbsorptionMapper {
    CrbAbsorptionDto.ForestGeom findForestGeom(@Param("gid") Long gid);
}
