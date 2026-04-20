package com.example.backend.mapper;

import com.example.backend.dto.CrbEmssDto;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CrbEmssMapper {
    List<CrbEmssDto.Sgg> findCrbEmssList();
    List<CrbEmssDto.Bjd> findBjdList(String sggCode);
    List<String> findUseYmList(@Param("tableName") String tableName, @Param("pnuCode") String pnuCode);
    CrbEmssDto.ParcelCoordResult findParcelByPnu(@Param("pnu") String pnu, @Param("useYm") String useYm);
    CrbEmssDto.GasParcelResult findGasParcelByPnu(@Param("pnu") String pnu, @Param("useYm") String useYm);
    CrbEmssDto.ParcelGeom findParcelGeom(@Param("pnu") String pnu);
}
