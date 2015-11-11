package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.Company;
import com.zobayer.stock.core.entities.User;
import com.zobayer.stock.util.globals.ActivityAction;
import com.zobayer.stock.util.globals.CompanyStatus;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

/**
 * Author: Zobayer
 * Date: 9/4/2015
 * Time: 2:59 PM
 */
@Entity
@Table(name = "ACTIVITY_COMPANIES")
public class ActivityCompany implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ACTIVITY_ID")
    private Long activityId;

    @Column(name = "COMPANY_ID")
    private Long companyId;

    @Column(name = "COMPANY_NAME")
    private String companyName;

    @Column(name = "COMPANY_CODE")
    private String companyCode;

    @Enumerated(EnumType.STRING)
    @Column(name = "COMPANY_STATUS")
    private CompanyStatus companyStatus;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ACTIVITY_USER", referencedColumnName = "ID")
    private User activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name = "ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityCompany() {}

    public ActivityCompany(Company company, User user, ActivityAction action) {
        companyId = company.getId();
        companyName = company.getCompanyName();
        companyCode = company.getCompanyCode();
        companyStatus = company.getCompanyStatus();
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

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyCode() {
        return companyCode;
    }

    public void setCompanyCode(String companyCode) {
        this.companyCode = companyCode;
    }

    public CompanyStatus getCompanyStatus() {
        return companyStatus;
    }

    public void setCompanyStatus(CompanyStatus companyStatus) {
        this.companyStatus = companyStatus;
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
