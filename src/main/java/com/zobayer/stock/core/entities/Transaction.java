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
@Table(name="TRANSACTIONS")
public class Transaction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ID")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name="TRANSACTION_ACCOUNT", referencedColumnName="ID")
    private Account transactionAccount;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="TRANSACTION_DATE")
    private Date transactionDate;

    @Column(name="TRANSACTION_AMOUNT")
    private Double transactionAmount;

    @Enumerated(EnumType.STRING)
    @Column(name="TRANSACTION_TYPE")
    private TransactionType transactionType;

    @Column(name="TRANSACTION_DESC")
    private String transactionDescription;

    @Column(name="SHARE_COUNT")
    private Long shareCount;

    @ManyToOne(optional = false)
    @JoinColumn(name="SHARE_COMPANY", referencedColumnName="ID")
    private Company shareCompany;

    @Column(name="TRANSACTION_NOTE")
    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(name="TRANSACTION_STATUS")
    private TransactionStatus transactionStatus;

    @ManyToOne(optional = false)
    @JoinColumn(name="CREATE_USER", referencedColumnName="ID")
    private User createUser;

    @Column(name="CREATE_TIME")
    @Temporal(TemporalType.TIMESTAMP)
    private Date createTime;

    @Version
    @Column(name="INTERNAL_VERSION")
    private Long version;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(Double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public String getTransactionDescription() {
        return transactionDescription;
    }

    public void setTransactionDescription(String transactionDescription) {
        this.transactionDescription = transactionDescription;
    }

    public Long getShareCount() {
        return shareCount;
    }

    public void setShareCount(Long shareCount) {
        this.shareCount = shareCount;
    }

    public Company getShareCompany() {
        return shareCompany;
    }

    public void setShareCompany(Company shareCompany) {
        this.shareCompany = shareCompany;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public TransactionStatus getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(TransactionStatus status) {
        this.transactionStatus = status;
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
