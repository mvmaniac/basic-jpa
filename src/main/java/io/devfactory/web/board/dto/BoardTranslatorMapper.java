package io.devfactory.web.board.dto;

import org.mapstruct.Mapper;

import io.devfactory.web.board.domain.BoardType;

@Mapper
public interface BoardTranslatorMapper {

  @BoardTypeToValue
  static String ofValue(BoardType boardType) {
    return boardType.getValue();
  }

}
