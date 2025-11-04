package com.bibliotheque.gestionbiblio.repository;

import com.bibliotheque.gestionbiblio.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Long> {
}
