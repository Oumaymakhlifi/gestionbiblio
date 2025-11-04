package com.bibliotheque.gestionbiblio.service;

import com.bibliotheque.gestionbiblio.entity.Book;
import com.bibliotheque.gestionbiblio.entity.Loan;
import com.bibliotheque.gestionbiblio.entity.Member;
import com.bibliotheque.gestionbiblio.iservice.LoanService;
import com.bibliotheque.gestionbiblio.repository.BookRepository;
import com.bibliotheque.gestionbiblio.repository.LoanRepository;
import com.bibliotheque.gestionbiblio.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepo;
    private final BookRepository bookRepo;
    private final MemberRepository memberRepo;

    @Override
    public Loan save(Loan loan) {
        Book book = bookRepo.findById(loan.getBook().getId())
                .orElseThrow(() -> new RuntimeException("Book not found"));
        Member member = memberRepo.findById(loan.getMember().getId())
                .orElseThrow(() -> new RuntimeException("Member not found"));
        loan.setBook(book);
        loan.setMember(member);
        return loanRepo.save(loan);
    }

    @Override
    public Loan update(Long id, Loan loan) {
        Loan existing = loanRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));

        if (loan.getBook() != null && loan.getBook().getId() != null) {
            Book book = bookRepo.findById(loan.getBook().getId())
                    .orElseThrow(() -> new RuntimeException("Book not found"));
            existing.setBook(book);
        }

        if (loan.getMember() != null && loan.getMember().getId() != null) {
            Member member = memberRepo.findById(loan.getMember().getId())
                    .orElseThrow(() -> new RuntimeException("Member not found"));
            existing.setMember(member);
        }

        existing.setLoanDate(loan.getLoanDate());
        existing.setReturnDate(loan.getReturnDate());

        return loanRepo.save(existing);
    }

    @Override
    public void delete(Long id) {
        loanRepo.deleteById(id);
    }

    @Override
    public Optional<Loan> findById(Long id) {
        return loanRepo.findById(id);
    }

    @Override
    public List<Loan> findAll() {
        return loanRepo.findAll();
    }
}
