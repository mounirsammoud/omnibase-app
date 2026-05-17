package fr.omnilog.omnibase_api.kpi.controller;

import fr.omnilog.omnibase_api.kpi.dto.KpiDto;
import fr.omnilog.omnibase_api.kpi.services.KpiServices;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/kpi")
public class KpiController {
    private static final Logger LOGGER = LogManager.getLogger(KpiController.class);
    private final KpiServices kpiServices;

    @Autowired
    public KpiController(KpiServices kpiServices){
        this.kpiServices = kpiServices;
    }

    @GetMapping("/summary/users-agencies-clients")
    public ResponseEntity<Object> getCountUserAndAgencyAndClientCount(){
            Map<String, Object> response = kpiServices.getEmployeeAndConsultantAndAgencyAndManagerAndClientTotalCount();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(response);
    }

    @GetMapping("/function/employee-count")
    public ResponseEntity<Object> getCountEmployeeFunction(){
            List<Map<String, Object>> response = kpiServices.getCountEmployeeFunction();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(response);
    }

    @GetMapping("/agencies/employee-count")
    public ResponseEntity<Object> getCountEmployeeByAgency(){
            List<Map<String, Object>> response = kpiServices.getCountEmployeeByAgency();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(response);
    }


    @GetMapping("/clients/consultant-count")
    public ResponseEntity<Object> getCountConsultantByClient(){
            List<Map<String, Object>> response = kpiServices.getCountConsultantByClient();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(response);
    }


    @GetMapping("/agencies/consultant-count")
    public ResponseEntity<Object> getCountConsultantByAgency(){
            List<Map<String, Object>> response = kpiServices.getCountConsultantByAgency();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(response);
    }


    @GetMapping("/commerciaux/client-count")
    public ResponseEntity<Object> getCountCommerciauxByClient(){
            List<Map<String, Object>> response = kpiServices.getCountCommerciauxByClient();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
             return ResponseEntity.ok(response);
    }

    @GetMapping("/consultants/skill-count")
    public ResponseEntity<Object> getCountConsultantBySkills(){
            List<Map<String, Object>> response = kpiServices.getCountConsultantBySkills();
            if (response == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(response);
    }

    @GetMapping("/certifications/technology-count")
    public ResponseEntity<Object> getCountCertificationsByTechnology(){
        List<Map<String, Object>> response = kpiServices.getCountCertificationsByTechnology();
        if (response == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

}
