package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.util.globals.ActivityAction;
import com.zobayer.stock.util.globals.LedgerStatus;

import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 11/11/2015
 * Time: 4:28 AM
 */
public class ActivityLedger implements Serializable {
    private Long activityId;

    private Long ledgerId;

    private String ledgerName;

    private String ledgerDesc;

    private LedgerStatus ledgerStatus;

    private User createUser;

    private Date createDate;

    private Long version;

    private Long activityUser;

    private Date activityTime;

    private ActivityAction activityAction;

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

    public String getLedgerDesc() {
        return ledgerDesc;
    }

    public void setLedgerDesc(String ledgerDesc) {
        this.ledgerDesc = ledgerDesc;
    }

    public LedgerStatus getLedgerStatus() {
        return ledgerStatus;
    }

    public void setLedgerStatus(LedgerStatus ledgerStatus) {
        this.ledgerStatus = ledgerStatus;
    }

    public User getCreateUser() {
        return createUser;
    }

    public void setCreateUser(User createUser) {
        this.createUser = createUser;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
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
