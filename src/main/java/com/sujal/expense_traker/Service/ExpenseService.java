package com.sujal.expense_traker.Service;

import com.sujal.expense_traker.Entity.Expense;
import com.sujal.expense_traker.Repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    private ExpenseRepository expenseRepository;

    public ExpenseService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    public Expense addExpense(Expense expense) {
        Expense expense1=expenseRepository.save(expense);
        return expense1;
    }


    public Optional<Expense> getExpense(long id) {
        Optional<Expense> expense2 = expenseRepository.findById(id);

        if (expense2.isPresent()){
        return expense2;
        }
        else
            return null;
    }

    public List<Expense> getAllExpense() {
     List<Expense> expenses3= expenseRepository.findAll();

     if(expenses3 == null){
         return null;
     }
     else
         return expenses3;
    }

    public Expense updateExpense(long id, Expense expense) {
        Optional<Expense> expense4 = expenseRepository.findById(id);

        if(expense4.isPresent()){
            Expense updateExpense = expense4.get();

            updateExpense.setAmount(expense.getAmount());
            updateExpense.setCategory(expense.getCategory());
            updateExpense.setDescription(expense.getDescription());
            updateExpense.setTitle(expense.getTitle());
            updateExpense.setPaymentMode(expense.getPaymentMode());

            return expenseRepository.save(updateExpense);
        }
        else
            return null;
    }

    public Expense deleteExpense(long id) {
        Optional<Expense> expense5 = expenseRepository.findById(id);

        if(expense5.isPresent()){
            Expense deletedExpense =expense5.get();
            expenseRepository.delete(deletedExpense);

            return deletedExpense;
        }
        else
            return null;
    }

    public List<Expense> findByCategory(String category) {
        List<Expense> expenses6 =expenseRepository.findByCategory(category);

        return expenses6;
    }

    public List<Expense> findByPaymentMode(String paymentMode) {
        List<Expense> expenses7 =expenseRepository.findByPaymentMode(paymentMode);

        return expenses7;
    }

    public List<Expense> findByAmountGreaterThan(Double amount) {
        List<Expense> expenses8 =expenseRepository.findByAmountGreaterThan(amount);

        return expenses8;
    }

    public List<Expense> findByTitle(String title) {
        List<Expense> expenses9 =expenseRepository.findByTitle(title);

        return expenses9;
    }

    public Double getTotal() {
        List<Expense> expenses10 =expenseRepository.findAll();
        Double sum=0.0;
        for(Expense e: expenses10){
            sum +=  e.getAmount();
        }
        return sum;
    }

    public Expense getHighestExpense() {
        List<Expense> expense11= expenseRepository.findAll();

        Expense highest = expense11.get(0);
        for(Expense e : expense11){
            if(highest.getAmount()< e.getAmount()){
                highest=e;
            }
        }
        return highest;
    }

    public Expense getLowestExpense() {
        List<Expense> expenses12 = expenseRepository.findAll();

        Expense lowest = expenses12.get(0);
        for(Expense e : expenses12){
            if(lowest.getAmount() > e.getAmount()){
                lowest= e;
            }
        }
        return lowest;
    }


    public List<Expense> getMonthlyExpense(int month) {
        List<Expense> expense13 = expenseRepository.findAll();

        List<Expense> monthly = new ArrayList<>();
        for(Expense e : expense13){
            if(month == e.getCreatedAt().getMonthValue()){
                monthly.add(e);
            }
        }
        return monthly;
    }

}


