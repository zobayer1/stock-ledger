package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.Account;
import com.zobayer.stock.util.globals.AccountStatus;
import com.zobayer.stock.util.globals.ActivityAction;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 9/4/2015
 * Time: 2:59 PM
 */
@Entity
@Table(name="ACTIVITY_ACCOUNTS")
public class ActivityAccount implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ACTIVITY_ID")
    private Long activityId;

    @Column(name="ACCOUNT_ID")
    private Long accountId;

    @Column(name="ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name="ACCOUNT_DETAILS")
    private String accountDetails;

    @Enumerated(EnumType.STRING)
    @Column(name="ACCOUNT_STATUS")
    private AccountStatus accountStatus;

    @Column(name="CREATE_USER")
    private Long createUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="CREATE_TIME")
    private Date createTime;

    @Column(name="ACCOUNT_VERSION")
    private Long version;

    @Column(name="ACTIVITY_USER")
    private Long activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name="ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityAccount() {}

    public ActivityAccount(Account account) {
        accountId = account.getId();
        accountNumber = account.getAccountNumber();
        accountDetails = account.getAccountDetails();
        accountStatus = account.getAccountStatus();
        createUser = account.getCreateUser().getId();
        createTime = account.getCreateTime();
        version = account.getVersion();
    }

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public Long getAccountId() {
        return accountId;
    }

    public void setAccountId(Long accountId) {
        this.accountId = accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountDetails() {
        return accountDetails;
    }

    public void setAccountDetails(String accountDetails) {
        this.accountDetails = accountDetails;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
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

    public ActivityAction getActivityAction() {
        return activityAction;
    }

    public void setActivityAction(ActivityAction activityAction) {
        this.activityAction = activityAction;
    }
}
