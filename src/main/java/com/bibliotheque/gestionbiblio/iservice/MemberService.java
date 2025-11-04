package com.bibliotheque.gestionbiblio.iservice;

import com.bibliotheque.gestionbiblio.entity.Member;
import java.util.List;
import java.util.Optional;

public interface MemberService {
    Member save(Member member);
    Member update(Long id, Member member);
    void delete(Long id);
    Optional<Member> findById(Long id);
    List<Member> findAll();
}
