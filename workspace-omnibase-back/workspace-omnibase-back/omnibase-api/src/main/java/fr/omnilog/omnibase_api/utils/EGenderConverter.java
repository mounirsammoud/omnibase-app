package fr.omnilog.omnibase_api.utils;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.stream.Stream;

@Converter(autoApply = true)
public class EGenderConverter implements AttributeConverter<EGender, String> {
    @Override
    public String convertToDatabaseColumn(EGender gender) {
        return gender != null ? gender.getValue() : "";
    }

    @Override
    public EGender convertToEntityAttribute(String value) {
        if (value == null) {
            return null;
        }
        return Stream.of(EGender.values())
                .filter(c -> c.getValue().equals(value))
                .findFirst()
                .orElse(EGender.MALE);
    }
}
