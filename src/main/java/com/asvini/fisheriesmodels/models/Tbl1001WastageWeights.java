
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
@Table(name = "tbl_1001_wastageWeights", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl1001WastageWeights extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private int runningNo;

	private String yearCode;

	private String logNo;

	private Date date;

	private Date receivingDate;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private TblP01HrDepartmentMaster tblP01HrDepartmentMaster;

	private TblQ01DefectsMaster tblQ01DefectsMaster;

	private Double weight;

	private String remarks;

	private String enteredBy;

	private String clientId;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String times;

	private Double amount;

	private String shiftIncharge;

	private TblP01HrShiftMaster tblP01HrShiftMaster;

	private Tbl02ProductionLocation tbl02ProductionLocation;

	private TblP01EmployeeMaster tblP01EmployeeMasterBySupevisorId;

	private TblP01EmployeeMaster tblP01EmployeeMasterCheckingById;

	private TblP01EmployeeMaster tblP01EmployeeMasterEmployeeId;

	private Double processedWeight;

	private Double defectiveWeight;

	private Integer countedPieces;

	public Tbl1001WastageWeights() {

		super();
		// TODO Auto-generated constructor stub
	}

	public Tbl1001WastageWeights(int id) {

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
	@JoinColumn(name = "companyPlantUnitId", nullable = false)
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}

	@Column(name = "runningNo", nullable = false)
	public int getRunningNo() {

		return runningNo;
	}

	public void setRunningNo(int runningNo) {

		this.runningNo = runningNo;
	}

	@Column(name = "yearCode", nullable = false, length = 50)
	public String getYearCode() {

		return yearCode;
	}

	public void setYearCode(String yearCode) {

		this.yearCode = yearCode;
	}

	@Column(name = "logNo", nullable = false, length = 50)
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "receivingMasterId")
	public Tbl1001ReceivingMaster getTbl1001ReceivingMaster() {

		return tbl1001ReceivingMaster;
	}

	public void setTbl1001ReceivingMaster(Tbl1001ReceivingMaster tbl1001ReceivingMaster) {

		this.tbl1001ReceivingMaster = tbl1001ReceivingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradeCountId")
	public Tbl1001GradingCountWeight getTbl1001GradingCountWeight() {

		return tbl1001GradingCountWeight;
	}

	public void setTbl1001GradingCountWeight(Tbl1001GradingCountWeight tbl1001GradingCountWeight) {

		this.tbl1001GradingCountWeight = tbl1001GradingCountWeight;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "departmentId", nullable = false)
	public TblP01HrDepartmentMaster getTblP01HrDepartmentMaster() {

		return tblP01HrDepartmentMaster;
	}

	public void setTblP01HrDepartmentMaster(TblP01HrDepartmentMaster tblP01HrDepartmentMaster) {

		this.tblP01HrDepartmentMaster = tblP01HrDepartmentMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "defectId", nullable = false)
	public TblQ01DefectsMaster getTblQ01DefectsMaster() {

		return tblQ01DefectsMaster;
	}

	public void setTblQ01DefectsMaster(TblQ01DefectsMaster tblQ01DefectsMaster) {

		this.tblQ01DefectsMaster = tblQ01DefectsMaster;
	}

	@Column(name = "weight", nullable = false)
	public Double getWeight() {

		return weight;
	}

	public void setWeight(Double weight) {

		this.weight = weight;
	}

	@Column(name = "remarks")
	public String getRemarks() {

		return remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
	}

	@Column(name = "enteredBy", nullable = false)
	public String getEnteredBy() {

		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {

		this.enteredBy = enteredBy;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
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

	@Column(name = "times", nullable = false)
	public String getTimes() {

		return times;
	}

	public void setTimes(String times) {

		this.times = times;
	}

	@Column(name = "amount")
	public Double getAmount() {

		return amount;
	}

	public void setAmount(Double amount) {

		this.amount = amount;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "receivingDate", length = 10)
	public Date getReceivingDate() {

		return receivingDate;
	}

	public void setReceivingDate(Date receivingDate) {

		this.receivingDate = receivingDate;
	}

	@Column(name = "shiftIncharge")
	public String getShiftIncharge() {
		return shiftIncharge;
	}

	public void setShiftIncharge(String shiftIncharge) {
		this.shiftIncharge = shiftIncharge;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "shiftId")
	public TblP01HrShiftMaster getTblP01HrShiftMaster() {
		return tblP01HrShiftMaster;
	}

	public void setTblP01HrShiftMaster(TblP01HrShiftMaster tblP01HrShiftMaster) {
		this.tblP01HrShiftMaster = tblP01HrShiftMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "productionLocationId")
	public Tbl02ProductionLocation getTbl02ProductionLocation() {
		return tbl02ProductionLocation;
	}

	public void setTbl02ProductionLocation(Tbl02ProductionLocation tbl02ProductionLocation) {
		this.tbl02ProductionLocation = tbl02ProductionLocation;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "supervisorId")
	public TblP01EmployeeMaster getTblP01EmployeeMasterBySupevisorId() {
		return tblP01EmployeeMasterBySupevisorId;
	}

	public void setTblP01EmployeeMasterBySupevisorId(TblP01EmployeeMaster tblP01EmployeeMasterBySupevisorId) {
		this.tblP01EmployeeMasterBySupevisorId = tblP01EmployeeMasterBySupevisorId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "checkingEmployeeId")
	public TblP01EmployeeMaster getTblP01EmployeeMasterCheckingById() {
		return tblP01EmployeeMasterCheckingById;
	}

	public void setTblP01EmployeeMasterCheckingById(TblP01EmployeeMaster tblP01EmployeeMasterCheckingById) {
		this.tblP01EmployeeMasterCheckingById = tblP01EmployeeMasterCheckingById;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "employeeId")
	public TblP01EmployeeMaster getTblP01EmployeeMasterEmployeeId() {
		return tblP01EmployeeMasterEmployeeId;
	}

	public void setTblP01EmployeeMasterEmployeeId(TblP01EmployeeMaster tblP01EmployeeMasterEmployeeId) {
		this.tblP01EmployeeMasterEmployeeId = tblP01EmployeeMasterEmployeeId;
	}

	@Column(name = "processedWeight")
	public Double getProcessedWeight() {
		return processedWeight;
	}

	public void setProcessedWeight(Double processedWeight) {
		this.processedWeight = processedWeight;
	}

	@Column(name = "defectiveWeight")
	public Double getDefectiveWeight() {
		return defectiveWeight;
	}

	public void setDefectiveWeight(Double defectiveWeight) {
		this.defectiveWeight = defectiveWeight;
	}

	@Column(name = "countedPieces")
	public Integer getCountedPieces() {
		return countedPieces;
	}

	public void setCountedPieces(Integer countedPieces) {
		this.countedPieces = countedPieces;
	}

}
