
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
@Table(name = "tbl_1001_gradingCountWiseReasons", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl1001GradingCountWiseReasons extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private Tbl1001GradingCountWeight tbl1001GradingCountWeight;

	private TblP01HrDepartmentMaster tblP01HrDepartmentMaster;

	private TblR001PendingReasonMaster tblR001PendingReasonMaster;

	private String reasonDetails;

	private Double weight;

	private Double amount;

	private String responsiblePerson;

	private String verifiedDetails;

	private String rectifiedDetails;

	private String clientId;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String times;

	private Date dateTime;

	public Tbl1001GradingCountWiseReasons() {

		super();
		// TODO Auto-generated constructor stub
	}

	public Tbl1001GradingCountWiseReasons(int id) {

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
	@JoinColumn(name = "receivingMasterId", nullable = false)
	public Tbl1001ReceivingMaster getTbl1001ReceivingMaster() {

		return tbl1001ReceivingMaster;
	}

	public void setTbl1001ReceivingMaster(Tbl1001ReceivingMaster tbl1001ReceivingMaster) {

		this.tbl1001ReceivingMaster = tbl1001ReceivingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradingCountWeightId", nullable = false)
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
	@JoinColumn(name = "reasonId", nullable = false)
	public TblR001PendingReasonMaster getTblR001PendingReasonMaster() {

		return tblR001PendingReasonMaster;
	}

	public void setTblR001PendingReasonMaster(TblR001PendingReasonMaster tblR001PendingReasonMaster) {

		this.tblR001PendingReasonMaster = tblR001PendingReasonMaster;
	}

	@Column(name = "reasonDetails", nullable = false)
	public String getReasonDetails() {

		return reasonDetails;
	}

	public void setReasonDetails(String reasonDetails) {

		this.reasonDetails = reasonDetails;
	}

	@Column(name = "weight")
	public Double getWeight() {

		return weight;
	}

	public void setWeight(Double weight) {

		this.weight = weight;
	}

	@Column(name = "amount")
	public Double getAmount() {

		return amount;
	}

	public void setAmount(Double amount) {

		this.amount = amount;
	}

	@Column(name = "responsiblePerson")
	public String getResponsiblePerson() {

		return responsiblePerson;
	}

	public void setResponsiblePerson(String responsiblePerson) {

		this.responsiblePerson = responsiblePerson;
	}

	@Column(name = "verifiedDetails")
	public String getVerifiedDetails() {

		return verifiedDetails;
	}

	public void setVerifiedDetails(String verifiedDetails) {

		this.verifiedDetails = verifiedDetails;
	}

	@Column(name = "rectifiedDetails")
	public String getRectifiedDetails() {

		return rectifiedDetails;
	}

	public void setRectifiedDetails(String rectifiedDetails) {

		this.rectifiedDetails = rectifiedDetails;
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

	@Column(name = "times")
	public String getTimes() {

		return times;
	}

	public void setTimes(String times) {

		this.times = times;
	}

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "dateTime", length = 10)
	public Date getDateTime() {

		return dateTime;
	}

	public void setDateTime(Date dateTime) {

		this.dateTime = dateTime;
	}

}
