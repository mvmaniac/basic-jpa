package io.devfactory.web.member.domain;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import io.devfactory.global.util.EnumUtils;

@Converter
public class GardeConvertor implements AttributeConverter<Grade, String> {

  @Override
  public String convertToDatabaseColumn(Grade grade) {
    return grade.getKey();
  }

  @Override
  public Grade convertToEntityAttribute(String dbData) {
    return EnumUtils.keyOfEnumModel(Grade.values(), dbData).orElse(null);
  }

}
