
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
@Table(name = "tbl_1001_grading_packing_PurchaseCount", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl1001GradingPackingPurchaseCount extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private TblP001Packing tblP001Packing;

	private Tbl1001ReceivingMasterBoxMarking tbl1001ReceivingMasterBoxMarking;

	private Double gradedHOCount;

	private Double gradedHOWeight;

	private Double gradedHLCount;

	private Double gradedHLWeight;

	private Double gradedRatePerKg;

	private Integer purchaseCount;

	private Double purchaseRatePerKg;

	private Double procurementWeight;

	private Double receivingWeight;

	private Integer packedCount;

	private Double packedWeight;

	private Double packedRatePerKg;

	private Double packedHOweight;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private Double headOnCount;

	private Double masterRatePerKg;

	private Double packedExcessWeight;

	private String clientId;

	public Tbl1001GradingPackingPurchaseCount() {

		super();
		// TODO Auto-generated constructor stub
	}

	public Tbl1001GradingPackingPurchaseCount(int id) {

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
	@JoinColumn(name = "gradingId")
	public Tbl1001GradingCountWeight getTbl1001GradingCountWeight() {

		return tbl1001GradingCountWeight;
	}

	public void setTbl1001GradingCountWeight(Tbl1001GradingCountWeight tbl1001GradingCountWeight) {

		this.tbl1001GradingCountWeight = tbl1001GradingCountWeight;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "packingId")
	public TblP001Packing getTblP001Packing() {

		return tblP001Packing;
	}

	public void setTblP001Packing(TblP001Packing tblP001Packing) {

		this.tblP001Packing = tblP001Packing;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "receivingBoxMarkId")
	public Tbl1001ReceivingMasterBoxMarking getTbl1001ReceivingMasterBoxMarking() {

		return tbl1001ReceivingMasterBoxMarking;
	}

	public void setTbl1001ReceivingMasterBoxMarking(Tbl1001ReceivingMasterBoxMarking tbl1001ReceivingMasterBoxMarking) {

		this.tbl1001ReceivingMasterBoxMarking = tbl1001ReceivingMasterBoxMarking;
	}

	@Column(name = "gradedHOCount")
	public Double getGradedHOCount() {

		return gradedHOCount;
	}

	public void setGradedHOCount(Double gradedHOCount) {

		this.gradedHOCount = gradedHOCount;
	}

	@Column(name = "gradedHOWeight")
	public Double getGradedHOWeight() {

		return gradedHOWeight;
	}

	public void setGradedHOWeight(Double gradedHOWeight) {

		this.gradedHOWeight = gradedHOWeight;
	}

	@Column(name = "gradedHLCount")
	public Double getGradedHLCount() {

		return gradedHLCount;
	}

	public void setGradedHLCount(Double gradedHLCount) {

		this.gradedHLCount = gradedHLCount;
	}

	@Column(name = "gradedHLWeight")
	public Double getGradedHLWeight() {

		return gradedHLWeight;
	}

	public void setGradedHLWeight(Double gradedHLWeight) {

		this.gradedHLWeight = gradedHLWeight;
	}

	@Column(name = "gradedRatePerKg")
	public Double getGradedRatePerKg() {

		return gradedRatePerKg;
	}

	public void setGradedRatePerKg(Double gradedRatePerKg) {

		this.gradedRatePerKg = gradedRatePerKg;
	}

	@Column(name = "purchaseCount")
	public Integer getPurchaseCount() {

		return purchaseCount;
	}

	public void setPurchaseCount(Integer purchaseCount) {

		this.purchaseCount = purchaseCount;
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

	@Column(name = "receivingWeight")
	public Double getReceivingWeight() {

		return receivingWeight;
	}

	public void setReceivingWeight(Double receivingWeight) {

		this.receivingWeight = receivingWeight;
	}

	@Column(name = "packedCount")
	public Integer getPackedCount() {

		return packedCount;
	}

	public void setPackedCount(Integer packedCount) {

		this.packedCount = packedCount;
	}

	@Column(name = "packedWeight")
	public Double getPackedWeight() {

		return packedWeight;
	}

	public void setPackedWeight(Double packedWeight) {

		this.packedWeight = packedWeight;
	}

	@Column(name = "packedRatePerKg")
	public Double getPackedRatePerKg() {

		return packedRatePerKg;
	}

	public void setPackedRatePerKg(Double packedRatePerKg) {

		this.packedRatePerKg = packedRatePerKg;
	}

	@Column(name = "packedHOweight")
	public Double getPackedHOweight() {

		return packedHOweight;
	}

	public void setPackedHOweight(Double packedHOweight) {

		this.packedHOweight = packedHOweight;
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

	@Column(name = "headOnCount")
	public Double getHeadOnCount() {

		return headOnCount;
	}

	public void setHeadOnCount(Double headOnCount) {

		this.headOnCount = headOnCount;
	}

	@Column(name = "masterRatePerKg")
	public Double getMasterRatePerKg() {

		return masterRatePerKg;
	}

	public void setMasterRatePerKg(Double masterRatePerKg) {

		this.masterRatePerKg = masterRatePerKg;
	}

	@Column(name = "packedExcessWeight")
	public Double getPackedExcessWeight() {

		return packedExcessWeight;
	}

	public void setPackedExcessWeight(Double packedExcessWeight) {

		this.packedExcessWeight = packedExcessWeight;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

}
