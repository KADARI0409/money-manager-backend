package com.moneymanager.api.service;

import com.moneymanager.api.dto.TransactionRequestDTO;
import com.moneymanager.api.dto.TransactionResponseDTO;
import com.moneymanager.api.dto.MoneySummaryDTO;
import com.moneymanager.api.entity.Transaction;
import com.moneymanager.api.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    // Get all transactions
    public List<TransactionResponseDTO> getAllTransactions() {
        return transactionRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get transaction by ID
    public TransactionResponseDTO getTransactionById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));
        return convertToDTO(transaction);
    }

    // Create new transaction
    @Transactional
    public TransactionResponseDTO createTransaction(TransactionRequestDTO request) {
        Transaction transaction = new Transaction();
        transaction.setTitle(request.getTitle());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());

        Transaction savedTransaction = transactionRepository.save(transaction);
        return convertToDTO(savedTransaction);
    }

    // Update transaction
    @Transactional
    public TransactionResponseDTO updateTransaction(Long id, TransactionRequestDTO request) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found with id: " + id));

        transaction.setTitle(request.getTitle());
        transaction.setAmount(request.getAmount());
        transaction.setType(request.getType());

        Transaction updatedTransaction = transactionRepository.save(transaction);
        return convertToDTO(updatedTransaction);
    }

    // Delete transaction
    @Transactional
    public void deleteTransaction(Long id) {
        if (!transactionRepository.existsById(id)) {
            throw new RuntimeException("Transaction not found with id: " + id);
        }
        transactionRepository.deleteById(id);
    }

    // Get money summary (total income, expenses, balance)
    public MoneySummaryDTO getMoneySummary() {
        Double totalIncome = transactionRepository.getTotalIncome();
        Double totalExpenses = transactionRepository.getTotalExpenses();
        Double balance = totalIncome - totalExpenses;

        return new MoneySummaryDTO(totalIncome, totalExpenses, balance);
    }

    // Helper method to convert Entity to DTO
    private TransactionResponseDTO convertToDTO(Transaction transaction) {
        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getTitle(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getCreatedAt()
        );
    }
}