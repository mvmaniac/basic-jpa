package io.devfactory.web.team.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.devfactory.global.common.annotation.PostgresqlRepository;
import io.devfactory.web.team.domain.postgresql.Team;

@PostgresqlRepository
public interface TeamRepository extends JpaRepository<Team, Long>, TeamRepositorySupport {

}
