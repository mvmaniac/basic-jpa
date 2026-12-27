package io.devfactory.web.team.dto;

import org.mapstruct.Mapper;

import io.devfactory.web.team.domain.TeamType;

@Mapper
public interface TeamTranslatorMapper {

  @TeamTypeToValue
  static String ofValue(TeamType teamType) {
    return teamType.getValue();
  }

}
