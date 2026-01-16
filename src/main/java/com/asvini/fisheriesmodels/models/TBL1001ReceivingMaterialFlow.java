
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
@Table(name = "tbl_1001_receivingMaterialFlow", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")

public class TBL1001ReceivingMaterialFlow extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl1001ReceivingMaster tbl1001ReceivingMaster;

	private TblP01HrDepartmentMaster tblP01HrDepartmentMaster;

	private Integer sequence;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String enteredBy;

	private String time;

	private Date startDate;

	private String startTime;

	private Date endDate;

	private String endTime;

	private String clientId;

	public TBL1001ReceivingMaterialFlow() {

		super();
	}

	public TBL1001ReceivingMaterialFlow(int id) {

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
	@JoinColumn(name = "receivingMasterId", nullable = false)
	public Tbl1001ReceivingMaster getTbl1001ReceivingMaster() {

		return this.tbl1001ReceivingMaster;
	}

	public void setTbl1001ReceivingMaster(Tbl1001ReceivingMaster tbl1001ReceivingMaster) {

		this.tbl1001ReceivingMaster = tbl1001ReceivingMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "departmentId")
	public TblP01HrDepartmentMaster getTblP01HrDepartmentMaster() {

		return tblP01HrDepartmentMaster;
	}

	public void setTblP01HrDepartmentMaster(TblP01HrDepartmentMaster tblP01HrDepartmentMaster) {

		this.tblP01HrDepartmentMaster = tblP01HrDepartmentMaster;
	}

	@Column(name = "sequence", length = 30)
	public Integer getSequence() {

		return this.sequence;
	}

	public void setSequence(Integer sequence) {

		this.sequence = sequence;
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

	@Column(name = "enteredBy", length = 200)
	public String getEnteredBy() {

		return this.enteredBy;
	}

	public void setEnteredBy(String enteredBy) {

		this.enteredBy = enteredBy;
	}

	@Column(name = "time", length = 50)
	public String getTime() {

		return this.time;
	}

	public void setTime(String time) {

		this.time = time;
	}

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "startDate", length = 50)
	public Date getStartDate() {

		return this.startDate;
	}

	public void setStartDate(Date startDate) {

		this.startDate = startDate;
	}

	@Column(name = "startTime", length = 50)
	public String getStartTime() {

		return this.startTime;
	}

	public void setStartTime(String startTime) {

		this.startTime = startTime;
	}

	@Temporal(TemporalType.DATE)
	@Column(name = "endDate", length = 10)
	public Date getEndDate() {

		return this.endDate;
	}

	public void setEndDate(Date endDate) {

		this.endDate = endDate;
	}

	@Column(name = "endTime", length = 50)
	public String getEndTime() {

		return this.endTime;
	}

	public void setEndTime(String endTime) {

		this.endTime = endTime;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return this.clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

}
