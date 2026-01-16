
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
@Table(name = "tbl_prod_01B_reportEarningsRange", schema = "fisheries", catalog = "velotech_v3", uniqueConstraints = @UniqueConstraint(columnNames = {
		"companyPlantUnitId", "departmentId" }))

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblPROd01BReportEarningsRange extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private TblP01HrDepartmentMaster tblP01HrDepartmentMaster;

	private String description;

	private Double amountFrom;

	private Double amountTo;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public TblPROd01BReportEarningsRange() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblPROd01BReportEarningsRange(int id) {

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
	@JoinColumn(name = "departmentId")
	public TblP01HrDepartmentMaster getTblP01HrDepartmentMaster() {

		return tblP01HrDepartmentMaster;
	}

	public void setTblP01HrDepartmentMaster(TblP01HrDepartmentMaster tblP01HrDepartmentMaster) {

		this.tblP01HrDepartmentMaster = tblP01HrDepartmentMaster;
	}

	@Column(name = "description")
	public String getDescription() {

		return this.description;
	}

	public void setDescription(String description) {

		this.description = description;
	}

	@Column(name = "amountFrom", nullable = false, precision = 12)
	public Double getAmountFrom() {

		return this.amountFrom;
	}

	public void setAmountFrom(Double amountFrom) {

		this.amountFrom = amountFrom;
	}

	@Column(name = "amountTo", nullable = false, precision = 12)
	public Double getAmountTo() {

		return amountTo;
	}

	public void setAmountTo(Double amountTo) {

		this.amountTo = amountTo;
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
