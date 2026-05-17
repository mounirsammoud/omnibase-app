package fr.omnilog.omnibase_api.kpi.dto;

import lombok.Data;

@Data
public class KpiDto {
    String startDate;
    String endDate;
    Integer limit;
}
