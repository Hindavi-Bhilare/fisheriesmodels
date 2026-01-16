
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
@Table(name = "tbl_S01_erpRequirements", schema = "dbo", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblS01ErpRequirements extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl00Applications tbl00Applications;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Tbl00TreeMenuMaster tbl00TreeMenuMaster;

	private Tbl01Usermaster tbl01Usermaster;

	private String yearCode;

	private String logNo;

	private Integer runningNo;

	private String requirement;

	private Date date;

	private String developmentInstructions;

	private String allottedTo;

	private Date allotedDate;

	private Date completedDate;

	private String remarks;

	private String clientId;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private TblC001FileLocation tblC001FileLocation;

	public TblS01ErpRequirements() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblS01ErpRequirements(int id) {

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
	@JoinColumn(name = "applicationId", nullable = false)
	public Tbl00Applications getTbl00Applications() {

		return tbl00Applications;
	}

	public void setTbl00Applications(Tbl00Applications tbl00Applications) {

		this.tbl00Applications = tbl00Applications;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantUnitId", nullable = false)
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "treeMenuId")
	public Tbl00TreeMenuMaster getTbl00TreeMenuMaster() {

		return tbl00TreeMenuMaster;
	}

	public void setTbl00TreeMenuMaster(Tbl00TreeMenuMaster tbl00TreeMenuMaster) {

		this.tbl00TreeMenuMaster = tbl00TreeMenuMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "userId", nullable = false)
	public Tbl01Usermaster getTbl01Usermaster() {

		return tbl01Usermaster;
	}

	public void setTbl01Usermaster(Tbl01Usermaster tbl01Usermaster) {

		this.tbl01Usermaster = tbl01Usermaster;
	}

	@Column(name = "yearCode", nullable = false)
	public String getYearCode() {

		return yearCode;
	}

	public void setYearCode(String yearCode) {

		this.yearCode = yearCode;
	}

	@Column(name = "logNo", nullable = false)
	public String getLogNo() {

		return logNo;
	}

	public void setLogNo(String logNo) {

		this.logNo = logNo;
	}

	@Column(name = "runningNo", nullable = false)
	public Integer getRunningNo() {

		return runningNo;
	}

	public void setRunningNo(Integer runningNo) {

		this.runningNo = runningNo;
	}

	@Column(name = "requirement", nullable = false)
	public String getRequirement() {

		return requirement;
	}

	public void setRequirement(String requirement) {

		this.requirement = requirement;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "date", length = 10, nullable = false)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@Column(name = "developmentInstructions")
	public String getDevelopmentInstructions() {

		return developmentInstructions;
	}

	public void setDevelopmentInstructions(String developmentInstructions) {

		this.developmentInstructions = developmentInstructions;
	}

	@Column(name = "allottedTo")
	public String getAllottedTo() {

		return allottedTo;
	}

	public void setAllottedTo(String allottedTo) {

		this.allottedTo = allottedTo;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "allotedDate", length = 10)
	public Date getAllotedDate() {

		return allotedDate;
	}

	public void setAllotedDate(Date allotedDate) {

		this.allotedDate = allotedDate;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "completedDate", length = 10)
	public Date getCompletedDate() {

		return completedDate;
	}

	public void setCompletedDate(Date completedDate) {

		this.completedDate = completedDate;
	}

	@Column(name = "remarks")
	public String getRemarks() {

		return remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return this.clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

	@Column(name = "createdBy", length = 50)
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

	@Column(name = "modifiedBy", length = 50)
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "documentId")
	public TblC001FileLocation getTblC001FileLocation() {

		return tblC001FileLocation;
	}

	public void setTblC001FileLocation(TblC001FileLocation tblC001FileLocation) {

		this.tblC001FileLocation = tblC001FileLocation;
	}

}
