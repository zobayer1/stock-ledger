package com.zobayer.stock.core.entities;

import com.zobayer.stock.util.globals.TransactionStatus;
import com.zobayer.stock.util.globals.TransactionType;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 8/28/2015
 * Time: 1:36 PM
 */
@Entity
@Table(name = "TRANSACTIONS")
public class Transaction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "TRANSACTION_LEDGER", referencedColumnName = "ID")
    private Ledger transactionLedger;

    @ManyToOne(optional = false)
    @JoinColumn(name = "TRANSACTION_ACCOUNT", referencedColumnName = "ID")
    private Account transactionAccount;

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

    @ManyToOne
    @JoinColumn(name = "TRANSACTION_STOCK_COMPANY", referencedColumnName = "ID")
    private Company transactionStockCompany;

    @Column(name = "TRANSACTION_STOCK_AMOUNT")
    private Long transactionStockAmount;

    @Enumerated(EnumType.STRING)
    @Column(name = "TRANSACTION_STATUS")
    private TransactionStatus transactionStatus;

    @Column(name = "TRANSACTION_NOTE")
    private String transactionNote;

    @ManyToOne(optional = false)
    @JoinColumn(name = "CREATE_USER", referencedColumnName = "ID")
    private User createUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CREATE_TIME")
    private Date createTime;

    @Version
    @Column(name = "INTERNAL_VERSION")
    private Long version;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Ledger getTransactionLedger() {
        return transactionLedger;
    }

    public void setTransactionLedger(Ledger transactionLedger) {
        this.transactionLedger = transactionLedger;
    }

    public Account getTransactionAccount() {
        return transactionAccount;
    }

    public void setTransactionAccount(Account transactionAccount) {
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

    public Company getTransactionStockCompany() {
        return transactionStockCompany;
    }

    public void setTransactionStockCompany(Company transactionStockCompany) {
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

    public User getCreateUser() {
        return createUser;
    }

    public void setCreateUser(User createUser) {
        this.createUser = createUser;
    }

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }
}
