package com.zobayer.stock.core.entities;

import com.zobayer.stock.util.globals.LedgerStatus;

import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 11/11/2015
 * Time: 4:23 AM
 */
public class Ledger implements Serializable {
    private Long id;

    private String ledgerName;

    private String ledgerDesc;

    private LedgerStatus ledgerStatus;

    private User createUser;

    private Date createDate;

    private Long version;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
}
