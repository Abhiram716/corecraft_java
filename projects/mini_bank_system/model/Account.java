package projects.mini_bank_system.model;

import java.util.UUID;

import projects.mini_bank_system.exception.InsufficientBalanceException;

public class Account {
  private final String accountId;
  private String name;
  private double balance;

  public Account(String name, double initialBalance) {
    this.accountId = UUID.randomUUID().toString();
    this.balance = validateInitialBalance(initialBalance);
    this.name = validateName(name);
  }

  public void deposit(double amount) throws IllegalArgumentException {
    validateDeposit(amount);
    this.balance += amount;

  }

  public void withdraw(double amount) throws InsufficientBalanceException, IllegalArgumentException {
    validateWithdrawl(amount);
    this.balance -= amount;
  }

  private String validateName(String name) throws IllegalArgumentException {
    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Name cannot be null or empty");
    }
    return name.trim();
  }

  private double validateInitialBalance(double initialBalance) throws IllegalArgumentException {
    if (initialBalance < 0) {
      throw new IllegalArgumentException("Initial balance cannot be negative");
    }

    return initialBalance;
  }

  private void validateWithdrawl (double amount) throws IllegalArgumentException, InsufficientBalanceException {
    if (amount <= 0)
      throw new IllegalArgumentException("Withdrawal amount must be greater than zero");

    if (amount > this.balance) {
      throw new InsufficientBalanceException("Your account does not have sufficient funds");
    }

  }

  protected void validateDeposit(double amount) throws IllegalArgumentException{
    if (amount <= 0) {
      throw new IllegalArgumentException("Deposit amount must be greater than zero");
    }
  }
  

  public String getAccountId() {
    return accountId;
  }

  public double getBalance() {
    return balance;
  }

  public String getName() {
    return name;
  }

}
