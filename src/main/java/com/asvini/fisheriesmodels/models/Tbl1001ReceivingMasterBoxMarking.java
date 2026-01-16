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
@Table(name = "tbl_1001_receivingMasterBoxMarking", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl1001ReceivingMasterBoxMarking{

	private int id;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private String billNo;

	private Date billDate;

	private String supplier;

	private String boxMarking;

	private String soft;

	private String semisoft;

	private String nr;

	private String df;

	private String bs;

	private String dc;

	private String fungus;

	private String remarks;

	private String enteredBy;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private String time;

	private Integer countedPieces;

	private Double weightKgs;

	private Double headOnCount;

	private Double headLessCount;

	private Double headLessPackingCount;

	private Double headLessWeight;

	private Double yieldPercentage;

	private Double totalCrates;

	private Double waterWastePerCrate;

	private Double totalWeight;

	private Tbl1002ProcurementLine tbl1002ProcurementLine;

	private String molding;

	private Double procurementWeight;

	private Double procurementCount;

	private Double procurementRatePerKg;

	private Date procurementDate;

	private Double randomHeadCount;

	private Double surpriseYieldPercentage;

	private Double expectedYieldPercentage;

	private Double percentageAbovePurchaseCount;

	private Double percentageBelowPurchaseCount;

	private Double weightAboveCount;

	private Double weightBelowCount;

	private Tbl02ShiftMaster tbl02ShiftMaster;

	private TblF001FishFileLocation tblF001FishFileLocation;

	private Tbl1000ProcurementMaster tbl1000ProcurementMaster;

	private Double headWasteYield;

	public Tbl1001ReceivingMasterBoxMarking() {
	}

	public Tbl1001ReceivingMasterBoxMarking(int id) {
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
	@JoinColumn(name = "procurementLineId")
	public Tbl1002ProcurementLine getTbl1002ProcurementLine() {
		return tbl1002ProcurementLine;
	}

	public void setTbl1002ProcurementLine(Tbl1002ProcurementLine tbl1002ProcurementLine) {
		this.tbl1002ProcurementLine = tbl1002ProcurementLine;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "documentId")
	public TblF001FishFileLocation getTblF001FishFileLocation() {
		return tblF001FishFileLocation;
	}

	public void setTblF001FishFileLocation(TblF001FishFileLocation tblF001FishFileLocation) {
		this.tblF001FishFileLocation = tblF001FishFileLocation;
	}

	@Column(name = "billNo", length = 50)
	public String getBillNo() {
		return this.billNo;
	}

	public void setBillNo(String billNo) {
		this.billNo = billNo;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "billDate", length = 10)
	public Date getBillDate() {
		return this.billDate;
	}

	public void setBillDate(Date billDate) {
		this.billDate = billDate;
	}

	@Column(name = "supplier", length = 50)
	public String getSupplier() {
		return this.supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	@Column(name = "soft", length = 50)
	public String getSoft() {
		return this.soft;
	}

	public void setSoft(String soft) {
		this.soft = soft;
	}

	@Column(name = "semisoft", length = 50)
	public String getSemisoft() {
		return this.semisoft;
	}

	public void setSemisoft(String semisoft) {
		this.semisoft = semisoft;
	}

	@Column(name = "nr", length = 50)
	public String getNr() {
		return this.nr;
	}

	public void setNr(String nr) {
		this.nr = nr;
	}

	@Column(name = "df", length = 50)
	public String getDf() {
		return this.df;
	}

	public void setDf(String df) {
		this.df = df;
	}

	@Column(name = "bs", length = 50)
	public String getBs() {
		return this.bs;
	}

	public void setBs(String bs) {
		this.bs = bs;
	}

	@Column(name = "dc", length = 50)
	public String getDc() {
		return this.dc;
	}

	public void setDc(String dc) {
		this.dc = dc;
	}

	@Column(name = "fungus", length = 50)
	public String getFungus() {
		return this.fungus;
	}

	public void setFungus(String fungus) {
		this.fungus = fungus;
	}

	@Column(name = "remarks")
	public String getRemarks() {
		return this.remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@Column(name = "enteredBy", length = 200)
	public String getEnteredBy() {
		return this.enteredBy;
	}

	public void setEnteredBy(String enteredBy) {
		this.enteredBy = enteredBy;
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

	@Column(name = "boxMarking", length = 250)
	public String getBoxMarking() {
		return boxMarking;
	}

	public void setBoxMarking(String boxMarking) {
		this.boxMarking = boxMarking;
	}

	@Column(name = "countedPieces")
	public Integer getCountedPieces() {
		return countedPieces;
	}

	public void setCountedPieces(Integer countedPieces) {
		this.countedPieces = countedPieces;
	}

	@Column(name = "weightKgs", precision = 12)
	public Double getWeightKgs() {
		return weightKgs;
	}

	public void setWeightKgs(Double weightKgs) {
		this.weightKgs = weightKgs;
	}

	@Column(name = "headOnCount", precision = 12)
	public Double getHeadOnCount() {
		return headOnCount;
	}

	public void setHeadOnCount(Double headOnCount) {
		this.headOnCount = headOnCount;
	}

	@Column(name = "headLessCount", precision = 12)
	public Double getHeadLessCount() {
		return headLessCount;
	}

	public void setHeadLessCount(Double headLessCount) {
		this.headLessCount = headLessCount;
	}

	@Column(name = "headLessPackingCount", precision = 12)
	public Double getHeadLessPackingCount() {
		return headLessPackingCount;
	}

	public void setHeadLessPackingCount(Double headLessPackingCount) {
		this.headLessPackingCount = headLessPackingCount;
	}

	@Column(name = "headLessWeight", precision = 12)
	public Double getHeadLessWeight() {
		return headLessWeight;
	}

	public void setHeadLessWeight(Double headLessWeight) {
		this.headLessWeight = headLessWeight;
	}

	@Column(name = "yieldPercentage", precision = 12)
	public Double getYieldPercentage() {
		return yieldPercentage;
	}

	public void setYieldPercentage(Double yieldPercentage) {
		this.yieldPercentage = yieldPercentage;
	}

	@Column(name = "time")
	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	@Column(name = "totalCrates", precision = 12)
	public Double getTotalCrates() {
		return totalCrates;
	}

	public void setTotalCrates(Double totalCrates) {
		this.totalCrates = totalCrates;
	}

	@Column(name = "waterWastePerCrate", precision = 12)
	public Double getWaterWastePerCrate() {
		return waterWastePerCrate;
	}

	public void setWaterWastePerCrate(Double waterWastePerCrate) {
		this.waterWastePerCrate = waterWastePerCrate;
	}

	@Column(name = "totalWeight", precision = 12)
	public Double getTotalWeight() {
		return totalWeight;
	}

	public void setTotalWeight(Double totalWeight) {
		this.totalWeight = totalWeight;
	}

	@Column(name = "molding")
	public String getMolding() {
		return molding;
	}

	public void setMolding(String molding) {
		this.molding = molding;
	}

	@Column(name = "procurementWeight", precision = 12)
	public Double getProcurementWeight() {
		return procurementWeight;
	}

	public void setProcurementWeight(Double procurementWeight) {
		this.procurementWeight = procurementWeight;
	}

	@Column(name = "procurementCount", precision = 5)
	public Double getProcurementCount() {
		return procurementCount;
	}

	public void setProcurementCount(Double procurementCount) {
		this.procurementCount = procurementCount;
	}

	@Column(name = "procurementRatePerKg", precision = 12)
	public Double getProcurementRatePerKg() {
		return procurementRatePerKg;
	}

	public void setProcurementRatePerKg(Double procurementRatePerKg) {
		this.procurementRatePerKg = procurementRatePerKg;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "procurementDate", length = 10)
	public Date getProcurementDate() {
		return procurementDate;
	}

	public void setProcurementDate(Date procurementDate) {
		this.procurementDate = procurementDate;
	}

	@Column(name = "randomHeadCount", precision = 12)
	public Double getRandomHeadCount() {
		return randomHeadCount;
	}

	public void setRandomHeadCount(Double randomHeadCount) {
		this.randomHeadCount = randomHeadCount;
	}

	@Column(name = "surpriseYieldPercentage", precision = 12)
	public Double getSurpriseYieldPercentage() {
		return surpriseYieldPercentage;
	}

	public void setSurpriseYieldPercentage(Double surpriseYieldPercentage) {
		this.surpriseYieldPercentage = surpriseYieldPercentage;
	}

	@Column(name = "expectedYieldPercentage", precision = 12)
	public Double getExpectedYieldPercentage() {
		return expectedYieldPercentage;
	}

	public void setExpectedYieldPercentage(Double expectedYieldPercentage) {
		this.expectedYieldPercentage = expectedYieldPercentage;
	}

	@Column(name = "percentageAbovePurchaseCount", precision = 6)
	public Double getPercentageAbovePurchaseCount() {
		return percentageAbovePurchaseCount;
	}

	public void setPercentageAbovePurchaseCount(Double percentageAbovePurchaseCount) {
		this.percentageAbovePurchaseCount = percentageAbovePurchaseCount;
	}

	@Column(name = "percentageBelowPurchaseCount", precision = 6)
	public Double getPercentageBelowPurchaseCount() {
		return percentageBelowPurchaseCount;
	}

	public void setPercentageBelowPurchaseCount(Double percentageBelowPurchaseCount) {
		this.percentageBelowPurchaseCount = percentageBelowPurchaseCount;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "receivingMasterId")
	public Tbl1001ReceivingMaster getTbl1001ReceivingMaster() {
		return tbl1001ReceivingMaster;
	}

	public void setTbl1001ReceivingMaster(Tbl1001ReceivingMaster tbl1001ReceivingMaster) {
		this.tbl1001ReceivingMaster = tbl1001ReceivingMaster;
	}

	@Column(name = "weightAboveCount")
	public Double getWeightAboveCount() {
		return weightAboveCount;
	}

	public void setWeightAboveCount(Double weightAboveCount) {
		this.weightAboveCount = weightAboveCount;
	}

	@Column(name = "weightBelowCount")
	public Double getWeightBelowCount() {
		return weightBelowCount;
	}

	public void setWeightBelowCount(Double weightBelowCount) {
		this.weightBelowCount = weightBelowCount;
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
	@JoinColumn(name = "procurementMasterId")
	public Tbl1000ProcurementMaster getTbl1000ProcurementMaster() {
		return tbl1000ProcurementMaster;
	}

	public void setTbl1000ProcurementMaster(Tbl1000ProcurementMaster tbl1000ProcurementMaster) {
		this.tbl1000ProcurementMaster = tbl1000ProcurementMaster;
	}

	@Column(name = "headWasteYield")
	public Double getHeadWasteYield() {
		return headWasteYield;
	}

	public void setHeadWasteYield(Double headWasteYield) {
		this.headWasteYield = headWasteYield;
	}
}
