package com.zobayer.stock.web.dto;

import com.zobayer.stock.core.entities.Ledger;
import com.zobayer.stock.util.globals.LedgerStatus;
import org.hibernate.validator.constraints.NotEmpty;

import javax.validation.constraints.NotNull;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 1/4/2016
 * Time: 10:18 PM
 */
public class LedgerDto {

    private Long id;

    @NotNull
    @NotEmpty
    private String ledgerName;

    private String ledgerDetails;

    private LedgerStatus ledgerStatus;

    private Date createTime;

    public LedgerDto() {}

    public LedgerDto(Ledger ledger) {
        id = ledger.getId();
        ledgerName = ledger.getLedgerName();
        ledgerDetails = ledger.getLedgerDetails();
        ledgerStatus = ledger.getLedgerStatus();
        createTime = ledger.getCreateTime();
    }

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

    public Date getCreateTime() {
        return createTime;
    }

    public void setCreateTime(Date createTime) {
        this.createTime = createTime;
    }

    public Ledger toLedger() {
        Ledger ledger = new Ledger();
        ledger.setId(id);
        ledger.setLedgerName(ledgerName);
        ledger.setLedgerDetails(ledgerDetails);
        return ledger;
    }
}
