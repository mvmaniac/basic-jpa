package io.devfactory.web.board.dto.request;

import lombok.Builder;
import lombok.Getter;

import io.devfactory.web.board.domain.mysql.Board;
import io.devfactory.web.board.dto.BoardMapper;

@Getter
public class BoardModifyRequestView {

  private final String title;
  private final String contents;

  @Builder
  private BoardModifyRequestView(String title, String contents) {
    this.title = title;
    this.contents = contents;
  }

  public Board toBoard() {
    return BoardMapper.INSTANCE.modifyViewOf(this);
  }

}
