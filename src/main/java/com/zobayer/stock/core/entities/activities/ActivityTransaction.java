package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.*;
import com.zobayer.stock.util.globals.ActivityAction;
import com.zobayer.stock.util.globals.TransactionStatus;
import com.zobayer.stock.util.globals.TransactionType;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 9/4/2015
 * Time: 2:59 PM
 */
@Entity
@Table(name = "ACTIVITY_TRANSACTIONS")
public class ActivityTransaction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACTIVITY_ID")
    private Long activityId;

    @Column(name = "TRANSACTION_ID")
    private Long transactionId;

    @Column(name = "TRANSACTION_LEDGER")
    private Long transactionLedger;

    @Column(name = "TRANSACTION_ACCOUNT")
    private Long transactionAccount;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "TRANSACTION_DATE")
    private Date transactionDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANSACTION_TYPE")
    private TransactionType transactionType;

    @Column(name = "TRANSACTION_OTHER_DESC")
    private String transactionOtherDesc;

    @Column(name = "TRANSACTION_OTHER_AMOUNT")
    private Double transactionOtherAmount;

    @Column(name = "TRANSACTION_STOCK_COMPANY")
    private Long transactionStockCompany;

    @Column(name = "TRANSACTION_STOCK_AMOUNT")
    private Long transactionStockAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANSACTION_STATUS")
    private TransactionStatus transactionStatus;

    @Column(name = "TRANSACTION_NOTE")
    private String transactionNote;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ACTIVITY_USER", referencedColumnName = "ID")
    private User activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityTransaction() {}

    public ActivityTransaction(Transaction transaction, User user, ActivityAction action) {
        transactionId = transaction.getId();
        transactionLedger = transaction.getTransactionLedger().getId();
        transactionAccount = transaction.getTransactionAccount().getId();
        transactionDate = transaction.getTransactionDate();
        transactionType = transaction.getTransactionType();
        transactionOtherDesc = transaction.getTransactionOtherDesc();
        transactionOtherAmount = transaction.getTransactionOtherAmount();
        if(transaction.getTransactionStockCompany() != null) {
            transactionStockCompany = transaction.getTransactionStockCompany().getId();
        }
        transactionStockAmount = transaction.getTransactionStockAmount();
        transactionStatus = transaction.getTransactionStatus();
        transactionNote = transaction.getTransactionNote();
        activityUser = user;
        activityTime = new Date();
        activityAction = action;
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Long getTransactionLedger() {
        return transactionLedger;
    }

    public void setTransactionLedger(Long transactionLedger) {
        this.transactionLedger = transactionLedger;
    }

    public Long getTransactionAccount() {
        return transactionAccount;
    }

    public void setTransactionAccount(Long transactionAccount) {
        this.transactionAccount = transactionAccount;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public String getTransactionOtherDesc() {
        return transactionOtherDesc;
    }

    public void setTransactionOtherDesc(String transactionOtherDesc) {
        this.transactionOtherDesc = transactionOtherDesc;
    }

    public Double getTransactionOtherAmount() {
        return transactionOtherAmount;
    }

    public void setTransactionOtherAmount(Double transactionOtherAmount) {
        this.transactionOtherAmount = transactionOtherAmount;
    }

    public Long getTransactionStockCompany() {
        return transactionStockCompany;
    }

    public void setTransactionStockCompany(Long transactionStockCompany) {
        this.transactionStockCompany = transactionStockCompany;
    }

    public Long getTransactionStockAmount() {
        return transactionStockAmount;
    }

    public void setTransactionStockAmount(Long transactionStockAmount) {
        this.transactionStockAmount = transactionStockAmount;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public String getTransactionNote() {
        return transactionNote;
    }

    public void setTransactionNote(String transactionNote) {
        this.transactionNote = transactionNote;
    }

    public User getActivityUser() {
        return activityUser;
    }

    public void setActivityUser(User activityUser) {
        this.activityUser = activityUser;
    }

    public Date getActivityTime() {
        return activityTime;
    }

    public void setActivityTime(Date activityTime) {
        this.activityTime = activityTime;
    }

    public ActivityAction getActivityAction() {
        return activityAction;
    }

    public void setActivityAction(ActivityAction activityAction) {
        this.activityAction = activityAction;
    }
}
