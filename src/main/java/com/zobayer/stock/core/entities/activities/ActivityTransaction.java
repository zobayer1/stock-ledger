package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.Transaction;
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
@Table(name="ACTIVITY_TRANSACTIONS")
public class ActivityTransaction implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ACTIVITY_ID")
    private Long activityId;

    @Column(name="TRANSACTION_ID")
    private Long transactionId;

    @Column(name="TRANSACTION_ACCOUNT")
    private Long transactionAccount;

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

    @Column(name="SHARE_COMPANY")
    private Long shareCompany;

    @Column(name="TRANSACTION_NOTE")
    private String remarks;

    @Enumerated(EnumType.STRING)
    @Column(name="TRANSACTION_STATUS")
    private TransactionStatus transactionStatus;

    @Column(name="CREATE_USER")
    private Long createUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="CREATE_TIME")
    private Date createTime;

    @Column(name="TRANSACTION_VERSION")
    private Long version;

    @Column(name="ACTIVITY_USER")
    private Long activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name="ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityTransaction() {}

    public ActivityTransaction(Transaction transaction) {
        transactionId = transaction.getId();
        transactionAccount = transaction.getTransactionAccount().getId();
        transactionDate = transaction.getTransactionDate();
        transactionAmount = transaction.getTransactionAmount();
        transactionType = transaction.getTransactionType();
        transactionDescription = transaction.getTransactionDescription();
        remarks = transaction.getRemarks();
        transactionStatus = transaction.getTransactionStatus();
        shareCompany = transaction.getShareCompany().getId();
        shareCount = transaction.getShareCount();
        createUser = transaction.getCreateUser().getId();
        createTime = transaction.getCreateTime();
        version = transaction.getVersion();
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

    public Long getShareCompany() {
        return shareCompany;
    }

    public void setShareCompany(Long shareCompany) {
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

    public Long getCreateUser() {
        return createUser;
    }

    public void setCreateUser(Long createUser) {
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

    public Long getActivityUser() {
        return activityUser;
    }

    public void setActivityUser(Long activityUser) {
        this.activityUser = activityUser;
    }

    public Date getActivityTime() {
        return activityTime;
    }

    public void setActivityTime(Date activityTime) {
        this.activityTime = activityTime;
    }

    public ActivityAction getAction() {
        return activityAction;
    }

    public void setAction(ActivityAction activityAction) {
        this.activityAction = activityAction;
    }
}
