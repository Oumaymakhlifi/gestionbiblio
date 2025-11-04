package com.bibliotheque.gestionbiblio.service;

import com.bibliotheque.gestionbiblio.entity.Member;
import com.bibliotheque.gestionbiblio.iservice.MemberService;
import com.bibliotheque.gestionbiblio.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepo;

    @Override
    public Member save(Member member) {
        return memberRepo.save(member);
    }

    @Override
    public Member update(Long id, Member member) {
        Member existing = memberRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Member not found"));
        existing.setFullName(member.getFullName());
        existing.setEmail(member.getEmail());
        return memberRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        memberRepo.deleteById(id);
    }

    @Override
    public Optional<Member> findById(Long id) {
        return memberRepo.findById(id);
    }

    @Override
    public List<Member> findAll() {
        return memberRepo.findAll();
    }
}
