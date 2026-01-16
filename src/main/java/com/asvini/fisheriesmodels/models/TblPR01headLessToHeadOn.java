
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
@Table(name = "tbl_PR01_headLessToHeadOn", schema = "fisheries", catalog = "velotech_v3", uniqueConstraints = @UniqueConstraint(columnNames = {
		"companyPlantUnitId", }))

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblPR01headLessToHeadOn extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Double headOn;

	private Double headLess;

	private Double yieldPercentage;

	private Double waterLossPercentage;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public TblPR01headLessToHeadOn() {

		super();
		// TODO Auto-generated constructor stub
	}

	public TblPR01headLessToHeadOn(int id) {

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

		return this.tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}

	@Column(name = "headOn", nullable = false, precision = 12)
	public Double getHeadOn() {

		return this.headOn;
	}

	public void setHeadOn(Double headOn) {

		this.headOn = headOn;
	}

	@Column(name = "headLess", nullable = false, precision = 12)
	public Double getHeadLess() {

		return this.headLess;
	}

	public void setHeadLess(Double headLess) {

		this.headLess = headLess;
	}

	@Column(name = "yieldPercentage", precision = 12)
	public Double getYieldPercentage() {

		return this.yieldPercentage;
	}

	public void setYieldPercentage(Double yieldPercentage) {

		this.yieldPercentage = yieldPercentage;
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

	@Column(name = "waterLossPercentage", precision = 12)
	public Double getWaterLossPercentage() {

		return this.waterLossPercentage;
	}

	public void setWaterLossPercentage(Double waterLossPercentage) {

		this.waterLossPercentage = waterLossPercentage;
	}

}
