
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
@Table(name = "tbl_9000_rodtepEscriptMaster", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl9000RodtepEscriptMaster extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02Company tbl02Company;

	private Tbl02CompanyPlant tbl02CompanyPlant;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Integer runningNo;

	private String yearCode;

	private String logNo;

	private Date date;

	private String escriptNumber;

	private Date escriptDate;

	private Double scriptAmount;

	private Double invoicedAmount;

	private Double balanceAmount;

	private TblF001FishFileLocation tblF001FishFileLocation;

	private String remarks;

	private Tbl01CurrencyMaster tbl01CurrencyMaster;

	private Double currencyAmount;

	private Boolean approved;

	private Tbl01Usermaster tbl01Usermaster;

	private Double rodTepSoldPercentage;

	private Double rodTepSalesAmount;

	private Date approvedDate;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public Tbl9000RodtepEscriptMaster(int id) {

		super();
		this.id = id;
	}

	public Tbl9000RodtepEscriptMaster() {

		super();
		// TODO Auto-generated constructor stub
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantId")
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

	@Column(name = "runningNo")
	public Integer getRunningNo() {

		return runningNo;
	}

	public void setRunningNo(Integer runningNo) {

		this.runningNo = runningNo;
	}

	@Column(name = "yearCode")
	public String getYearCode() {

		return yearCode;
	}

	public void setYearCode(String yearCode) {

		this.yearCode = yearCode;
	}

	@Column(name = "logNo")
	public String getLogNo() {

		return logNo;
	}

	public void setLogNo(String logNo) {

		this.logNo = logNo;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "date", length = 10)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@Column(name = "escriptNumber")

	public String getEscriptNumber() {

		return escriptNumber;
	}

	public void setEscriptNumber(String escriptNumber) {

		this.escriptNumber = escriptNumber;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "escriptDate", length = 10)
	public Date getEscriptDate() {

		return escriptDate;
	}

	public void setEscriptDate(Date escriptDate) {

		this.escriptDate = escriptDate;
	}

	@Column(name = "scriptAmount", precision = 12)
	public Double getScriptAmount() {

		return scriptAmount;
	}

	public void setScriptAmount(Double scriptAmount) {

		this.scriptAmount = scriptAmount;
	}

	@Column(name = "invoicedAmount", precision = 12)
	public Double getInvoicedAmount() {

		return invoicedAmount;
	}

	public void setInvoicedAmount(Double invoicedAmount) {

		this.invoicedAmount = invoicedAmount;
	}

	@Column(name = "balanceAmount", precision = 12)
	public Double getBalanceAmount() {

		return balanceAmount;
	}

	public void setBalanceAmount(Double balanceAmount) {

		this.balanceAmount = balanceAmount;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "documentId")
	public TblF001FishFileLocation getTblF001FishFileLocation() {

		return tblF001FishFileLocation;
	}

	public void setTblF001FishFileLocation(TblF001FishFileLocation tblF001FishFileLocation) {

		this.tblF001FishFileLocation = tblF001FishFileLocation;
	}

	@Column(name = "remarks")
	public String getRemarks() {

		return remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "currencyId")
	public Tbl01CurrencyMaster getTbl01CurrencyMaster() {

		return tbl01CurrencyMaster;
	}

	public void setTbl01CurrencyMaster(Tbl01CurrencyMaster tbl01CurrencyMaster) {

		this.tbl01CurrencyMaster = tbl01CurrencyMaster;
	}

	@Column(name = "currencyAmount", precision = 12)
	public Double getCurrencyAmount() {

		return currencyAmount;
	}

	public void setCurrencyAmount(Double currencyAmount) {

		this.currencyAmount = currencyAmount;
	}

	@Column(name = "approved")
	public Boolean getApproved() {

		return approved;
	}

	public void setApproved(Boolean approved) {

		this.approved = approved;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "approvedById")
	public Tbl01Usermaster getTbl01Usermaster() {

		return tbl01Usermaster;
	}

	public void setTbl01Usermaster(Tbl01Usermaster tbl01Usermaster) {

		this.tbl01Usermaster = tbl01Usermaster;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "approvedDate", length = 10)
	public Date getApprovedDate() {

		return approvedDate;
	}

	public void setApprovedDate(Date approvedDate) {

		this.approvedDate = approvedDate;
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

	@Column(name = "rodTepSoldPercentage")
	public Double getRodTepSoldPercentage() {

		return rodTepSoldPercentage;
	}

	public void setRodTepSoldPercentage(Double rodTepSoldPercentage) {

		this.rodTepSoldPercentage = rodTepSoldPercentage;
	}

	@Column(name = "rodTepSalesAmount")
	public Double getRodTepSalesAmount() {

		return rodTepSalesAmount;
	}

	public void setRodTepSalesAmount(Double rodTepSalesAmount) {

		this.rodTepSalesAmount = rodTepSalesAmount;
	}

}
