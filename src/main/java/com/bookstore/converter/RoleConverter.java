package com.bookstore.converter;

import com.bookstore.entity.Role;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class RoleConverter implements AttributeConverter<Role, String> {

    @Override
    public String convertToDatabaseColumn(Role role) {
        return role != null ? role.name() : null;
    }

    @Override
    public Role convertToEntityAttribute(String dbData) {
        try {
            return dbData != null ? Role.valueOf(dbData) : null;
        } catch (IllegalArgumentException e) {
            return Role.NV_BANHANG; 
        }
    }
}
