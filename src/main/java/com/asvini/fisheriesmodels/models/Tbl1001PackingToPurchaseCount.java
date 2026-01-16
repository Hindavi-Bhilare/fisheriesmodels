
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
@Table(name = "tbl_1001_packingToPurchaseCount", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl1001PackingToPurchaseCount extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private TblP001Packing tblP001Packing;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Double headOnCount;

	private Double headOnWeight;

	private Double headOnValue;

	private Double headLessCount;

	private Double headLessWeight;

	private Double masterRatePerKg;

	private Double purchaseRatePerKg;

	private Double procurementWeight;

	private Double procurementAmount;

	private Double differenceRatePerKg;

	private Double procurementDiffAmount;

	private Double receivingWeight;

	private Double differenceAmount;

	private Double differenceWeight;

	private Double totalDifferenceAmount;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private Double packedWeight;

	private Double soakGainPercetage;

	private Double beforeSoakWeight;

	private Double peelLossPercentage;

	private Double weightBeforePeel;

	private Double yieldPercentage;

	private Double headonWeightCalculated;

	private Integer beforeSoakCount;

	private Integer beforePeelCount;

	private Integer packedCount;

	private Double headonCountCalculated;

	private Double gradedHOweight;

	private Double gradedHLweight;

	private Integer gradedHLCount;

	private Double weightPerPacketKgs;

	private Integer noOfPacketsPacked;

	private TblOrd00042ContractLine tblOrd00042ContractLine;

	private Tbl00FinishedGoodsMaster tbl00FinishedGoodsMaster;

	private Double finishedGoodsRatePerKg;

	public Tbl1001PackingToPurchaseCount() {

		super();
		// TODO Auto-generated constructor stub
	}

	public Tbl1001PackingToPurchaseCount(int id) {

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
	@JoinColumn(name = "receivingMasterId")
	public Tbl1001ReceivingMaster getTbl1001ReceivingMaster() {

		return tbl1001ReceivingMaster;
	}

	public void setTbl1001ReceivingMaster(Tbl1001ReceivingMaster tbl1001ReceivingMaster) {

		this.tbl1001ReceivingMaster = tbl1001ReceivingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "packingId")
	public TblP001Packing getTblP001Packing() {

		return tblP001Packing;
	}

	public void setTblP001Packing(TblP001Packing tblP001Packing) {

		this.tblP001Packing = tblP001Packing;
	}

	@Column(name = "headOnCount")
	public Double getHeadOnCount() {

		return this.headOnCount;
	}

	public void setHeadOnCount(Double headOnCount) {

		this.headOnCount = headOnCount;
	}

	@Column(name = "headOnWeight")
	public Double getHeadOnWeight() {

		return this.headOnWeight;
	}

	public void setHeadOnWeight(Double headOnWeight) {

		this.headOnWeight = headOnWeight;
	}

	@Column(name = "headOnValue")
	public Double getHeadOnValue() {

		return headOnValue;
	}

	public void setHeadOnValue(Double headOnValue) {

		this.headOnValue = headOnValue;
	}

	@Column(name = "headLessCount")
	public Double getHeadLessCount() {

		return headLessCount;
	}

	public void setHeadLessCount(Double headLessCount) {

		this.headLessCount = headLessCount;
	}

	@Column(name = "headLessWeight")
	public Double getHeadLessWeight() {

		return headLessWeight;
	}

	public void setHeadLessWeight(Double headLessWeight) {

		this.headLessWeight = headLessWeight;
	}

	@Column(name = "masterRatePerKg")
	public Double getMasterRatePerKg() {

		return masterRatePerKg;
	}

	public void setMasterRatePerKg(Double masterRatePerKg) {

		this.masterRatePerKg = masterRatePerKg;
	}

	@Column(name = "purchaseRatePerKg")
	public Double getPurchaseRatePerKg() {

		return purchaseRatePerKg;
	}

	public void setPurchaseRatePerKg(Double purchaseRatePerKg) {

		this.purchaseRatePerKg = purchaseRatePerKg;
	}

	@Column(name = "procurementWeight")
	public Double getProcurementWeight() {

		return procurementWeight;
	}

	public void setProcurementWeight(Double procurementWeight) {

		this.procurementWeight = procurementWeight;
	}

	@Column(name = "procurementAmount")
	public Double getProcurementAmount() {

		return procurementAmount;
	}

	public void setProcurementAmount(Double procurementAmount) {

		this.procurementAmount = procurementAmount;
	}

	@Column(name = "differenceRatePerKg")
	public Double getDifferenceRatePerKg() {

		return differenceRatePerKg;
	}

	public void setDifferenceRatePerKg(Double differenceRatePerKg) {

		this.differenceRatePerKg = differenceRatePerKg;
	}

	@Column(name = "procurementDiffAmount")
	public Double getProcurementDiffAmount() {

		return procurementDiffAmount;
	}

	public void setProcurementDiffAmount(Double procurementDiffAmount) {

		this.procurementDiffAmount = procurementDiffAmount;
	}

	@Column(name = "receivingWeight")
	public Double getReceivingWeight() {

		return receivingWeight;
	}

	public void setReceivingWeight(Double receivingWeight) {

		this.receivingWeight = receivingWeight;
	}

	@Column(name = "differenceAmount")
	public Double getDifferenceAmount() {

		return differenceAmount;
	}

	public void setDifferenceAmount(Double differenceAmount) {

		this.differenceAmount = differenceAmount;
	}

	@Column(name = "differenceWeight")
	public Double getDifferenceWeight() {

		return differenceWeight;
	}

	public void setDifferenceWeight(Double differenceWeight) {

		this.differenceWeight = differenceWeight;
	}

	@Column(name = "totalDifferenceAmount")
	public Double getTotalDifferenceAmount() {

		return totalDifferenceAmount;
	}

	public void setTotalDifferenceAmount(Double totalDifferenceAmount) {

		this.totalDifferenceAmount = totalDifferenceAmount;
	}

	@Column(name = "remarks")
	public String getRemarks() {

		return remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
	}

	@Column(name = "createdBy")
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

	@Column(name = "modifiedBy")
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

	@Column(name = "packedWeight")
	public Double getPackedWeight() {

		return packedWeight;
	}

	public void setPackedWeight(Double packedWeight) {

		this.packedWeight = packedWeight;
	}

	@Column(name = "soakGainPercetage")
	public Double getSoakGainPercetage() {

		return soakGainPercetage;
	}

	public void setSoakGainPercetage(Double soakGainPercetage) {

		this.soakGainPercetage = soakGainPercetage;
	}

	@Column(name = "beforeSoakWeight")
	public Double getBeforeSoakWeight() {

		return beforeSoakWeight;
	}

	public void setBeforeSoakWeight(Double beforeSoakWeight) {

		this.beforeSoakWeight = beforeSoakWeight;
	}

	@Column(name = "peelLossPercentage")
	public Double getPeelLossPercentage() {

		return peelLossPercentage;
	}

	public void setPeelLossPercentage(Double peelLossPercentage) {

		this.peelLossPercentage = peelLossPercentage;
	}

	@Column(name = "weightBeforePeel")
	public Double getWeightBeforePeel() {

		return weightBeforePeel;
	}

	public void setWeightBeforePeel(Double weightBeforePeel) {

		this.weightBeforePeel = weightBeforePeel;
	}

	@Column(name = "yieldPercentage")
	public Double getYieldPercentage() {

		return yieldPercentage;
	}

	public void setYieldPercentage(Double yieldPercentage) {

		this.yieldPercentage = yieldPercentage;
	}

	@Column(name = "headonWeightCalculated")
	public Double getHeadonWeightCalculated() {

		return headonWeightCalculated;
	}

	public void setHeadonWeightCalculated(Double headonWeightCalculated) {

		this.headonWeightCalculated = headonWeightCalculated;
	}

	@Column(name = "beforeSoakCount")
	public Integer getBeforeSoakCount() {

		return beforeSoakCount;
	}

	public void setBeforeSoakCount(Integer beforeSoakCount) {

		this.beforeSoakCount = beforeSoakCount;
	}

	@Column(name = "beforePeelCount")
	public Integer getBeforePeelCount() {

		return beforePeelCount;
	}

	public void setBeforePeelCount(Integer beforePeelCount) {

		this.beforePeelCount = beforePeelCount;
	}

	@Column(name = "packedCount")
	public Integer getPackedCount() {

		return packedCount;
	}

	public void setPackedCount(Integer packedCount) {

		this.packedCount = packedCount;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantUnitId")
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}

	@Column(name = "headonCountCalculated")
	public Double getHeadonCountCalculated() {

		return headonCountCalculated;
	}

	public void setHeadonCountCalculated(Double headonCountCalculated) {

		this.headonCountCalculated = headonCountCalculated;
	}

	@Column(name = "gradedHOweight")
	public Double getGradedHOweight() {

		return gradedHOweight;
	}

	public void setGradedHOweight(Double gradedHOweight) {

		this.gradedHOweight = gradedHOweight;
	}

	@Column(name = "gradedHLweight")
	public Double getGradedHLweight() {

		return gradedHLweight;
	}

	public void setGradedHLweight(Double gradedHLweight) {

		this.gradedHLweight = gradedHLweight;
	}

	@Column(name = "gradedHLCount")
	public Integer getGradedHLCount() {

		return gradedHLCount;
	}

	public void setGradedHLCount(Integer gradedHLCount) {

		this.gradedHLCount = gradedHLCount;
	}

	public Double getWeightPerPacketKgs() {
		return weightPerPacketKgs;
	}

	public void setWeightPerPacketKgs(Double weightPerPacketKgs) {
		this.weightPerPacketKgs = weightPerPacketKgs;
	}

	public Integer getNoOfPacketsPacked() {
		return noOfPacketsPacked;
	}

	public void setNoOfPacketsPacked(Integer noOfPacketsPacked) {
		this.noOfPacketsPacked = noOfPacketsPacked;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "contractLineId")
	public TblOrd00042ContractLine getTblOrd00042ContractLine() {
		return tblOrd00042ContractLine;
	}

	public void setTblOrd00042ContractLine(TblOrd00042ContractLine tblOrd00042ContractLine) {
		this.tblOrd00042ContractLine = tblOrd00042ContractLine;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "finishedGoodsId")
	public Tbl00FinishedGoodsMaster getTbl00FinishedGoodsMaster() {
		return tbl00FinishedGoodsMaster;
	}

	public void setTbl00FinishedGoodsMaster(Tbl00FinishedGoodsMaster tbl00FinishedGoodsMaster) {
		this.tbl00FinishedGoodsMaster = tbl00FinishedGoodsMaster;
	}

	public Double getFinishedGoodsRatePerKg() {
		return finishedGoodsRatePerKg;
	}

	public void setFinishedGoodsRatePerKg(Double finishedGoodsRatePerKg) {
		this.finishedGoodsRatePerKg = finishedGoodsRatePerKg;
	}

}
