package projects.mini_bank_system.service;

import java.util.*;

public class BankService {

  private final Map<Integer, Account> accounts = new HashMap<>();
  private final List<Transaction> transactions = new ArrayList<>();

  public void createAccount(int id, String name, double initialBalance) {
  }

  public void deposit(int accountId, double amount) {
  }

  public void withdraw(int accountId, double amount) {
  }

  public void transfer(int fromAccountId, int toAccountId, double amount) {
  }

  public Account getAccount(int accountId) {
    return null;
  }

  public List<Transaction> getTransactions() {
    return transactions;
  }
}