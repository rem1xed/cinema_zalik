package model;

import model.enums.TransactionType;

import java.time.LocalDate;

public class Transaction {
    private LocalDate date;
    private Integer sum;
    private TransactionType type;

    public Transaction (LocalDate date, Integer sum, TransactionType type) {
        this.date = date;
        this.sum = sum;
        this.type = type;
    }
}
