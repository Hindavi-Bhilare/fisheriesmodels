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
@Table(name = "tbl_2020_purchaseOrderLine", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl2020PurchaseOrderLine extends BaseEntity implements java.io.Serializable{
	
	private static final long serialVersionUID = 1L;

	private int id;

	private Tbl0102TdsType tbl0102TdsType;

	private TblA03AccountsMaster tblA03AccountsMaster;

	private TblA03AccountsSubMaster tblA03AccountsSubMaster;

	private TblA06CostCenterMaster tblA06CostCenterMaster;

	private Tbl0121UomMaster tbl0121UomMasterBySecondUomId;

	private Tbl0121UomMaster tbl0121UomMasterByBaseUomId;

	private Tbl8251HsnMaster tbl8251HsnMaster;

	private TblInv0001ItemMaster tblInv0001ItemMaster;

	private Tbl2020PurchaseOrderMaster tbl2020PurchaseOrderMaster;

	private Tbl9003VehicleMaster tbl9003VehicleMaster;

	private Tbl0001StoreLocation tbl0001StoreLocation;

	private TblM001MachineMaster tblM001MachineMaster;

	private Double quantity;

	private Double secondquantity;

	private int ratePer;

	private Double discPercentage;

	private Double discAmount;

	private Double rate;

	private Double amount;

	private Double cgstPercentage;

	private Double sgstPercentage;

	private Double igstPercentage;

	private Double cgstAmount;

	private Double sgstAmount;

	private Double igstAmount;

	private Double tdsPercentage;

	private Double tdsAmount;

	private Double roundOffAmount;

	private Double freight;

	private Double packing;

	private Double unloading;

	private Double addOthers;

	private Double landedAmount;

	private boolean gstCreditEligible;

	private String vendorItemDescription;

	private Date rateDate;

	private Date requiredDate;

	private String rateText;

	private Double receivedQty;

	private Double acceptedQty;

	private Double payOkQt;

	private Double shortCloseQty;

	private Double canceledQty;

	private Double orderBalanceQty;

	private Double currencyAmount;

	private String remarks;

	private String createdBy;

	private String purpose;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private TblOrd00041ContractMaster tblOrd00041ContractMaster;

	private TblOrd00042ContractLine tblOrd00042ContractLine;

	public Tbl2020PurchaseOrderLine() {

	}

	public Tbl2020PurchaseOrderLine(int id) {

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
	@JoinColumn(name = "tdsTypeId")
	public Tbl0102TdsType getTbl0102TdsType() {

		return this.tbl0102TdsType;
	}

	public void setTbl0102TdsType(Tbl0102TdsType tbl0102TdsType) {

		this.tbl0102TdsType = tbl0102TdsType;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountsMasterId")
	public TblA03AccountsMaster getTblA03AccountsMaster() {

		return this.tblA03AccountsMaster;
	}

	public void setTblA03AccountsMaster(TblA03AccountsMaster tblA03AccountsMaster) {

		this.tblA03AccountsMaster = tblA03AccountsMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMaster() {

		return this.tblA03AccountsSubMaster;
	}

	public void setTblA03AccountsSubMaster(TblA03AccountsSubMaster tblA03AccountsSubMaster) {

		this.tblA03AccountsSubMaster = tblA03AccountsSubMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "costcenterId")
	public TblA06CostCenterMaster getTblA06CostCenterMaster() {

		return this.tblA06CostCenterMaster;
	}

	public void setTblA06CostCenterMaster(TblA06CostCenterMaster tblA06CostCenterMaster) {

		this.tblA06CostCenterMaster = tblA06CostCenterMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "secondUomId")
	public Tbl0121UomMaster getTbl0121UomMasterBySecondUomId() {

		return this.tbl0121UomMasterBySecondUomId;
	}

	public void setTbl0121UomMasterBySecondUomId(Tbl0121UomMaster tbl0121UomMasterBySecondUomId) {

		this.tbl0121UomMasterBySecondUomId = tbl0121UomMasterBySecondUomId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "baseUomId")
	public Tbl0121UomMaster getTbl0121UomMasterByBaseUomId() {

		return this.tbl0121UomMasterByBaseUomId;
	}

	public void setTbl0121UomMasterByBaseUomId(Tbl0121UomMaster tbl0121UomMasterByBaseUomId) {

		this.tbl0121UomMasterByBaseUomId = tbl0121UomMasterByBaseUomId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "hsnmasterId")
	public Tbl8251HsnMaster getTbl8251HsnMaster() {

		return this.tbl8251HsnMaster;
	}

	public void setTbl8251HsnMaster(Tbl8251HsnMaster tbl8251HsnMaster) {

		this.tbl8251HsnMaster = tbl8251HsnMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "itemmasterId", nullable = false)
	public TblInv0001ItemMaster getTblInv0001ItemMaster() {

		return this.tblInv0001ItemMaster;
	}

	public void setTblInv0001ItemMaster(TblInv0001ItemMaster tblInv0001ItemMaster) {

		this.tblInv0001ItemMaster = tblInv0001ItemMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "purchaseMasterId", nullable = false)
	public Tbl2020PurchaseOrderMaster getTbl2020PurchaseOrderMaster() {

		return this.tbl2020PurchaseOrderMaster;
	}

	public void setTbl2020PurchaseOrderMaster(Tbl2020PurchaseOrderMaster tbl2020PurchaseOrderMaster) {

		this.tbl2020PurchaseOrderMaster = tbl2020PurchaseOrderMaster;
	}

	@Column(name = "quantity")
	public Double getQuantity() {

		return this.quantity;
	}

	public void setQuantity(Double quantity) {

		this.quantity = quantity;
	}

	@Column(name = "secondquantity")
	public Double getSecondquantity() {

		return this.secondquantity;
	}

	public void setSecondquantity(Double secondquantity) {

		this.secondquantity = secondquantity;
	}

	@Column(name = "ratePer", nullable = false)
	public int getRatePer() {

		return this.ratePer;
	}

	public void setRatePer(int ratePer) {

		this.ratePer = ratePer;
	}

	@Column(name = "discPercentage", precision = 5)
	public Double getDiscPercentage() {

		return this.discPercentage;
	}

	public void setDiscPercentage(Double discPercentage) {

		this.discPercentage = discPercentage;
	}

	@Column(name = "discAmount", precision = 12)
	public Double getDiscAmount() {

		return this.discAmount;
	}

	public void setDiscAmount(Double discAmount) {

		this.discAmount = discAmount;
	}

	@Column(name = "rate", precision = 12)
	public Double getRate() {

		return this.rate;
	}

	public void setRate(Double rate) {

		this.rate = rate;
	}

	@Column(name = "amount", precision = 12)
	public Double getAmount() {

		return this.amount;
	}

	public void setAmount(Double amount) {

		this.amount = amount;
	}

	@Column(name = "cgstPercentage", precision = 6)
	public Double getCgstPercentage() {

		return this.cgstPercentage;
	}

	public void setCgstPercentage(Double cgstPercentage) {

		this.cgstPercentage = cgstPercentage;
	}

	@Column(name = "sgstPercentage", precision = 6)
	public Double getSgstPercentage() {

		return this.sgstPercentage;
	}

	public void setSgstPercentage(Double sgstPercentage) {

		this.sgstPercentage = sgstPercentage;
	}

	@Column(name = "igstPercentage", precision = 6)
	public Double getIgstPercentage() {

		return this.igstPercentage;
	}

	public void setIgstPercentage(Double igstPercentage) {

		this.igstPercentage = igstPercentage;
	}

	@Column(name = "cgstAmount", precision = 12)
	public Double getCgstAmount() {

		return this.cgstAmount;
	}

	public void setCgstAmount(Double cgstAmount) {

		this.cgstAmount = cgstAmount;
	}

	@Column(name = "sgstAmount", precision = 12)
	public Double getSgstAmount() {

		return this.sgstAmount;
	}

	public void setSgstAmount(Double sgstAmount) {

		this.sgstAmount = sgstAmount;
	}

	@Column(name = "igstAmount", precision = 12)
	public Double getIgstAmount() {

		return this.igstAmount;
	}

	public void setIgstAmount(Double igstAmount) {

		this.igstAmount = igstAmount;
	}

	@Column(name = "tdsPercentage", precision = 6)
	public Double getTdsPercentage() {

		return this.tdsPercentage;
	}

	public void setTdsPercentage(Double tdsPercentage) {

		this.tdsPercentage = tdsPercentage;
	}

	@Column(name = "tdsAmount", precision = 12)
	public Double getTdsAmount() {

		return this.tdsAmount;
	}

	public void setTdsAmount(Double tdsAmount) {

		this.tdsAmount = tdsAmount;
	}

	@Column(name = "roundOffAmount", precision = 12)
	public Double getRoundOffAmount() {

		return this.roundOffAmount;
	}

	public void setRoundOffAmount(Double roundOffAmount) {

		this.roundOffAmount = roundOffAmount;
	}

	@Column(name = "freight", precision = 12)
	public Double getFreight() {

		return this.freight;
	}

	public void setFreight(Double freight) {

		this.freight = freight;
	}

	@Column(name = "packing", precision = 12)
	public Double getPacking() {

		return this.packing;
	}

	public void setPacking(Double packing) {

		this.packing = packing;
	}

	@Column(name = "unloading", precision = 12)
	public Double getUnloading() {

		return this.unloading;
	}

	public void setUnloading(Double unloading) {

		this.unloading = unloading;
	}

	@Column(name = "addOthers", precision = 12)
	public Double getAddOthers() {

		return this.addOthers;
	}

	public void setAddOthers(Double addOthers) {

		this.addOthers = addOthers;
	}

	@Column(name = "landedAmount", precision = 12)
	public Double getLandedAmount() {

		return this.landedAmount;
	}

	public void setLandedAmount(Double landedAmount) {

		this.landedAmount = landedAmount;
	}

	@Column(name = "gstCreditEligible", nullable = false)
	public boolean isGstCreditEligible() {

		return this.gstCreditEligible;
	}

	public void setGstCreditEligible(boolean gstCreditEligible) {

		this.gstCreditEligible = gstCreditEligible;
	}

	@Column(name = "vendorItemDescription")
	public String getVendorItemDescription() {

		return this.vendorItemDescription;
	}

	public void setVendorItemDescription(String vendorItemDescription) {

		this.vendorItemDescription = vendorItemDescription;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "rateDate", length = 10)
	public Date getRateDate() {

		return this.rateDate;
	}

	public void setRateDate(Date rateDate) {

		this.rateDate = rateDate;
	}

	@Column(name = "receivedQty")
	public Double getReceivedQty() {

		return this.receivedQty;
	}

	public void setReceivedQty(Double receivedQty) {

		this.receivedQty = receivedQty;
	}

	@Column(name = "acceptedQty")
	public Double getAcceptedQty() {

		return this.acceptedQty;
	}

	public void setAcceptedQty(Double acceptedQty) {

		this.acceptedQty = acceptedQty;
	}

	@Column(name = "payOkQt")
	public Double getPayOkQt() {

		return this.payOkQt;
	}

	public void setPayOkQt(Double payOkQt) {

		this.payOkQt = payOkQt;
	}

	@Column(name = "canceledQty")
	public Double getCanceledQty() {

		return this.canceledQty;
	}

	public void setCanceledQty(Double canceledQty) {

		this.canceledQty = canceledQty;
	}

	@Column(name = "orderBalanceQty")
	public Double getOrderBalanceQty() {

		return this.orderBalanceQty;
	}

	public void setOrderBalanceQty(Double orderBalanceQty) {

		this.orderBalanceQty = orderBalanceQty;
	}

	@Column(name = "currencyAmount")
	public Double getCurrencyAmount() {

		return this.currencyAmount;
	}

	public void setCurrencyAmount(Double currencyAmount) {

		this.currencyAmount = currencyAmount;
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

	@Temporal(TemporalType.DATE)
	@Column(name = "requiredDate", length = 10)
	public Date getRequiredDate() {

		return requiredDate;
	}

	public void setRequiredDate(Date requiredDate) {

		this.requiredDate = requiredDate;
	}

	@Column(name = "rateText", length = 50)
	public String getRateText() {

		return rateText;
	}

	public void setRateText(String rateText) {

		this.rateText = rateText;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vehicleMasterId")
	public Tbl9003VehicleMaster getTbl9003VehicleMaster() {

		return tbl9003VehicleMaster;
	}

	public void setTbl9003VehicleMaster(Tbl9003VehicleMaster tbl9003VehicleMaster) {

		this.tbl9003VehicleMaster = tbl9003VehicleMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " contractMasterId")
	public TblOrd00041ContractMaster getTblOrd00041ContractMaster() {

		return tblOrd00041ContractMaster;
	}

	public void setTblOrd00041ContractMaster(TblOrd00041ContractMaster tblOrd00041ContractMaster) {

		this.tblOrd00041ContractMaster = tblOrd00041ContractMaster;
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
	@JoinColumn(name = "storeId")
	public Tbl0001StoreLocation getTbl0001StoreLocation() {

		return tbl0001StoreLocation;
	}

	public void setTbl0001StoreLocation(Tbl0001StoreLocation tbl0001StoreLocation) {

		this.tbl0001StoreLocation = tbl0001StoreLocation;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "machineMasterId")
	public TblM001MachineMaster getTblM001MachineMaster() {

		return tblM001MachineMaster;
	}

	public void setTblM001MachineMaster(TblM001MachineMaster tblM001MachineMaster) {

		this.tblM001MachineMaster = tblM001MachineMaster;
	}

	@Column(name = "shortCloseQty")
	public Double getShortCloseQty() {

		return shortCloseQty;
	}

	public void setShortCloseQty(Double shortCloseQty) {

		this.shortCloseQty = shortCloseQty;
	}

	@Column(name = "purpose")
	public String getPurpose() {

		return purpose;
	}

	public void setPurpose(String purpose) {

		this.purpose = purpose;
	}

}
