package fr.omnilog.omnibase_api.client.dto;

import lombok.Data;

import java.util.List;
@Data
public class ClientDto {
    private Long id;
    private String name;
    private String logo;
    private Long nombreConsultants;
    private List<String> commercial;

}
