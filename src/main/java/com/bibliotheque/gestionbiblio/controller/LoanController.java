package com.bibliotheque.gestionbiblio.controller;

import com.bibliotheque.gestionbiblio.entity.Loan;
import com.bibliotheque.gestionbiblio.iservice.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public Loan create(@RequestBody Loan loan) {
        return loanService.save(loan);
    }

    @GetMapping
    public List<Loan> getAll() {
        return loanService.findAll();
    }

    @GetMapping("/{id}")
    public Loan getById(@PathVariable Long id) {
        return loanService.findById(id).orElseThrow(() -> new RuntimeException("Loan not found"));
    }

    @PutMapping("/{id}")
    public Loan update(@PathVariable Long id, @RequestBody Loan loan) {
        return loanService.update(id, loan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        loanService.delete(id);
    }
}
