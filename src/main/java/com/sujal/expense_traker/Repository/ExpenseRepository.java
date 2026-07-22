package com.sujal.expense_traker.Repository;

import com.sujal.expense_traker.Entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByCategory(String item);

    List<Expense> findByPaymentMode(String paymentMode);

    List<Expense> findByAmountGreaterThan(Double amount);

    List<Expense> findByTitle(String title);


}
