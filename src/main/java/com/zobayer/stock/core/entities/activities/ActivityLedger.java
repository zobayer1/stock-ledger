package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.Ledger;
import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.util.globals.ActivityAction;
import com.zobayer.stock.util.globals.LedgerStatus;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 11/11/2015
 * Time: 4:28 AM
 */
@Entity
@Table(name = "ACTIVITY_LEDGERS")
public class ActivityLedger implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACTIVITY_ID")
    private Long activityId;

    @Column(name = "LEDGER_ID")
    private Long ledgerId;

    @Column(name = "LEDGER_NAME")
    private String ledgerName;

    @Column(name = "LEDGER_DETAILS")
    private String ledgerDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "LEDGER_STATUS")
    private LedgerStatus ledgerStatus;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ACTIVITY_USER", referencedColumnName = "ID")
    private User activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityLedger() {}

    public ActivityLedger(Ledger ledger, User user, ActivityAction action) {
        ledgerId = ledger.getId();
        ledgerName = ledger.getLedgerName();
        ledgerDetails = ledger.getLedgerDetails();
        ledgerStatus = ledger.getLedgerStatus();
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

    public Long getLedgerId() {
        return ledgerId;
    }

    public void setLedgerId(Long ledgerId) {
        this.ledgerId = ledgerId;
    }

    public String getLedgerName() {
        return ledgerName;
    }

    public void setLedgerName(String ledgerName) {
        this.ledgerName = ledgerName;
    }

    public String getLedgerDetails() {
        return ledgerDetails;
    }

    public void setLedgerDetails(String ledgerDetails) {
        this.ledgerDetails = ledgerDetails;
    }

    public LedgerStatus getLedgerStatus() {
        return ledgerStatus;
    }

    public void setLedgerStatus(LedgerStatus ledgerStatus) {
        this.ledgerStatus = ledgerStatus;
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
