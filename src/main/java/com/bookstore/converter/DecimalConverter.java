package com.bookstore.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.math.BigDecimal;

@Converter(autoApply = true)
public class DecimalConverter implements AttributeConverter<BigDecimal, Double> {

	@Override
	public Double convertToDatabaseColumn(BigDecimal value) {
		return value != null ? value.doubleValue() : null;
	}

	@Override
	public BigDecimal convertToEntityAttribute(Double dbValue) {
		return dbValue != null ? BigDecimal.valueOf(dbValue) : BigDecimal.ZERO;
	}
}
