package com.sujal.expense_traker.Controller;

import com.sujal.expense_traker.Entity.Expense;
import com.sujal.expense_traker.Service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ExpenseController {
    private ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/expenses")
    public ResponseEntity<Expense> addExpense(@Valid @RequestBody Expense expense){
        Expense expense1= expenseService.addExpense(expense);

        return ResponseEntity
                    .status(HttpStatusCode.valueOf(201))
                .body(expense1);
    }

    @GetMapping("/expenses/{id}")
    public ResponseEntity<Optional<Expense>> getExpense(@PathVariable long id){
       Optional<Expense> expense2= expenseService.getExpense(id);

        if(expense2 == null){
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(404))
                    .body(null);
        }
        else {
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(200))
                    .body(expense2);
        }

    }

    @GetMapping("/expenses")
    public ResponseEntity<List<Expense>> getAllExpense() {
        List<Expense> expense3 = expenseService.getAllExpense();
        if (expense3 == null) {
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(405))
                    .body(null);
        } else {
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(200))
                    .body(expense3);
        }
    }

    @PutMapping("/expenses/{id}")
    public ResponseEntity<Expense> updateExpense(@PathVariable long id,@Valid @RequestBody Expense expense){
        Expense expense4 = expenseService.updateExpense(id,expense);

        if(expense4 != null) {
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(200))
                    .body(expense4);
        }
        else
            return ResponseEntity
                    .status(HttpStatusCode.valueOf(404))
                    .body(null);

    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity <Expense> deleteExpense(@PathVariable long id){
        Expense expense5 = expenseService.deleteExpense(id);

       if(expense5 == null){
           return ResponseEntity
                   .status(HttpStatusCode.valueOf(404))
                   .body(null);
       }
       else
           return ResponseEntity.ok().body(expense5);
    }

    @GetMapping("/expenses/category/{category}")
    public ResponseEntity<List<Expense>> findByCategory(@PathVariable String category){
       List <Expense> expense6 = expenseService.findByCategory(category);

       return ResponseEntity.ok().body(expense6);
    }

    @GetMapping("/expenses/paymentmode/{paymentMode}")
    public ResponseEntity<List<Expense>> findByPaymentMode(@PathVariable String paymentMode){
        List <Expense> expense7 = expenseService.findByPaymentMode(paymentMode);

        return ResponseEntity.ok().body(expense7);
    }

    @GetMapping("/expenses/amount/{amount}")
    public ResponseEntity<List<Expense>> findByAmountGreaterThan(@PathVariable Double amount){
        List <Expense> expense8 = expenseService.findByAmountGreaterThan(amount);

        return ResponseEntity.ok().body(expense8);
    }

    @GetMapping("/expenses/title/{title}")
    public ResponseEntity<List<Expense>> findByTitle(@PathVariable String title){
        List <Expense> expense9 = expenseService.findByTitle(title);

        return ResponseEntity.ok().body(expense9);
    }

    @GetMapping("/expenses/total")
    public ResponseEntity<Double>  getTotal(){
        Double expense10 = expenseService.getTotal();

        return ResponseEntity.ok(expense10);
    }

    @GetMapping("/expenses/highestexpense")
    public  ResponseEntity<Expense> getHighestExpense(){
        Expense expense11= expenseService.getHighestExpense();

        return ResponseEntity.ok(expense11);    }

    @GetMapping("/expenses/lowestexpense")
    public ResponseEntity<Expense>  getLowestExpense(){
        Expense expense12= expenseService.getLowestExpense();

        return ResponseEntity.ok(expense12);    }

    @GetMapping("/expenses/month/{month}")
    public ResponseEntity<List<Expense>>  getMonthlyExpense(@PathVariable int month){
        List<Expense> expense13= expenseService.getMonthlyExpense(month);

        return ResponseEntity.ok(expense13);    }

}
