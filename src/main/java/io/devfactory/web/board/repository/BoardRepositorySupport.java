package io.devfactory.web.board.repository;

import java.util.List;

import io.devfactory.web.board.domain.mysql.Board;

public interface BoardRepositorySupport {

  List<Board> qFindAll();

  void qChangeBoard(Long id, Board changedBoard);

  void qDeleteById(Long id);

}
