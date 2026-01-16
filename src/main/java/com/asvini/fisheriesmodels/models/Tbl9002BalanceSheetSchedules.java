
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
@Table(name = "tbl_9002_balanceSheetSchedules", schema = "accounts_s", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl9002BalanceSheetSchedules extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02Company tbl02Company;

	private Tbl02CompanyPlant tbl02CompanyPlant;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private TblA02BalanceSheetMaster tblA02BalanceSheetMaster;

	private TblA03AccountsGroupMaster tblA03AccountsGroupMaster;

	private TblA03AccountsMaster tblA03AccountsMaster;

	private String yearcode;

	private String period;

	private Date date;

	private String schedule;

	private String name;

	private String type;

	private Double amount;

	private Double debit;

	private Double credit;

	private Double closeDebit;

	private Double closeCredit;

	private String accountCode;

	private String accountName;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public Tbl9002BalanceSheetSchedules() {

		super();
		// TODO Auto-generated constructor stub
	}

	public Tbl9002BalanceSheetSchedules(int id) {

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
	@JoinColumn(name = "companyId", nullable = false)
	public Tbl02Company getTbl02Company() {

		return tbl02Company;
	}

	public void setTbl02Company(Tbl02Company tbl02Company) {

		this.tbl02Company = tbl02Company;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantId", nullable = false)
	public Tbl02CompanyPlant getTbl02CompanyPlant() {

		return tbl02CompanyPlant;
	}

	public void setTbl02CompanyPlant(Tbl02CompanyPlant tbl02CompanyPlant) {

		this.tbl02CompanyPlant = tbl02CompanyPlant;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantUnitId")
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "balanceSheetMasterId")
	public TblA02BalanceSheetMaster getTblA02BalanceSheetMaster() {

		return tblA02BalanceSheetMaster;
	}

	public void setTblA02BalanceSheetMaster(TblA02BalanceSheetMaster tblA02BalanceSheetMaster) {

		this.tblA02BalanceSheetMaster = tblA02BalanceSheetMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountsGroupId")
	public TblA03AccountsGroupMaster getTblA03AccountsGroupMaster() {

		return tblA03AccountsGroupMaster;
	}

	public void setTblA03AccountsGroupMaster(TblA03AccountsGroupMaster tblA03AccountsGroupMaster) {

		this.tblA03AccountsGroupMaster = tblA03AccountsGroupMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountMasterId", nullable = false)
	public TblA03AccountsMaster getTblA03AccountsMaster() {

		return tblA03AccountsMaster;
	}

	public void setTblA03AccountsMaster(TblA03AccountsMaster tblA03AccountsMaster) {

		this.tblA03AccountsMaster = tblA03AccountsMaster;
	}

	@Column(name = "yearcode", nullable = false)
	public String getYearcode() {

		return yearcode;
	}

	public void setYearcode(String yearcode) {

		this.yearcode = yearcode;
	}

	@Column(name = "period", nullable = false)
	public String getPeriod() {

		return period;
	}

	public void setPeriod(String period) {

		this.period = period;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "date", length = 10)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@Column(name = "schedule")
	public String getSchedule() {

		return schedule;
	}

	public void setSchedule(String schedule) {

		this.schedule = schedule;
	}

	@Column(name = "name")
	public String getName() {

		return name;
	}

	public void setName(String name) {

		this.name = name;
	}

	@Column(name = "type")
	public String getType() {

		return type;
	}

	public void setType(String type) {

		this.type = type;
	}

	@Column(name = "amount")
	public Double getAmount() {

		return amount;
	}

	public void setAmount(Double amount) {

		this.amount = amount;
	}

	@Column(name = "debit")
	public Double getDebit() {

		return debit;
	}

	public void setDebit(Double debit) {

		this.debit = debit;
	}

	@Column(name = "credit")
	public Double getCredit() {

		return credit;
	}

	public void setCredit(Double credit) {

		this.credit = credit;
	}

	@Column(name = "closeDebit")
	public Double getCloseDebit() {

		return closeDebit;
	}

	public void setCloseDebit(Double closeDebit) {

		this.closeDebit = closeDebit;
	}

	@Column(name = "closeCredit")
	public Double getCloseCredit() {

		return closeCredit;
	}

	public void setCloseCredit(Double closeCredit) {

		this.closeCredit = closeCredit;
	}

	@Column(name = "accountCode")
	public String getAccountCode() {

		return accountCode;
	}

	public void setAccountCode(String accountCode) {

		this.accountCode = accountCode;
	}

	@Column(name = "accountName")
	public String getAccountName() {

		return accountName;
	}

	public void setAccountName(String accountName) {

		this.accountName = accountName;
	}

	@Column(name = "remarks")
	public String getRemarks() {

		return this.remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
	}

	@Column(name = "createdBy", length = 250)
	public String getCreatedBy() {

		return this.createdBy;
	}

	public void setCreatedBy(String createdBy) {

		this.createdBy = createdBy;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "createdDate", length = 10)
	public Date getCreatedDate() {

		return this.createdDate;
	}

	public void setCreatedDate(Date createdDate) {

		this.createdDate = createdDate;
	}

	@Column(name = "modifiedBy", length = 250)
	public String getModifiedBy() {

		return this.modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {

		this.modifiedBy = modifiedBy;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "modifiedDate", length = 10)
	public Date getModifiedDate() {

		return this.modifiedDate;
	}

	public void setModifiedDate(Date modifiedDate) {

		this.modifiedDate = modifiedDate;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return this.clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

}
