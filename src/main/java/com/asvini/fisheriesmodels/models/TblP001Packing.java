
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
import jakarta.persistence.UniqueConstraint;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@Entity
@Table(name = "tbl_P001_packing", schema = "fisheries", catalog = "velotech_v3", uniqueConstraints = @UniqueConstraint(columnNames = {
		"companyPlantUnitId", }))

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblP001Packing extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Tbl010ProductTypeMaster tbl010ProductTypeMaster;

	private Tbl011FreezeConditionMaster tbl011FreezeConditionMaster;

	private Tbl02ShiftMaster tbl02ShiftMaster;

	private TblOrd00042ContractLine tblOrd00042ContractLine;

	private Tbl03GradeMaster tbl03GradeMaster;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private Tbl03CustomerMaster tbl03CustomerMaster;

	private Tbl011GlazingMaster tbl011GlazingMaster;

	private Tbl011GlazingWeight tbl011GlazingWeight;

	private Tbl011SoakingMaster tbl011SoakingMaster;

	private Tbl010ProductConditionMaster tbl010ProductConditionMaster;

	private TblPr03SoakingSquareMaster tblPr03SoakingSquareMaster;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private TblS001SoakingProductionMaster tblS001SoakingProductionMaster;

	private TblOrd00043ContractLineRawMaterial tblOrd00043ContractLineRawMaterial;

	private Integer packedCount;

	private Boolean iqf;

	private Integer lineNumber;

	private Integer runningNo;

	private String yearCode;

	private String logNo;

	private Date date;

	private Boolean rePacking;

	private Boolean withoutContract;

	private Boolean packInLbs;

	private String glazeName;

	private String packingName;

	private Double weightPerPacketKgs;

	private Integer noOfPacketsPerCarton;

	private Integer sourceNumber;

	private Integer destinationNumber;

	private Integer cartons;

	private Integer loosePackets;

	private Double packedWeightKgs;

	private String enteredBy;

	private String time;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private Boolean approved;

	private Boolean dummyPacking;

	private String approvedBy;

	private Date approvedDate;

	private Integer noOfSlabs;

	private Double glazingPercentage;

	private Integer diffInSlabs;

	private Double bigPcsWeight;

	private Double smallPcsWeight;

	private Double brokenWeight;

	private Double defectivePcsWeight;

	private Double rejectedWeight;

	private Double looseWeight;

	private Date transDateTime;

	private Boolean reglaze;

	private Double sentForReprocessWeight;

	private Tbl00FinishedGoodsMaster tbl00FinishedGoodsMaster;

	private Double finishedGoodsRatePerKg;

	private Double contractRatePerKg;
	
	private Double grossWeightPerPacketKgs;

	public TblP001Packing() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblP001Packing(int id) {

		super();
		this.id = id;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", unique = true, nullable = false)
	public int getId() {

		return this.id;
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
	@JoinColumn(name = "productTypeId")
	public Tbl010ProductTypeMaster getTbl010ProductTypeMaster() {

		return tbl010ProductTypeMaster;
	}

	public void setTbl010ProductTypeMaster(Tbl010ProductTypeMaster tbl010ProductTypeMaster) {

		this.tbl010ProductTypeMaster = tbl010ProductTypeMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "freezeTypeId")
	public Tbl011FreezeConditionMaster getTbl011FreezeConditionMaster() {

		return tbl011FreezeConditionMaster;
	}

	public void setTbl011FreezeConditionMaster(Tbl011FreezeConditionMaster tbl011FreezeConditionMaster) {

		this.tbl011FreezeConditionMaster = tbl011FreezeConditionMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "shiftId")
	public Tbl02ShiftMaster getTbl02ShiftMaster() {

		return tbl02ShiftMaster;
	}

	public void setTbl02ShiftMaster(Tbl02ShiftMaster tbl02ShiftMaster) {

		this.tbl02ShiftMaster = tbl02ShiftMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "contractLineId")
	public TblOrd00042ContractLine getTblOrd00042ContractLine() {

		return this.tblOrd00042ContractLine;
	}

	public void setTblOrd00042ContractLine(TblOrd00042ContractLine tblOrd00042ContractLine) {

		this.tblOrd00042ContractLine = tblOrd00042ContractLine;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradeId")
	public Tbl03GradeMaster getTbl03GradeMaster() {

		return this.tbl03GradeMaster;
	}

	public void setTbl03GradeMaster(Tbl03GradeMaster tbl03GradeMaster) {

		this.tbl03GradeMaster = tbl03GradeMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "receivingMasterId")
	public Tbl1001ReceivingMaster getTbl1001ReceivingMaster() {

		return this.tbl1001ReceivingMaster;
	}

	public void setTbl1001ReceivingMaster(Tbl1001ReceivingMaster tbl1001ReceivingMaster) {

		this.tbl1001ReceivingMaster = tbl1001ReceivingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customerId")
	public Tbl03CustomerMaster getTbl03CustomerMaster() {

		return this.tbl03CustomerMaster;
	}

	public void setTbl03CustomerMaster(Tbl03CustomerMaster tbl03CustomerMaster) {

		this.tbl03CustomerMaster = tbl03CustomerMaster;
	}

	@Column(name = "iqf", nullable = false, precision = 12)
	public Boolean getIqf() {

		return this.iqf;
	}

	public void setIqf(Boolean iqf) {

		this.iqf = iqf;
	}

	@Column(name = "lineNumber", nullable = false, precision = 12)
	public Integer getLineNumber() {

		return lineNumber;
	}

	public void setLineNumber(Integer lineNumber) {

		this.lineNumber = lineNumber;
	}

	@Column(name = "runningNo", nullable = false, precision = 12)
	public Integer getRunningNo() {

		return this.runningNo;
	}

	public void setRunningNo(Integer runningNo) {

		this.runningNo = runningNo;
	}

	@Column(name = "yearCode", nullable = false, precision = 12)
	public String getYearCode() {

		return this.yearCode;
	}

	public void setYearCode(String yearCode) {

		this.yearCode = yearCode;
	}

	@Column(name = "logNo", nullable = false, precision = 12)
	public String getLogNo() {

		return this.logNo;
	}

	public void setLogNo(String logNo) {

		this.logNo = logNo;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "Date", nullable = false, length = 10)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@Column(name = "rePacking", length = 10)
	public Boolean getRePacking() {

		return this.rePacking;
	}

	public void setRePacking(Boolean rePacking) {

		this.rePacking = rePacking;
	}

	@Column(name = "withoutContract", length = 10)
	public Boolean getWithoutContract() {

		return this.withoutContract;
	}

	public void setWithoutContract(Boolean withoutContract) {

		this.withoutContract = withoutContract;
	}

	@Column(name = "glazeName", length = 10)
	public String getGlazeName() {

		return this.glazeName;
	}

	public void setGlazeName(String glazeName) {

		this.glazeName = glazeName;
	}

	@Column(name = "packingName")
	public String getPackingName() {

		return this.packingName;
	}

	public void setPackingName(String packingName) {

		this.packingName = packingName;
	}

	@Column(name = "weightPerPacketKgs")
	public Double getWeightPerPacketKgs() {

		return this.weightPerPacketKgs;
	}

	public void setWeightPerPacketKgs(Double weightPerPacketKgs) {

		this.weightPerPacketKgs = weightPerPacketKgs;
	}

	@Column(name = "noOfPacketsPerCarton")
	public Integer getNoOfPacketsPerCarton() {

		return this.noOfPacketsPerCarton;
	}

	public void setNoOfPacketsPerCarton(Integer noOfPacketsPerCarton) {

		this.noOfPacketsPerCarton = noOfPacketsPerCarton;
	}

	@Column(name = "cartons")
	public Integer getCartons() {

		return this.cartons;
	}

	public void setCartons(Integer cartons) {

		this.cartons = cartons;
	}

	@Column(name = "loosePackets")
	public Integer getLoosePackets() {

		return this.loosePackets;
	}

	public void setLoosePackets(Integer loosePackets) {

		this.loosePackets = loosePackets;
	}

	@Column(name = "packedWeightKgs")
	public Double getPackedWeightKgs() {

		return this.packedWeightKgs;
	}

	public void setPackedWeightKgs(Double packedWeightKgs) {

		this.packedWeightKgs = packedWeightKgs;
	}

	@Column(name = "enteredBy")
	public String getEnteredBy() {

		return this.enteredBy;
	}

	public void setEnteredBy(String enteredBy) {

		this.enteredBy = enteredBy;
	}

	@Column(name = "time")
	public String getTime() {

		return this.time;
	}

	public void setTime(String time) {

		this.time = time;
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

	@Column(name = "approved")
	public Boolean getApproved() {

		return this.approved;
	}

	public void setApproved(Boolean approved) {

		this.approved = approved;
	}

	@Column(name = "approvedBy", length = 250)
	public String getApprovedBy() {

		return this.approvedBy;
	}

	public void setApprovedBy(String approvedBy) {

		this.approvedBy = approvedBy;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "approvedDate", length = 10)
	public Date getApprovedDate() {

		return this.approvedDate;
	}

	public void setApprovedDate(Date approvedDate) {

		this.approvedDate = approvedDate;
	}

	@Column(name = "noOfSlabs")
	public Integer getNoOfSlabs() {

		return noOfSlabs;
	}

	public void setNoOfSlabs(Integer noOfSlabs) {

		this.noOfSlabs = noOfSlabs;
	}

	@Column(name = "dummyPacking")
	public Boolean getDummyPacking() {

		return dummyPacking;
	}

	public void setDummyPacking(Boolean dummyPacking) {

		this.dummyPacking = dummyPacking;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "glazingCountId")
	public Tbl011GlazingMaster getTbl011GlazingMaster() {

		return tbl011GlazingMaster;
	}

	public void setTbl011GlazingMaster(Tbl011GlazingMaster tbl011GlazingMaster) {

		this.tbl011GlazingMaster = tbl011GlazingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "glazingWeightId")
	public Tbl011GlazingWeight getTbl011GlazingWeight() {

		return tbl011GlazingWeight;
	}

	public void setTbl011GlazingWeight(Tbl011GlazingWeight tbl011GlazingWeight) {

		this.tbl011GlazingWeight = tbl011GlazingWeight;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "soakingTypeId")
	public Tbl011SoakingMaster getTbl011SoakingMaster() {

		return tbl011SoakingMaster;
	}

	public void setTbl011SoakingMaster(Tbl011SoakingMaster tbl011SoakingMaster) {

		this.tbl011SoakingMaster = tbl011SoakingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "productConditionId")
	public Tbl010ProductConditionMaster getTbl010ProductConditionMaster() {

		return tbl010ProductConditionMaster;
	}

	public void setTbl010ProductConditionMaster(Tbl010ProductConditionMaster tbl010ProductConditionMaster) {

		this.tbl010ProductConditionMaster = tbl010ProductConditionMaster;
	}

	@Column(name = "glazingPercentage", precision = 7)
	public Double getGlazingPercentage() {

		return glazingPercentage;
	}

	public void setGlazingPercentage(Double glazingPercentage) {

		this.glazingPercentage = glazingPercentage;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradeCountWeightId")
	public Tbl1001GradingCountWeight getTbl1001GradingCountWeight() {

		return tbl1001GradingCountWeight;
	}

	public void setTbl1001GradingCountWeight(Tbl1001GradingCountWeight tbl1001GradingCountWeight) {

		this.tbl1001GradingCountWeight = tbl1001GradingCountWeight;
	}

	@Column(name = "packedCount")
	public Integer getPackedCount() {

		return packedCount;
	}

	public void setPackedCount(Integer packedCount) {

		this.packedCount = packedCount;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "soakSquareId")
	public TblPr03SoakingSquareMaster getTblPr03SoakingSquareMaster() {

		return tblPr03SoakingSquareMaster;
	}

	public void setTblPr03SoakingSquareMaster(TblPr03SoakingSquareMaster tblPr03SoakingSquareMaster) {

		this.tblPr03SoakingSquareMaster = tblPr03SoakingSquareMaster;
	}

	@Column(name = "diffInSlabs")
	public Integer getDiffInSlabs() {

		return diffInSlabs;
	}

	public void setDiffInSlabs(Integer diffInSlabs) {

		this.diffInSlabs = diffInSlabs;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "soakingProductionId")
	public TblS001SoakingProductionMaster getTblS001SoakingProductionMaster() {

		return tblS001SoakingProductionMaster;
	}

	public void setTblS001SoakingProductionMaster(TblS001SoakingProductionMaster tblS001SoakingProductionMaster) {

		this.tblS001SoakingProductionMaster = tblS001SoakingProductionMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "contractLineRawMaterialId")
	public TblOrd00043ContractLineRawMaterial getTblOrd00043ContractLineRawMaterial() {

		return tblOrd00043ContractLineRawMaterial;
	}

	public void setTblOrd00043ContractLineRawMaterial(
			TblOrd00043ContractLineRawMaterial tblOrd00043ContractLineRawMaterial) {

		this.tblOrd00043ContractLineRawMaterial = tblOrd00043ContractLineRawMaterial;
	}

	@Column(name = "bigPcsWeight")
	public Double getBigPcsWeight() {

		return bigPcsWeight;
	}

	public void setBigPcsWeight(Double bigPcsWeight) {

		this.bigPcsWeight = bigPcsWeight;
	}

	@Column(name = "smallPcsWeight")
	public Double getSmallPcsWeight() {

		return smallPcsWeight;
	}

	public void setSmallPcsWeight(Double smallPcsWeight) {

		this.smallPcsWeight = smallPcsWeight;
	}

	@Column(name = "brokenWeight")
	public Double getBrokenWeight() {

		return brokenWeight;
	}

	public void setBrokenWeight(Double brokenWeight) {

		this.brokenWeight = brokenWeight;
	}

	@Column(name = "defectivePcsWeight")
	public Double getDefectivePcsWeight() {

		return defectivePcsWeight;
	}

	public void setDefectivePcsWeight(Double defectivePcsWeight) {

		this.defectivePcsWeight = defectivePcsWeight;
	}

	@Column(name = "rejectedWeight")
	public Double getRejectedWeight() {

		return rejectedWeight;
	}

	public void setRejectedWeight(Double rejectedWeight) {

		this.rejectedWeight = rejectedWeight;
	}

	@Column(name = "looseWeight")
	public Double getLooseWeight() {

		return looseWeight;
	}

	public void setLooseWeight(Double looseWeight) {

		this.looseWeight = looseWeight;
	}

	@Column(name = "sourceNumber")
	public Integer getSourceNumber() {

		return sourceNumber;
	}

	public void setSourceNumber(Integer sourceNumber) {

		this.sourceNumber = sourceNumber;
	}

	@Column(name = "destinationNumber")
	public Integer getDestinationNumber() {

		return destinationNumber;
	}

	public void setDestinationNumber(Integer destinationNumber) {

		this.destinationNumber = destinationNumber;
	}

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "transDateTime", length = 23)
	public Date getTransDateTime() {

		return this.transDateTime;
	}

	public void setTransDateTime(Date transDateTime) {

		this.transDateTime = transDateTime;
	}

	@Column(name = "packInLbs")
	public Boolean getPackInLbs() {
		return packInLbs;
	}

	public void setPackInLbs(Boolean packInLbs) {
		this.packInLbs = packInLbs;
	}

	@Column(name = "reglaze")
	public Boolean getReglaze() {
		return reglaze;
	}

	public void setReglaze(Boolean reglaze) {
		this.reglaze = reglaze;
	}

	@Column(name = "sentForReprocessWeight")
	public Double getSentForReprocessWeight() {
		return sentForReprocessWeight;
	}

	public void setSentForReprocessWeight(Double sentForReprocessWeight) {
		this.sentForReprocessWeight = sentForReprocessWeight;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "finishedGoodsId")
	public Tbl00FinishedGoodsMaster getTbl00FinishedGoodsMaster() {
		return tbl00FinishedGoodsMaster;
	}

	public void setTbl00FinishedGoodsMaster(Tbl00FinishedGoodsMaster tbl00FinishedGoodsMaster) {
		this.tbl00FinishedGoodsMaster = tbl00FinishedGoodsMaster;
	}

	@Column(name = "finishedGoodsRatePerKg")
	public Double getFinishedGoodsRatePerKg() {
		return finishedGoodsRatePerKg;
	}

	public void setFinishedGoodsRatePerKg(Double finishedGoodsRatePerKg) {
		this.finishedGoodsRatePerKg = finishedGoodsRatePerKg;
	}

	@Column(name = "contractRatePerKg")
	public Double getContractRatePerKg() {
		return contractRatePerKg;
	}

	public void setContractRatePerKg(Double contractRatePerKg) {
		this.contractRatePerKg = contractRatePerKg;
	}

	@Column(name = "grossWeightPerPacketKgs")
	public Double getGrossWeightPerPacketKgs() {
		return grossWeightPerPacketKgs;
	}

	
	public void setGrossWeightPerPacketKgs(Double grossWeightPerPacketKgs) {
		this.grossWeightPerPacketKgs = grossWeightPerPacketKgs;
	}

}
