package io.devfactory.web.member.repository;

import java.util.List;

import io.devfactory.web.member.domain.mysql.Member;

public interface MemberRepositorySupport {

  List<Member> qFindAll();

  void qChangeMember(Long id, Member changedMember);

  void qDeleteById(Long id);

}
