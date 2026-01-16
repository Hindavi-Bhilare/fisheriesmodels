
package com.asvini.fisheriesmodels.models;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;

@Entity
@Table(name = "tbl_A07_bankNegotiationTypeMaster", schema = "accounts_s", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblA07BankNegotiationTypeMaster {

	private int id;

	private String name;

	private String short_;

	private boolean active;

	private boolean collection;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public TblA07BankNegotiationTypeMaster(Integer negotiationTypeId) {
		this.id = negotiationTypeId;
	}

	public TblA07BankNegotiationTypeMaster() {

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

	@Column(name = "name", nullable = false)
	public String getName() {

		return name;
	}

	public void setName(String name) {

		this.name = name;
	}

	@Column(name = "short", nullable = false)
	public String getShort_() {

		return short_;
	}

	public void setShort_(String short_) {

		this.short_ = short_;
	}

	@Column(name = "active", nullable = false)
	public boolean isActive() {

		return active;
	}

	public void setActive(boolean active) {

		this.active = active;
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

	@Column(name = "collection")
	public boolean isCollection() {

		return collection;
	}

	public void setCollection(boolean collection) {

		this.collection = collection;
	}

}
