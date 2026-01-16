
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
@Table(name = "tbl_1001_gradingCountWeightChecking", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl1001GradingCountWeightChecking extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Integer srlno;

	private String times;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private Date transDateTime;

	private Double beforeWeight;

	private Double beforeCount;

	private Double afterWeight;

	private Double afterCount;
	
	private Integer beforePcs;
	
	private Integer afterPcs;

	private Double yield;

	private Double bigPcsWeight;

	private Integer bigPcsCount;

	private Double smallPcsWeight;

	private Integer smallPcsCount;

	private Date date;

	private Tbl02ShiftMaster tbl02ShiftMaster;

	private String enteredBy;

	private TblP01HrDepartmentMaster tblP01HrDepartmentMaster;

	private Boolean qcFlag;
	
	private Double temprature;
	
	private TblS001SoakingProductionMaster tblS001SoakingProductionMaster;
	
	

	public Tbl1001GradingCountWeightChecking() {

		super();
		// TODO Auto-generated constructor stub
	}

	public Tbl1001GradingCountWeightChecking(int id) {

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
	@JoinColumn(name = "gradingCountWeightId", nullable = false)
	public Tbl1001GradingCountWeight getTbl1001GradingCountWeight() {

		return tbl1001GradingCountWeight;
	}

	public void setTbl1001GradingCountWeight(Tbl1001GradingCountWeight tbl1001GradingCountWeight) {

		this.tbl1001GradingCountWeight = tbl1001GradingCountWeight;
	}

	@Column(name = "srlno")
	public Integer getSrlno() {

		return srlno;
	}

	public void setSrlno(Integer srlno) {

		this.srlno = srlno;
	}

	@Column(name = "times")
	public String getTimes() {

		return times;
	}

	public void setTimes(String times) {

		this.times = times;
	}

	@Column(name = "remarks")
	public String getRemarks() {

		return remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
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

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "transDateTime", length = 10)
	public Date getTransDateTime() {

		return transDateTime;
	}

	public void setTransDateTime(Date transDateTime) {

		this.transDateTime = transDateTime;
	}

	@Column(name = "beforeWeight")
	public Double getBeforeWeight() {

		return beforeWeight;
	}

	public void setBeforeWeight(Double beforeWeight) {

		this.beforeWeight = beforeWeight;
	}

	@Column(name = "beforeCount")
	public Double getBeforeCount() {

		return beforeCount;
	}

	public void setBeforeCount(Double beforeCount) {

		this.beforeCount = beforeCount;
	}

	@Column(name = "afterWeight")
	public Double getAfterWeight() {

		return afterWeight;
	}

	public void setAfterWeight(Double afterWeight) {

		this.afterWeight = afterWeight;
	}

	@Column(name = "afterCount")
	public Double getAfterCount() {

		return afterCount;
	}

	public void setAfterCount(Double afterCount) {

		this.afterCount = afterCount;
	}

	@Column(name = "yield", precision = 2)
	public Double getYield() {

		return yield;
	}

	public void setYield(Double yield) {

		this.yield = yield;
	}

	@Column(name = "bigPcsWeight")
	public Double getBigPcsWeight() {

		return bigPcsWeight;
	}

	public void setBigPcsWeight(Double bigPcsWeight) {

		this.bigPcsWeight = bigPcsWeight;
	}

	@Column(name = "bigPcsCount")
	public Integer getBigPcsCount() {

		return bigPcsCount;
	}

	public void setBigPcsCount(Integer bigPcsCount) {

		this.bigPcsCount = bigPcsCount;
	}

	@Column(name = "smallPcsWeight")
	public Double getSmallPcsWeight() {

		return smallPcsWeight;
	}

	public void setSmallPcsWeight(Double smallPcsWeight) {

		this.smallPcsWeight = smallPcsWeight;
	}

	@Column(name = "smallPcsCount")
	public Integer getSmallPcsCount() {

		return smallPcsCount;
	}

	public void setSmallPcsCount(Integer smallPcsCount) {

		this.smallPcsCount = smallPcsCount;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "date", length = 10)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "shiftId", nullable = false)
	public Tbl02ShiftMaster getTbl02ShiftMaster() {

		return tbl02ShiftMaster;
	}

	public void setTbl02ShiftMaster(Tbl02ShiftMaster tbl02ShiftMaster) {

		this.tbl02ShiftMaster = tbl02ShiftMaster;
	}

	@Column(name = "enteredBy")
	public String getEnteredBy() {

		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {

		this.enteredBy = enteredBy;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "departmentId", nullable = false)
	public TblP01HrDepartmentMaster getTblP01HrDepartmentMaster() {

		return tblP01HrDepartmentMaster;
	}

	public void setTblP01HrDepartmentMaster(TblP01HrDepartmentMaster tblP01HrDepartmentMaster) {

		this.tblP01HrDepartmentMaster = tblP01HrDepartmentMaster;
	}

	@Column(name = "qcFlag")
	public Boolean getQcFlag() {

		return qcFlag;
	}

	public void setQcFlag(Boolean qcFlag) {

		this.qcFlag = qcFlag;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantUnitId", nullable = false)
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}
	@Column(name = "beforePcs")
	public Integer getBeforePcs() {
		return beforePcs;
	}
	
	public void setBeforePcs(Integer beforePcs) {
		this.beforePcs = beforePcs;
	}
	
	@Column(name = "afterPcs")
	public Integer getAfterPcs() {
		return afterPcs;
	}


	public void setAfterPcs(Integer afterPcs) {
		this.afterPcs = afterPcs;
	}
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "soakingProductionId")
	public TblS001SoakingProductionMaster getTblS001SoakingProductionMaster() {
		return tblS001SoakingProductionMaster;
	}

	public void setTblS001SoakingProductionMaster(TblS001SoakingProductionMaster tblS001SoakingProductionMaster) {
		this.tblS001SoakingProductionMaster = tblS001SoakingProductionMaster;
	}

	@Column(name = "temprature")
	public Double getTemprature() {
		return temprature;
	}

	
	public void setTemprature(Double temprature) {
		this.temprature = temprature;
	}

}
