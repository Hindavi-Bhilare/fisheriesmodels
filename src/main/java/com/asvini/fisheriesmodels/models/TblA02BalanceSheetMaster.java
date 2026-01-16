
package com.asvini.fisheriesmodels.models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@Entity
@Table(name = "tbl_A02_balanceSheetMaster", schema = "accounts_s", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblA02BalanceSheetMaster extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02Company tbl02Company;

	private Integer printSequence;

	private String schedule;

	private TblA03AccountsGroupMaster tblA03AccountsGroupMaster;

	private TblA01BalanceSheetGroupMaster tblA01BalanceSheetGroupMaster;

	private String name;

	private String short_;

	private String type;

	private String subType;

	private Boolean active;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private Boolean debitBalance;

	private Boolean creditBalance;

	private Boolean getopeningBalance;

	private Boolean getclosingBalance;

	private Boolean printInSummary;

	private Boolean printInSchedule;

	private String dividedBy;

	private Double printSeq;

	public TblA02BalanceSheetMaster() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblA02BalanceSheetMaster(int id) {

		super();
		this.id = id;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", unique = true, nullable = false)
	public int getId() {

		return id;
	}

	public void setId(int id) {

		this.id = id;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyId")
	public Tbl02Company getTbl02Company() {

		return tbl02Company;
	}

	public void setTbl02Company(Tbl02Company tbl02Company) {

		this.tbl02Company = tbl02Company;
	}

	@Column(name = "printSequence")
	public Integer getPrintSequence() {

		return printSequence;
	}

	public void setPrintSequence(Integer printSequence) {

		this.printSequence = printSequence;
	}

	@Column(name = "schedule")
	public String getSchedule() {

		return schedule;
	}

	public void setSchedule(String schedule) {

		this.schedule = schedule;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountsGroupMasterId")
	public TblA03AccountsGroupMaster getTblA03AccountsGroupMaster() {

		return tblA03AccountsGroupMaster;
	}

	public void setTblA03AccountsGroupMaster(TblA03AccountsGroupMaster tblA03AccountsGroupMaster) {

		this.tblA03AccountsGroupMaster = tblA03AccountsGroupMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "balanceSheetGroupMasterId")
	public TblA01BalanceSheetGroupMaster getTblA01BalanceSheetGroupMaster() {

		return tblA01BalanceSheetGroupMaster;
	}

	public void setTblA01BalanceSheetGroupMaster(TblA01BalanceSheetGroupMaster tblA01BalanceSheetGroupMaster) {

		this.tblA01BalanceSheetGroupMaster = tblA01BalanceSheetGroupMaster;
	}

	@Column(name = "name", nullable = false)
	public String getName() {

		return name;
	}

	public void setName(String name) {

		this.name = name;
	}

	@Column(name = "short", nullable = false)
	public String getShort_() {

		return short_;
	}

	public void setShort_(String short_) {

		this.short_ = short_;
	}

	@Column(name = "type")
	public String getType() {

		return type;
	}

	public void setType(String type) {

		this.type = type;
	}

	@Column(name = "subType")
	public String getSubType() {

		return subType;
	}

	public void setSubType(String subType) {

		this.subType = subType;
	}

	@Column(name = "active", nullable = false)
	public Boolean getActive() {

		return active;
	}

	public void setActive(Boolean active) {

		this.active = active;
	}

	@Column(name = "createdBy", length = 250)
	public String getCreatedBy() {

		return createdBy;
	}

	public void setCreatedBy(String createdBy) {

		this.createdBy = createdBy;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "createdDate", length = 10)
	public Date getCreatedDate() {

		return createdDate;
	}

	public void setCreatedDate(Date createdDate) {

		this.createdDate = createdDate;
	}

	@Column(name = "modifiedBy", length = 250)
	public String getModifiedBy() {

		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {

		this.modifiedBy = modifiedBy;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "modifiedDate", length = 10)
	public Date getModifiedDate() {

		return modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {

		this.modifiedDate = modifiedDate;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

	@Column(name = "debitBalance")
	public Boolean getDebitBalance() {

		return debitBalance;
	}

	public void setDebitBalance(Boolean debitBalance) {

		this.debitBalance = debitBalance;
	}

	@Column(name = "creditBalance")
	public Boolean getCreditBalance() {

		return creditBalance;
	}

	public void setCreditBalance(Boolean creditBalance) {

		this.creditBalance = creditBalance;
	}

	@Column(name = "getopeningBalance")
	public Boolean getGetopeningBalance() {

		return getopeningBalance;
	}

	public void setGetopeningBalance(Boolean getopeningBalance) {

		this.getopeningBalance = getopeningBalance;
	}

	@Column(name = "getclosingBalance")
	public Boolean getGetclosingBalance() {

		return getclosingBalance;
	}

	public void setGetclosingBalance(Boolean getclosingBalance) {

		this.getclosingBalance = getclosingBalance;
	}

	@Column(name = "printInSummary")
	public Boolean getPrintInSummary() {

		return printInSummary;
	}

	public void setPrintInSummary(Boolean printInSummary) {

		this.printInSummary = printInSummary;
	}

	@Column(name = "printInSchedule")
	public Boolean getPrintInSchedule() {

		return printInSchedule;
	}

	public void setPrintInSchedule(Boolean printInSchedule) {

		this.printInSchedule = printInSchedule;
	}

	@Column(name = "dividedBy")
	public String getDividedBy() {

		return dividedBy;
	}

	public void setDividedBy(String dividedBy) {

		this.dividedBy = dividedBy;
	}

	@Column(name = "printSeq")
	public Double getPrintSeq() {

		return printSeq;
	}

	public void setPrintSeq(Double printSeq) {

		this.printSeq = printSeq;
	}

}
