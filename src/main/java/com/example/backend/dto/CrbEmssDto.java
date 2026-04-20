package com.example.backend.dto;

public class CrbEmssDto {

    public record Sgg(
            String admSectC,
            String sggNm
    ) {}

    public record Bjd(
            String bjdCd,
            String bjdNm
    ) {}

    public record ParcelCoordResult(
            String pnu,
            String lotAddress,
            Double usageKwh,
            Double elecCo2
    ) {}

    public record GasParcelResult(
            String pnu,
            String lotAddress,
            Double usageKwh,
            Double gasCo2
    ) {}

    public record ParcelGeom(String geom) {}

}
