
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
@Table(name = "tbl_F005_coldStorePhysicalStock", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblF005ColdStorePhysicalStock extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Boolean iqf;

	private int runningNo;

	private String yearCode;

	private String logNo;

	private Date date;

	private Boolean dummyPacking;

	private Tbl09ColdStorageLocationMaster tbl09ColdStorageLocationMaster;

	private Tbl010ProductTypeMaster tbl010ProductTypeMaster;

	private Tbl03GradeMaster tbl03GradeMaster;

	private Tbl011SoakingMaster tbl011SoakingMaster;

	private Tbl03CustomerMaster tbl03CustomerMaster;

	private Tbl010ProductConditionMaster tbl010ProductConditionMaster;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private TblOrd00042ContractLine tblOrd00042ContractLine;

	private Boolean withoutContract;

	private Double weightPerPacketKgs;

	private Integer noOfPacketsPerCarton;

	private Integer sourceNumber;

	private Integer destinationNumber;

	private Integer cartons;

	private String time;

	private String enteredBy;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	private Double weight;

	private Integer pageNo;

	private String takenBy;

	private String verifiedBy;

	private Integer looseSlabs;

	private Double looseWeight;

	private Tbl011FreezeConditionMaster tbl011FreezeConditionMaster;

	private Integer headlessCount;

	private Tbl011GlazingMaster tbl011GlazingMaster;

	private Tbl011GlazingWeight tbl011GlazingWeight;
	
	private Tbl00FinishedGoodsMaster tbl00FinishedGoodsMaster;

	public TblF005ColdStorePhysicalStock() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblF005ColdStorePhysicalStock(int id) {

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

	@Column(name = "iqf", nullable = false)
	public Boolean getIqf() {

		return iqf;
	}

	public void setIqf(Boolean iqf) {

		this.iqf = iqf;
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

	@Column(name = "logNo", nullable = false)
	public String getLogNo() {

		return logNo;
	}

	public void setLogNo(String logNo) {

		this.logNo = logNo;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "Date", length = 10)
	public Date getDate() {

		return date;
	}

	public void setDate(Date date) {

		this.date = date;
	}

	@Column(name = "dummyPacking")
	public Boolean getDummyPacking() {

		return dummyPacking;
	}

	public void setDummyPacking(Boolean dummyPacking) {

		this.dummyPacking = dummyPacking;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "locationId")
	public Tbl09ColdStorageLocationMaster getTbl09ColdStorageLocationMaster() {

		return tbl09ColdStorageLocationMaster;
	}

	public void setTbl09ColdStorageLocationMaster(Tbl09ColdStorageLocationMaster tbl09ColdStorageLocationMaster) {

		this.tbl09ColdStorageLocationMaster = tbl09ColdStorageLocationMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "productTypeId", nullable = false)
	public Tbl010ProductTypeMaster getTbl010ProductTypeMaster() {

		return tbl010ProductTypeMaster;
	}

	public void setTbl010ProductTypeMaster(Tbl010ProductTypeMaster tbl010ProductTypeMaster) {

		this.tbl010ProductTypeMaster = tbl010ProductTypeMaster;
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
	@JoinColumn(name = "soakingTypeId")
	public Tbl011SoakingMaster getTbl011SoakingMaster() {

		return tbl011SoakingMaster;
	}

	public void setTbl011SoakingMaster(Tbl011SoakingMaster tbl011SoakingMaster) {

		this.tbl011SoakingMaster = tbl011SoakingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customerId")
	public Tbl03CustomerMaster getTbl03CustomerMaster() {

		return tbl03CustomerMaster;
	}

	public void setTbl03CustomerMaster(Tbl03CustomerMaster tbl03CustomerMaster) {

		this.tbl03CustomerMaster = tbl03CustomerMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "productConditionId")
	public Tbl010ProductConditionMaster getTbl010ProductConditionMaster() {

		return tbl010ProductConditionMaster;
	}

	public void setTbl010ProductConditionMaster(Tbl010ProductConditionMaster tbl010ProductConditionMaster) {

		this.tbl010ProductConditionMaster = tbl010ProductConditionMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradeCountWeightId")
	public Tbl1001GradingCountWeight getTbl1001GradingCountWeight() {

		return tbl1001GradingCountWeight;
	}

	public void setTbl1001GradingCountWeight(Tbl1001GradingCountWeight tbl1001GradingCountWeight) {

		this.tbl1001GradingCountWeight = tbl1001GradingCountWeight;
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
	@JoinColumn(name = "contractLineId")
	public TblOrd00042ContractLine getTblOrd00042ContractLine() {

		return tblOrd00042ContractLine;
	}

	public void setTblOrd00042ContractLine(TblOrd00042ContractLine tblOrd00042ContractLine) {

		this.tblOrd00042ContractLine = tblOrd00042ContractLine;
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

	@Column(name = "weight")
	public Double getWeight() {

		return weight;
	}

	public void setWeight(Double weight) {

		this.weight = weight;
	}

	@Column(name = "pageNo")
	public Integer getPageNo() {

		return pageNo;
	}

	public void setPageNo(Integer pageNo) {

		this.pageNo = pageNo;
	}

	@Column(name = "takenBy")
	public String getTakenBy() {

		return takenBy;
	}

	public void setTakenBy(String takenBy) {

		this.takenBy = takenBy;
	}

	@Column(name = "verifiedBy")
	public String getVerifiedBy() {

		return verifiedBy;
	}

	public void setVerifiedBy(String verifiedBy) {

		this.verifiedBy = verifiedBy;
	}

	@Column(name = "looseSlabs")
	public Integer getLooseSlabs() {

		return looseSlabs;
	}

	public void setLooseSlabs(Integer looseSlabs) {

		this.looseSlabs = looseSlabs;
	}

	@Column(name = "looseWeight")
	public Double getLooseWeight() {

		return looseWeight;
	}

	public void setLooseWeight(Double looseWeight) {

		this.looseWeight = looseWeight;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " freezeTypeId")
	public Tbl011FreezeConditionMaster getTbl011FreezeConditionMaster() {

		return tbl011FreezeConditionMaster;
	}

	public void setTbl011FreezeConditionMaster(Tbl011FreezeConditionMaster tbl011FreezeConditionMaster) {

		this.tbl011FreezeConditionMaster = tbl011FreezeConditionMaster;
	}

	@Column(name = "headlessCount")
	public Integer getHeadlessCount() {

		return headlessCount;
	}

	public void setHeadlessCount(Integer headlessCount) {

		this.headlessCount = headlessCount;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " glazingCountId")
	public Tbl011GlazingMaster getTbl011GlazingMaster() {

		return tbl011GlazingMaster;
	}

	public void setTbl011GlazingMaster(Tbl011GlazingMaster tbl011GlazingMaster) {

		this.tbl011GlazingMaster = tbl011GlazingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " glazingWeightId")
	public Tbl011GlazingWeight getTbl011GlazingWeight() {

		return tbl011GlazingWeight;
	}

	public void setTbl011GlazingWeight(Tbl011GlazingWeight tbl011GlazingWeight) {

		this.tbl011GlazingWeight = tbl011GlazingWeight;
	}
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "finishedGoodsId")
	public Tbl00FinishedGoodsMaster getTbl00FinishedGoodsMaster() {
		return tbl00FinishedGoodsMaster;
	}

	public void setTbl00FinishedGoodsMaster(Tbl00FinishedGoodsMaster tbl00FinishedGoodsMaster) {
		this.tbl00FinishedGoodsMaster = tbl00FinishedGoodsMaster;
	}
	
	

}
