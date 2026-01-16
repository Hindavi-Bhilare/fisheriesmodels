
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
@Table(name = "tbl_03_gradeProductPcsPerKg", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl03GradeProductPcsPerKg extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl010ProductTypeMaster tbl010ProductTypeMaster;

	private Tbl03GradeMaster tbl03GradeMaster;

	private TblProd01ProductionProcess tblProd01ProductionProcess;

	private Double countPerKg;

	private Double countPerLbs;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public Tbl03GradeProductPcsPerKg() {

		super();
	}

	public Tbl03GradeProductPcsPerKg(int id) {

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
	@JoinColumn(name = "productTypeId", nullable = false)
	public Tbl010ProductTypeMaster getTbl010ProductTypeMaster() {

		return tbl010ProductTypeMaster;
	}

	public void setTbl010ProductTypeMaster(Tbl010ProductTypeMaster tbl010ProductTypeMaster) {

		this.tbl010ProductTypeMaster = tbl010ProductTypeMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "gradeMasterId", nullable = false)
	public Tbl03GradeMaster getTbl03GradeMaster() {

		return tbl03GradeMaster;
	}

	public void setTbl03GradeMaster(Tbl03GradeMaster tbl03GradeMaster) {

		this.tbl03GradeMaster = tbl03GradeMaster;
	}

	@Column(name = "countPerKg", nullable = false, precision = 12)
	public Double getCountPerKg() {

		return countPerKg;
	}

	public void setCountPerKg(Double countPerKg) {

		this.countPerKg = countPerKg;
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

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "processId", nullable = false)
	public TblProd01ProductionProcess getTblProd01ProductionProcess() {

		return tblProd01ProductionProcess;
	}

	public void setTblProd01ProductionProcess(TblProd01ProductionProcess tblProd01ProductionProcess) {

		this.tblProd01ProductionProcess = tblProd01ProductionProcess;
	}

	@Column(name = "countPerLbs", nullable = false, precision = 12)
	public Double getCountPerLbs() {

		return countPerLbs;
	}

	public void setCountPerLbs(Double countPerLbs) {

		this.countPerLbs = countPerLbs;
	}

}
