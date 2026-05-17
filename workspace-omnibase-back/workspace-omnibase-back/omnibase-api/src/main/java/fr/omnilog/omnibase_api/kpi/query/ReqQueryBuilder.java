package fr.omnilog.omnibase_api.kpi.query;

public final class ReqQueryBuilder {

    private ReqQueryBuilder(){};

    public static String getCountUserAndConsultantAndAdmin() {
        return """ 
                SELECT
                    COUNT(*) AS countEmployee,
                    SUM(CASE WHEN "_function".code IN (:consultant, :cto) THEN 1 ELSE 0 END) AS countConsultant,
                    SUM(CASE WHEN "_function".code NOT IN (:consultant, :cto) THEN 1 ELSE 0 END) AS countAdministration
                    FROM "_user"
                    LEFT JOIN "_function" ON "_user"."function" = "_function".id
                  """;
    };

    public static String getCountClient() {
        return """ 
                SELECT
                    COUNT(*) AS countClient
                    FROM "client"
                  """;
    };

    public static String getCountAgency() {
        return """ 
                SELECT
                    COUNT(*) AS countAgency
                    FROM "agency"
                  """;
    };

    public static String getCountEmployeeFunction() {
        return """ 
                SELECT
                 COUNT(*) AS count,  "_function".name as name
                 FROM "_user"
                 LEFT JOIN "_function" ON "_user"."function" = "_function".id
                 GROUP BY "_function".id, "_function".name
                 ORDER BY "_function".id desc
                  """;
    };

    public static String getCountEmployeeByAgency() {
        return """ 
                SELECT
                  COUNT(*) AS count, "agency".name as name
                  FROM "_user"
                  LEFT JOIN "agency" ON "_user".agency_id = "agency".id
                  GROUP BY "agency".id, "agency".name
                  ORDER BY "agency".id desc
                """;
    };


    public static String getCountConsultantByClient() {
        return """ 
                SELECT
                	COUNT(distinct "user_client".user_id) AS count,
                	"client".name AS name
                    FROM "user_client"
                    LEFT JOIN "client" ON "user_client".client_id = "client".id
                    LEFT JOIN "_user" ON "_user".id = "user_client".user_id
                	LEFT JOIN "_function" ON "_user"."function" = "_function".id
                	WHERE "_function".code IN (:consultant, :cto)
 	                GROUP BY "client".id, "client".name
                	ORDER BY "client".id desc
                """;
    };


    public static String getCountConsultantByAgency() {
        return """ 
                SELECT
                     COUNT(*) AS count, "agency".name as name,
                     CONCAT("agency".name,' ','(',COUNT(*),')') as nameAndCount
                     FROM "_user"
                     LEFT JOIN "agency" ON "_user".agency_id = "agency".id
                	 LEFT JOIN "_function" ON "_user"."function" = "_function".id
                	 WHERE "_function".code IN (:consultant, :cto)
                     GROUP BY "agency".id, "agency".name
                     ORDER BY "agency".id desc
                """;
    };


    public static String getCountCommerciauxByClient() {
        return """ 
                SELECT
                    COUNT("client".id) AS count,
                    CONCAT("_user".first_name, ' ', "_user".last_name) AS name
                    FROM "user_client"
                    LEFT JOIN "client" ON "user_client".client_id = "client".id
                    LEFT JOIN "_user" ON "user_client".user_id = "_user".id
                    LEFT JOIN "_function" ON "_user"."function" = "_function".id
                	WHERE "_function".code IN (:commercial, :cto, :agency_director)
                    GROUP BY "_user".id, "_user".first_name, "_user".last_name
                    ORDER BY "_user".id DESC;
                """;
    };
    
    public static String getCountConsultantBySkills() {
        return """ 
                 SELECT
                      COUNT(*) AS count,
                      "skill".name AS name,
                       "skill".color AS color
                      FROM "user_skill"
                      LEFT JOIN "_user" ON "_user".id = "user_skill".user_id
                      LEFT JOIN "skill" ON "skill".id = "user_skill".skill_id
                      LEFT JOIN "_function" ON "_user"."function" = "_function".id
                	  WHERE "_function".code IN (:consultant, :cto)
                      GROUP BY "skill".id, "skill".name, "skill".color
                      ORDER BY count desc
                	  LIMIT 10
                """;
    };

    public static String getCountCertificationsByTechnology() {
        return """
                SELECT
                    COUNT(*) AS count,
                    nom AS name
                    FROM "certification"
                    WHERE is_deleted = false
                    GROUP BY nom
                    ORDER BY count DESC
                """;
    };

    public static String getCountConsultantByClientWithIntercontrat() {
        return """
                SELECT
                    COUNT(distinct uc.user_id) AS count,
                    c.name AS name
                    FROM user_client uc
                    LEFT JOIN client c ON uc.client_id = c.id
                    LEFT JOIN _user u ON u.id = uc.user_id
                    LEFT JOIN _function f ON u.function = f.id
                    WHERE f.code IN (:consultant, :cto)
                    AND u.deleted = false
                    GROUP BY c.id, c.name
                UNION ALL
                SELECT
                    COUNT(u.id) AS count,
                    'Intercontrat' AS name
                    FROM _user u
                    LEFT JOIN _function f ON u.function = f.id
                    WHERE f.code IN (:consultant, :cto)
                    AND u.deleted = false
                    AND u.id NOT IN (SELECT user_id FROM user_client)
                """;
    };

    public static String getCountEvent() {
        return """ 
                SELECT
                    COUNT(*) AS countEvent
                    FROM "event"
                    WHERE is_deleted = false OR is_deleted IS NULL
                  """;
    };


}
