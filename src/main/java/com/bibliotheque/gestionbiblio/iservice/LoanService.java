package com.bibliotheque.gestionbiblio.iservice;

import com.bibliotheque.gestionbiblio.entity.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanService {
    Loan save(Loan loan);
    Loan update(Long id, Loan loan);
    void delete(Long id);
    Optional<Loan> findById(Long id);
    List<Loan> findAll();
}
