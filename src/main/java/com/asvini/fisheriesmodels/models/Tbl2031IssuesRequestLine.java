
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

import com.asvini.fisheriesmodels.models.TblM001MachineMaster;
import com.asvini.fisheriesmodels.models.TblOrd00041ContractMaster;
import com.asvini.fisheriesmodels.models.TblOrd00042ContractLine;

@SuppressWarnings("serial")
@Entity
@Table(name = "tbl_2031_issuesRequestLine", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl2031IssuesRequestLine extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl2030IssuesRequest tbl2030IssuesRequest;

	private Integer productId;

	private Tbl2002PurchaseRequestLine tbl2002PurchaseRequestLine;

	private TblInv0001ItemMaster tblInv0001ItemMaster;

	private Double requestQtyBase;

	private Double requestQtySecond;

	private Tbl0121UomMaster tbl0121UomMasterForIssuedUomBase;

	private Tbl0121UomMaster tbl0121UomMasterForIssuedUomSecond;

	private Tbl0001StoreLocation tbl0001StoreLocation;

	private TblOrd00041ContractMaster tblOrd00041ContractMaster;

	private TblOrd00042ContractLine tblOrd00042ContractLine;

	private Tbl9003VehicleMaster tbl9003VehicleMaster;

	private TblM001MachineMaster tblM001MachineMaster;

	private String purpose;

	private String remarks;

	private Double issuedQtyBase;

	private Double shortCloseQtyBase;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private String times;

	private String enteredBy;

	public Tbl2031IssuesRequestLine() {

	}

	public Tbl2031IssuesRequestLine(int id) {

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
	@JoinColumn(name = "issuesRequestId", nullable = false)
	public Tbl2030IssuesRequest getTbl2030IssuesRequest() {

		return this.tbl2030IssuesRequest;
	}

	public void setTbl2030IssuesRequest(Tbl2030IssuesRequest tbl2030IssuesRequest) {

		this.tbl2030IssuesRequest = tbl2030IssuesRequest;
	}

	@Column(name = "productId", nullable = false)
	public Integer getProductId() {

		return this.productId;
	}

	public void setProductId(Integer productId) {

		this.productId = productId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "purchaseRequestLineId")
	public Tbl2002PurchaseRequestLine getTbl2002PurchaseRequestLine() {

		return tbl2002PurchaseRequestLine;
	}

	public void setTbl2002PurchaseRequestLine(Tbl2002PurchaseRequestLine tbl2002PurchaseRequestLine) {

		this.tbl2002PurchaseRequestLine = tbl2002PurchaseRequestLine;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "itemMasterId")
	public TblInv0001ItemMaster getTblInv0001ItemMaster() {

		return tblInv0001ItemMaster;
	}

	public void setTblInv0001ItemMaster(TblInv0001ItemMaster tblInv0001ItemMaster) {

		this.tblInv0001ItemMaster = tblInv0001ItemMaster;
	}

	@Column(name = "requestQtyBase")
	public Double getRequestQtyBase() {

		return this.requestQtyBase;
	}

	public void setRequestQtyBase(Double requestQtyBase) {

		this.requestQtyBase = requestQtyBase;
	}

	@Column(name = "requestQtySecond")
	public Double getRequestQtySecond() {

		return this.requestQtySecond;
	}

	public void setRequestQtySecond(Double requestQtySecond) {

		this.requestQtySecond = requestQtySecond;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "requestUomBase", nullable = false)
	public Tbl0121UomMaster getTbl0121UomMasterForIssuedUomBase() {

		return tbl0121UomMasterForIssuedUomBase;
	}

	public void setTbl0121UomMasterForIssuedUomBase(Tbl0121UomMaster tbl0121UomMasterForIssuedUomBase) {

		this.tbl0121UomMasterForIssuedUomBase = tbl0121UomMasterForIssuedUomBase;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "requestUomSecond", nullable = false)
	public Tbl0121UomMaster getTbl0121UomMasterForIssuedUomSecond() {

		return tbl0121UomMasterForIssuedUomSecond;
	}

	public void setTbl0121UomMasterForIssuedUomSecond(Tbl0121UomMaster tbl0121UomMasterForIssuedUomSecond) {

		this.tbl0121UomMasterForIssuedUomSecond = tbl0121UomMasterForIssuedUomSecond;
	}

	@Column(name = "purpose", columnDefinition = "TEXT")
	public String getPurpose() {

		return this.purpose;
	}

	public void setPurpose(String purpose) {

		this.purpose = purpose;
	}

	@Column(name = "remarks", columnDefinition = "TEXT")
	public String getRemarks() {

		return this.remarks;
	}

	public void setRemarks(String remarks) {

		this.remarks = remarks;
	}

	@Column(name = "issuedQtyBase")
	public Double getIssuedQtyBase() {

		return this.issuedQtyBase;
	}

	public void setIssuedQtyBase(Double issuedQtyBase) {

		this.issuedQtyBase = issuedQtyBase;
	}

	@Column(name = "shortCloseQtyBase")
	public Double getShortCloseQtyBase() {

		return this.shortCloseQtyBase;
	}

	public void setShortCloseQtyBase(Double shortCloseQtyBase) {

		this.shortCloseQtyBase = shortCloseQtyBase;
	}

	@Column(name = "createdBy")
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

	@Column(name = "modifiedBy")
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "contractMasterId")
	public TblOrd00041ContractMaster getTblOrd00041ContractMaster() {

		return tblOrd00041ContractMaster;
	}

	public void setTblOrd00041ContractMaster(TblOrd00041ContractMaster tblOrd00041ContractMaster) {

		this.tblOrd00041ContractMaster = tblOrd00041ContractMaster;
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
	@JoinColumn(name = "vehicleMasterId")
	public Tbl9003VehicleMaster getTbl9003VehicleMaster() {

		return tbl9003VehicleMaster;
	}

	public void setTbl9003VehicleMaster(Tbl9003VehicleMaster tbl9003VehicleMaster) {

		this.tbl9003VehicleMaster = tbl9003VehicleMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "machineMasterId")
	public TblM001MachineMaster getTblM001MachineMaster() {

		return tblM001MachineMaster;
	}

	public void setTblM001MachineMaster(TblM001MachineMaster tblM001MachineMaster) {

		this.tblM001MachineMaster = tblM001MachineMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "storeId")
	public Tbl0001StoreLocation getTbl0001StoreLocation() {

		return tbl0001StoreLocation;
	}

	public void setTbl0001StoreLocation(Tbl0001StoreLocation tbl0001StoreLocation) {

		this.tbl0001StoreLocation = tbl0001StoreLocation;
	}

	@Column(name = "times")
	public String getTimes() {
		return times;
	}

	public void setTimes(String times) {
		this.times = times;
	}

	@Column(name = "enteredBy")
	public String getEnteredBy() {
		return enteredBy;
	}

	public void setEnteredBy(String enteredBy) {
		this.enteredBy = enteredBy;
	}
}
