package com.ooredoo.report_builder.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PosResponseDto {
    private Integer id;
    private String posName;
    private String codeOfPOS;
    private Integer sectorId;      // optionnel
}
