package io.devfactory.web.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.devfactory.global.common.annotation.MysqlRepository;
import io.devfactory.web.member.domain.mysql.Member;

@MysqlRepository
public interface MemberRepository extends JpaRepository<Member, Long>, MemberRepositorySupport {

}
