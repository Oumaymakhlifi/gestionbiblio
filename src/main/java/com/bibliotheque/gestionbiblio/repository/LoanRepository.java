package com.bibliotheque.gestionbiblio.repository;

import com.bibliotheque.gestionbiblio.entity.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Long> {
}
