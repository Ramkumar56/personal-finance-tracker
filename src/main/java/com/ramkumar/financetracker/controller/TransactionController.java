package com.ramkumar.financetracker.controller;

import com.ramkumar.financetracker.dto.Dto;
import com.ramkumar.financetracker.model.Transaction.TransactionType;
import com.ramkumar.financetracker.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // Add a new transaction
    @PostMapping
    public ResponseEntity<Dto.TransactionResponse> add(@Valid @RequestBody Dto.TransactionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.addTransaction(request));
    }

    // Get all transactions (optional filters)
    @GetMapping
    public ResponseEntity<List<Dto.TransactionResponse>> getAll(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

        List<Dto.TransactionResponse> result;

        if (type != null) {
            result = transactionService.getByType(type);
        } else if (category != null && !category.isEmpty()) {
            result = transactionService.getByCategory(category);
        } else if (startDate != null && endDate != null) {
            result = transactionService.getByDateRange(startDate, endDate);
        } else {
            result = transactionService.getAllTransactions();
        }

        return ResponseEntity.ok(result);
    }

    // Monthly summary
    @GetMapping("/summary")
    public ResponseEntity<Dto.MonthlySummary> getMonthlySummary(
            @RequestParam int year,
            @RequestParam int month) {
        return ResponseEntity.ok(transactionService.getMonthlySummary(year, month));
    }

    // Delete a transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<Dto.ApiResponse> delete(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok(new Dto.ApiResponse(true, "Transaction deleted successfully", null));
    }
}
