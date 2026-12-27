package io.devfactory.web.team.repository;

import java.util.List;

import io.devfactory.web.team.domain.postgresql.Team;

public interface TeamRepositorySupport {

  List<Team> qFindAll();

  void qChangeTeam(Long id, Team changeTeam);

  void qDeleteById(Long id);

}
