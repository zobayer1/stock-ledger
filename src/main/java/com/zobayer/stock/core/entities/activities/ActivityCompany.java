package com.zobayer.stock.core.entities.activities;

import com.zobayer.stock.core.entities.Company;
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
@Table(name="ACTIVITY_COMPANIES")
public class ActivityCompany implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="ACTIVITY_ID")
    private Long activityId;

    @Column(name="COMPANY_ID")
    private Long companyId;

    @Column(name="COMPANY_NAME")
    private String companyName;

    @Column(name="COMPANY_CODE")
    private String companyCode;

    @Enumerated(EnumType.STRING)
    @Column(name="COMPANY_STATUS")
    private CompanyStatus companyStatus;

    @Column(name="CREATE_USER")
    private Long createUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="CREATE_TIME")
    private Date createTime;

    @Column(name="COMPANY_VERSION")
    private Long version;

    @Column(name="ACTIVITY_USER")
    private Long activityUser;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name="ACTIVITY_TIME")
    private Date activityTime;

    @Enumerated(EnumType.STRING)
    @Column(name="ACTIVITY_ACTION")
    private ActivityAction activityAction;

    public ActivityCompany() {}

    public ActivityCompany(Company company) {
        companyId = company.getId();
        companyName = company.getCompanyName();
        companyCode = company.getCompanyCode();
        companyStatus = company.getCompanyStatus();
        createUser = company.getCreateUser().getId();
        createTime = company.getCreateTime();
        version = company.getVersion();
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

    public void setCompanyStatus(CompanyStatus status) {
        this.companyStatus = status;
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
