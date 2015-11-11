package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.Account;
import com.zobayer.stock.core.entities.User;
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
@Table(name = "ACTIVITY_ACCOUNTS")
public class ActivityAccount implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACTIVITY_ID")
    private Long activityId;

    @Column(name = "ACCOUNT_ID")
    private Long accountId;

    @Column(name = "ACCOUNT_NUMBER")
    private String accountNumber;

    @Column(name = "ACCOUNT_DETAILS")
    private String accountDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "ACCOUNT_STATUS")
    private AccountStatus accountStatus;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ACTIVITY_USER", referencedColumnName = "ID")
    private User activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityAccount() {}

    public ActivityAccount(Account account, User user, ActivityAction action) {
        accountId = account.getId();
        accountNumber = account.getAccountNumber();
        accountDetails = account.getAccountDetails();
        accountStatus = account.getAccountStatus();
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
