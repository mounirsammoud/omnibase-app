package fr.omnilog.omnibase_api.kpi.services;

import fr.omnilog.omnibase_api.kpi.query.ReqQueryBuilder;
import fr.omnilog.omnibase_api.utils.EFunction;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class KpiServices {
    private final NamedParameterJdbcTemplate jdbcTemplate;

    // get consultant total count
    private Map<String, Object> getCountUserAndConsultantAndAdministration() {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("consultant", EFunction.CONSULTANT.getCode());
        paramMap.put("cto", EFunction.CTO.getCode());
        return executeValidatedCountQuery(ReqQueryBuilder.getCountUserAndConsultantAndAdmin(),paramMap);
    }

    // get agency total count
    private Map<String, Object> getCountAgency() {
        return executeValidatedCountQuery(ReqQueryBuilder.getCountAgency(),null);
    }

    // get client total count
    private Map<String, Object> getCountClient() {
        return executeValidatedCountQuery(ReqQueryBuilder.getCountClient(),null);
    }

    // get event total count
    private Map<String, Object> getCountEvent() {
        return executeValidatedCountQuery(ReqQueryBuilder.getCountEvent(),null);
    }

    // Get Employee, Consultant, Agency, manager and client totalCount
    public Map<String, Object> getEmployeeAndConsultantAndAgencyAndManagerAndClientTotalCount() {
        Map<String, Object> response = new HashMap<>();
        response.putAll(getCountUserAndConsultantAndAdministration());
        response.putAll(getCountAgency());
        response.putAll(getCountClient());
        response.putAll(getCountEvent());
        return response;
    }
    // get client total employeeFunction
    public List<Map<String, Object>> getCountEmployeeFunction() {
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountEmployeeFunction(),null);
    }
    public List<Map<String, Object>> getCountEmployeeByAgency() {
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountEmployeeByAgency(),null);
    }

    public List<Map<String, Object>> getCountConsultantByClient() {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("consultant", EFunction.CONSULTANT.getCode());
        paramMap.put("cto", EFunction.CTO.getCode());
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountConsultantByClientWithIntercontrat(),paramMap);
    }
    public List<Map<String, Object>> getCountConsultantByAgency() {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("consultant", EFunction.CONSULTANT.getCode());
        paramMap.put("cto", EFunction.CTO.getCode());
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountConsultantByAgency(), paramMap);
    }


    public List<Map<String, Object>> getCountCommerciauxByClient() {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("commercial", EFunction.COMMERCIAL.getCode());
        paramMap.put("cto", EFunction.CTO.getCode());
        paramMap.put("agency_director", EFunction.AGENCY_DIRECTOR.getCode());
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountCommerciauxByClient(),paramMap);
    }

    public List<Map<String, Object>> getCountConsultantBySkills() {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("consultant", EFunction.CONSULTANT.getCode());
        paramMap.put("cto", EFunction.CTO.getCode());
        paramMap.put("limit",10);
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountConsultantBySkills(),paramMap);
    }

    public List<Map<String, Object>> getCountCertificationsByTechnology() {
        return executeValidatedListCountQuery(ReqQueryBuilder.getCountCertificationsByTechnology(), null);
    }

    // Méthodes refactorisées pour intégrer la validation

    private Map<String, Object> executeValidatedCountQuery(String query, Map<String, Object> params) {
        try {
            List<Map<String, Object>> results = jdbcTemplate.queryForList(query, getParamsOrDefault(params));
            if (results != null && !results.isEmpty()) {
                return results.get(0);
            }
            return createDefaultCountMap();
        } catch (Exception e) {
            return createDefaultCountMap();
        }
    }


    private Map<String, Object> createDefaultCountMap() {
        Map<String, Object> defaultMap = new HashMap<>();
        defaultMap.put("countEmployee", 0L);
        defaultMap.put("countConsultant", 0L);
        defaultMap.put("countAdministration", 0L);
        defaultMap.put("countClient", 0L);
        defaultMap.put("countAgency", 0L);
        defaultMap.put("countEvent", 0L);
        return defaultMap;
    }

    private  List<Map<String, Object>> executeValidatedListCountQuery(String query, Map<String, Object> params) {
        try {
            List<Map<String, Object>> results = jdbcTemplate.queryForList(query, getParamsOrDefault(params));
            return results != null ? results : new java.util.ArrayList<>();
        } catch (Exception e) {
            return new java.util.ArrayList<>();
        }
    }

    private Map<String, Object> getParamsOrDefault(Map<String, Object> params) {
        return !ObjectUtils.isEmpty(params) ? params : new HashMap<>();
    }


}
