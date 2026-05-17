package fr.omnilog.omnibase_api.utils;

public enum EGender {
    MALE("M"),
    FEMALE("F");
    public final String value;

    EGender(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
