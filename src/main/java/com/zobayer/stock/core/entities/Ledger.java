package com.zobayer.stock.core.entities;

import com.zobayer.stock.util.globals.LedgerStatus;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 11/11/2015
 * Time: 4:23 AM
 */
@Entity
@Table(name = "LEDGERS")
public class Ledger implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "LEDGER_NAME")
    private String ledgerName;

    @Column(name = "LEDGER_DETAILS")
    private String ledgerDetails;

    @Enumerated(EnumType.STRING)
    @Column(name = "LEDGER_STATUS")
    private LedgerStatus ledgerStatus;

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
