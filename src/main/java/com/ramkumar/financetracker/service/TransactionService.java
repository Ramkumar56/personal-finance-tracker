package com.ramkumar.financetracker.service;

import com.ramkumar.financetracker.dto.Dto;
import com.ramkumar.financetracker.model.Transaction;
import com.ramkumar.financetracker.model.Transaction.TransactionType;
import com.ramkumar.financetracker.model.User;
import com.ramkumar.financetracker.repository.TransactionRepository;
import com.ramkumar.financetracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private Dto.TransactionResponse toResponse(Transaction t) {
        return new Dto.TransactionResponse(
                t.getId(), t.getType(), t.getAmount(),
                t.getCategory(), t.getDate(), t.getDescription()
        );
    }

    public Dto.TransactionResponse addTransaction(Dto.TransactionRequest request) {
        User user = getCurrentUser();
        Transaction transaction = Transaction.builder()
                .user(user)
                .type(request.getType())
                .amount(request.getAmount())
                .category(request.getCategory())
                .date(request.getDate())
                .description(request.getDescription())
                .build();
        return toResponse(transactionRepository.save(transaction));
    }

    public List<Dto.TransactionResponse> getAllTransactions() {
        return transactionRepository.findByUserOrderByDateDesc(getCurrentUser())
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<Dto.TransactionResponse> getByType(TransactionType type) {
        return transactionRepository.findByUserAndTypeOrderByDateDesc(getCurrentUser(), type)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<Dto.TransactionResponse> getByCategory(String category) {
        return transactionRepository.findByUserAndCategoryIgnoreCaseOrderByDateDesc(getCurrentUser(), category)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<Dto.TransactionResponse> getByDateRange(LocalDate start, LocalDate end) {
        return transactionRepository.findByUserAndDateBetweenOrderByDateDesc(getCurrentUser(), start, end)
                .stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Dto.MonthlySummary getMonthlySummary(int year, int month) {
        User user = getCurrentUser();
        BigDecimal income = transactionRepository
                .sumByUserAndTypeAndYearAndMonth(user, TransactionType.INCOME, year, month);
        BigDecimal expense = transactionRepository
                .sumByUserAndTypeAndYearAndMonth(user, TransactionType.EXPENSE, year, month);
        BigDecimal savings = income.subtract(expense);
        return new Dto.MonthlySummary(year, month, income, expense, savings);
    }

    public void deleteTransaction(Long id) {
        User user = getCurrentUser();
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        if (!transaction.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized: You can only delete your own transactions");
        }
        transactionRepository.delete(transaction);
    }
}
