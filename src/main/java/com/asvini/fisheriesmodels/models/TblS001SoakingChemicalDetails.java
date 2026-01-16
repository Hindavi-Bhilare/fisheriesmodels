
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
@Table(name = "tbl_S001_soakingChemicalDetails", schema = "fisheries", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblS001SoakingChemicalDetails {

	private int id;

	private TblS001SoakingProductionMaster tblS001SoakingProductionMaster;

	private Integer srlno;

	private String chemical;

	private Double weight;

	private String remarks;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String enteredBy;

	private String time;

	private String clientId;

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
	@JoinColumn(name = "soakingMasterId", nullable = false)
	public TblS001SoakingProductionMaster getTblS001SoakingProductionMaster() {

		return this.tblS001SoakingProductionMaster;
	}

	public void setTblS001SoakingProductionMaster(TblS001SoakingProductionMaster tblS001SoakingProductionMaster) {

		this.tblS001SoakingProductionMaster = tblS001SoakingProductionMaster;
	}

	@Column(name = "srlno", nullable = false)
	public Integer getSrlno() {

		return srlno;
	}

	public void setSrlno(Integer srlno) {

		this.srlno = srlno;
	}

	@Column(name = "weight")
	public Double getWeight() {

		return this.weight;
	}

	public void setWeight(Double weight) {

		this.weight = weight;
	}

	@Column(name = "chemical")
	public String getChemical() {

		return chemical;
	}

	public void setChemical(String chemical) {

		this.chemical = chemical;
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

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return this.clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

}