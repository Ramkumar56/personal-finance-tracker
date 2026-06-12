package com.ramkumar.financetracker.dto;

import com.ramkumar.financetracker.model.Transaction.TransactionType;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Dto {

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class RegisterRequest {
        @NotBlank(message = "Name is required")
        public String name;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        public String email;

        @NotBlank(message = "Password is required")
        @Size(min = 6, message = "Password must be at least 6 characters")
        public String password;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class LoginRequest {
        @NotBlank(message = "Email is required")
        @Email
        public String email;

        @NotBlank(message = "Password is required")
        public String password;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class AuthResponse {
        public String token;
        public String name;
        public String email;
        public String message;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class TransactionRequest {
        @NotNull(message = "Type is required (INCOME or EXPENSE)")
        public TransactionType type;

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
        public BigDecimal amount;

        @NotBlank(message = "Category is required")
        public String category;

        @NotNull(message = "Date is required")
        public LocalDate date;

        public String description;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class TransactionResponse {
        public Long id;
        public TransactionType type;
        public BigDecimal amount;
        public String category;
        public LocalDate date;
        public String description;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class MonthlySummary {
        public int year;
        public int month;
        public BigDecimal totalIncome;
        public BigDecimal totalExpense;
        public BigDecimal netSavings;
    }

    @Data @NoArgsConstructor @AllArgsConstructor
    public static class ApiResponse {
        public boolean success;
        public String message;
        public Object data;
    }
}
