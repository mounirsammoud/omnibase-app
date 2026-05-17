package fr.omnilog.omnibase_api.utils;

public enum EFunction {
    DIRECTOR("DIRECTOR", "Directeur"),
    ASSISTANT_DIRECTOR("ASSISTANT_DIRECTOR", "Directeur Adjoint"),
    AGENCY_DIRECTOR("AGENCY_DIRECTOR", "Directeur d'agence"),
    COMMERCIAL("COMMERCIAL", "Commercial"),
    HR_DIRECTOR("HR_DIRECTOR", "Directeur Ressource Humaine"),
    HR("HR", "Ressource Humaine"),
    RECRUITMENT_OFFICER("RECRUITMENT_OFFICER", "Chargé de recrutement"),
    CTO("CTO", "CTO"),
    CONSULTANT("CONSULTANT", "Consultant");
    private final String code;
    private final String value;

    EFunction(String code, String value) {
        this.code = code;
        this.value = value;
    }

    public String getCode() {
        return code;
    }

    public String getValue() {
        return value;
    }



}
