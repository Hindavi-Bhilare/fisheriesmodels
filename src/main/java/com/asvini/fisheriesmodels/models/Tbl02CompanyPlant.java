
package com.asvini.fisheriesmodels.models;
// Generated Jul 4, 2019 2:37:08 PM by Hibernate Tools 4.3.1.Final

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
@Table(name = "tbl_02_companyPlant", schema = "dbo", catalog = "velotech_v3")

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class Tbl02CompanyPlant extends BaseEntity implements java.io.Serializable {

	private int id;

	private Tbl02Company tbl02Company;

	private String plantName;

	private String plantCode;

	private String address1;

	private String city;

	private String state;

	private String country;

	private String postalCode;

	private String email;

	private String mobileNo;

	private String contactPhone;

	private String tinNo;

	private String panNo;

	private Integer exportInvoiceStartNumber;

	private String portOfLoading;

	private String countryOfOrigin;

	private String iecCode;

	private String authorisedSignatoryName;

	private String authorisedSignatoryDesignation;

	private String authorisedContactDetails;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String orderPrefix;

	private String orderSuffix;

	private String clientId;
	
	private Boolean checkCtnProdn;

	public Tbl02CompanyPlant() {
	}

	public Tbl02CompanyPlant(Integer companyPlantId) {
		this.id = companyPlantId;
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
	@JoinColumn(name = "companyId")
	public Tbl02Company getTbl02Company() {

		return this.tbl02Company;
	}

	public void setTbl02Company(Tbl02Company tbl02Company) {

		this.tbl02Company = tbl02Company;
	}

	@Column(name = "plantName", length = 100)
	public String getPlantName() {

		return this.plantName;
	}

	public void setPlantName(String plantName) {

		this.plantName = plantName;
	}

	@Column(name = "plantCode", length = 10)
	public String getPlantCode() {

		return this.plantCode;
	}

	public void setPlantCode(String plantCode) {

		this.plantCode = plantCode;
	}

	@Column(name = "address1")
	public String getAddress1() {

		return this.address1;
	}

	public void setAddress1(String address1) {

		this.address1 = address1;
	}

	@Column(name = "city", length = 50)
	public String getCity() {

		return this.city;
	}

	public void setCity(String city) {

		this.city = city;
	}

	@Column(name = "state", length = 50)
	public String getState() {

		return this.state;
	}

	public void setState(String state) {

		this.state = state;
	}

	@Column(name = "country", length = 50)
	public String getCountry() {

		return this.country;
	}

	public void setCountry(String country) {

		this.country = country;
	}

	@Column(name = "postalCode", length = 50)
	public String getPostalCode() {

		return this.postalCode;
	}

	public void setPostalCode(String postalCode) {

		this.postalCode = postalCode;
	}

	@Column(name = "email", length = 50)
	public String getEmail() {

		return this.email;
	}

	public void setEmail(String email) {

		this.email = email;
	}

	@Column(name = "mobileNo", length = 50)
	public String getMobileNo() {

		return this.mobileNo;
	}

	public void setMobileNo(String mobileNo) {

		this.mobileNo = mobileNo;
	}

	@Column(name = "contactPhone", length = 50)
	public String getContactPhone() {

		return this.contactPhone;
	}

	public void setContactPhone(String contactPhone) {

		this.contactPhone = contactPhone;
	}

	@Column(name = "tinNo", length = 50)
	public String getTinNo() {

		return this.tinNo;
	}

	public void setTinNo(String tinNo) {

		this.tinNo = tinNo;
	}

	@Column(name = "panNo", length = 50)
	public String getPanNo() {

		return this.panNo;
	}

	public void setPanNo(String panNo) {

		this.panNo = panNo;
	}

	@Column(name = "createdBy", length = 50)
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

	@Column(name = "modifiedBy", length = 50)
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

	@Column(name = "orderPrefix", length = 10)
	public String getOrderPrefix() {

		return this.orderPrefix;
	}

	public void setOrderPrefix(String orderPrefix) {

		this.orderPrefix = orderPrefix;
	}

	@Column(name = "orderSuffix", length = 10)
	public String getOrderSuffix() {

		return this.orderSuffix;
	}

	public void setOrderSuffix(String orderSuffix) {

		this.orderSuffix = orderSuffix;
	}

	@Column(name = "clientId", nullable = false, length = 50)
	public String getClientId() {

		return this.clientId;
	}

	public void setClientId(String clientId) {

		this.clientId = clientId;
	}

	@Column(name = "exportInvoiceStartNumber")
	public Integer getExportInvoiceStartNumber() {

		return exportInvoiceStartNumber;
	}

	public void setExportInvoiceStartNumber(Integer exportInvoiceStartNumber) {

		this.exportInvoiceStartNumber = exportInvoiceStartNumber;
	}

	@Column(name = "portOfLoading")
	public String getPortOfLoading() {

		return portOfLoading;
	}

	public void setPortOfLoading(String portOfLoading) {

		this.portOfLoading = portOfLoading;
	}

	@Column(name = "countryOfOrigin")
	public String getCountryOfOrigin() {

		return countryOfOrigin;
	}

	public void setCountryOfOrigin(String countryOfOrigin) {

		this.countryOfOrigin = countryOfOrigin;
	}

	@Column(name = "iecCode")
	public String getIecCode() {

		return iecCode;
	}

	public void setIecCode(String iecCode) {

		this.iecCode = iecCode;
	}

	@Column(name = "authorisedSignatoryName")
	public String getAuthorisedSignatoryName() {

		return authorisedSignatoryName;
	}

	public void setAuthorisedSignatoryName(String authorisedSignatoryName) {

		this.authorisedSignatoryName = authorisedSignatoryName;
	}

	@Column(name = "authorisedSignatoryDesignation")
	public String getAuthorisedSignatoryDesignation() {

		return authorisedSignatoryDesignation;
	}

	public void setAuthorisedSignatoryDesignation(String authorisedSignatoryDesignation) {

		this.authorisedSignatoryDesignation = authorisedSignatoryDesignation;
	}

	@Column(name = "authorisedContactDetails")
	public String getAuthorisedContactDetails() {

		return authorisedContactDetails;
	}

	public void setAuthorisedContactDetails(String authorisedContactDetails) {

		this.authorisedContactDetails = authorisedContactDetails;
	}

	@Column(name = "checkCtnProdn")
	public Boolean getCheckCtnProdn() {
		return checkCtnProdn;
	}

	public void setCheckCtnProdn(Boolean checkCtnProdn) {
		this.checkCtnProdn = checkCtnProdn;
	}

}
