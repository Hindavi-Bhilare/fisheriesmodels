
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
@Table(name = "tbl_F001_packingBlockSlip", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblF001PackingBlockSlip extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private TblS001SoakingProductionMaster tblS001SoakingProductionMaster;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private Tbl010ProductTypeMaster tbl010ProductTypeMaster;

	private Tbl011SoakingMaster tbl011SoakingMaster;

	private Tbl03GradeMaster tbl03GradeMaster;

	private TblOrd00042ContractLine tblOrd00042ContractLine;

	private Tbl010ProductConditionMaster tbl010ProductConditionMaster;

	private Tbl03CustomerMaster tbl03CustomerMaster;

	private Integer lineNumber;

	private int runningNo;

	private String yearCode;

	private String logNo;

	private Tbl02ShiftMaster tbl02ShiftMaster;

	private Date date;

	private Boolean withoutContract;

	private Double weightPerPacketKgs;

	private Integer noOfPacketsPerCarton;

	private Integer cartons;

	private String time;

	private String enteredBy;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public TblF001PackingBlockSlip() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblF001PackingBlockSlip(int id) {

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
	@JoinColumn(name = "companyPlantUnitId")
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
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
	@JoinColumn(name = " soakingProductionId")
	public TblS001SoakingProductionMaster getTblS001SoakingProductionMaster() {

		return tblS001SoakingProductionMaster;
	}

	public void setTblS001SoakingProductionMaster(TblS001SoakingProductionMaster tblS001SoakingProductionMaster) {

		this.tblS001SoakingProductionMaster = tblS001SoakingProductionMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "  gradeCountWeightId")
	public Tbl1001GradingCountWeight getTbl1001GradingCountWeight() {

		return tbl1001GradingCountWeight;
	}

	public void setTbl1001GradingCountWeight(Tbl1001GradingCountWeight tbl1001GradingCountWeight) {

		this.tbl1001GradingCountWeight = tbl1001GradingCountWeight;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "   productTypeId", nullable = false)
	public Tbl010ProductTypeMaster getTbl010ProductTypeMaster() {

		return tbl010ProductTypeMaster;
	}

	public void setTbl010ProductTypeMaster(Tbl010ProductTypeMaster tbl010ProductTypeMaster) {

		this.tbl010ProductTypeMaster = tbl010ProductTypeMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " soakingTypeId")
	public Tbl011SoakingMaster getTbl011SoakingMaster() {

		return tbl011SoakingMaster;
	}

	public void setTbl011SoakingMaster(Tbl011SoakingMaster tbl011SoakingMaster) {

		this.tbl011SoakingMaster = tbl011SoakingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradeId", nullable = false)
	public Tbl03GradeMaster getTbl03GradeMaster() {

		return tbl03GradeMaster;
	}

	public void setTbl03GradeMaster(Tbl03GradeMaster tbl03GradeMaster) {

		this.tbl03GradeMaster = tbl03GradeMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " contractLineId")
	public TblOrd00042ContractLine getTblOrd00042ContractLine() {

		return tblOrd00042ContractLine;
	}

	public void setTblOrd00042ContractLine(TblOrd00042ContractLine tblOrd00042ContractLine) {

		this.tblOrd00042ContractLine = tblOrd00042ContractLine;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " productConditionId")
	public Tbl010ProductConditionMaster getTbl010ProductConditionMaster() {

		return tbl010ProductConditionMaster;
	}

	public void setTbl010ProductConditionMaster(Tbl010ProductConditionMaster tbl010ProductConditionMaster) {

		this.tbl010ProductConditionMaster = tbl010ProductConditionMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "  customerId")
	public Tbl03CustomerMaster getTbl03CustomerMaster() {

		return tbl03CustomerMaster;
	}

	public void setTbl03CustomerMaster(Tbl03CustomerMaster tbl03CustomerMaster) {

		this.tbl03CustomerMaster = tbl03CustomerMaster;
	}

	@Column(name = "lineNumber", nullable = false)
	public Integer getLineNumber() {

		return lineNumber;
	}

	public void setLineNumber(Integer lineNumber) {

		this.lineNumber = lineNumber;
	}

	@Column(name = "runningNo", nullable = false)
	public int getRunningNo() {

		return runningNo;
	}

	public void setRunningNo(int runningNo) {

		this.runningNo = runningNo;
	}

	@Column(name = "yearCode", nullable = false)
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "   shiftId")
	public Tbl02ShiftMaster getTbl02ShiftMaster() {

		return tbl02ShiftMaster;
	}

	public void setTbl02ShiftMaster(Tbl02ShiftMaster tbl02ShiftMaster) {

		this.tbl02ShiftMaster = tbl02ShiftMaster;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "Date", nullable = false, length = 10)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@Column(name = "withoutContract")
	public Boolean getWithoutContract() {

		return withoutContract;
	}

	public void setWithoutContract(Boolean withoutContract) {

		this.withoutContract = withoutContract;
	}

	@Column(name = "weightPerPacketKgs")
	public Double getWeightPerPacketKgs() {

		return weightPerPacketKgs;
	}

	public void setWeightPerPacketKgs(Double weightPerPacketKgs) {

		this.weightPerPacketKgs = weightPerPacketKgs;
	}

	@Column(name = "noOfPacketsPerCarton")
	public Integer getNoOfPacketsPerCarton() {

		return noOfPacketsPerCarton;
	}

	public void setNoOfPacketsPerCarton(Integer noOfPacketsPerCarton) {

		this.noOfPacketsPerCarton = noOfPacketsPerCarton;
	}

	@Column(name = "cartons")
	public Integer getCartons() {

		return cartons;
	}

	public void setCartons(Integer cartons) {

		this.cartons = cartons;
	}

	@Column(name = "time")
	public String getTime() {

		return time;
	}

	public void setTime(String time) {

		this.time = time;
	}

	@Column(name = "enteredBy")
	public String getEnteredBy() {

		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {

		this.enteredBy = enteredBy;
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

}
