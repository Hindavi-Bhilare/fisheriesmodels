
package com.asvini.fisheriesmodels.models;

import java.io.Serializable;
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
@Table(name = "tbl_A05_UnitAccountCode", schema = "accounts_s", catalog = "velotech_v3", uniqueConstraints = @UniqueConstraint(columnNames = {
		"companyPlantUnitId" }))

@Filter(name = "ClientIdCheck", condition = ":clientIdParam= clientId ")
public class TblA05UnitAccountCode implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private int id;

	private TblA03AccountsMaster tblA03AccountsMasterByFixedAssetsProvisionAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByIgstAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByCgstAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByBankAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterBySgstAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByNegoIntrestAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByPostNegoIntrestAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByBankCommAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByAccountMasterId;

	private TblA03AccountsMaster tblA03AccountsMasterByCashAccountMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterBySgstAccountSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByIgstAccountSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByCgstAccountSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByAccountsSubMasterId;

	private TblA03AccountsSubMaster tblA03AccountsSubMasterByBankCommAccountsSubMasterId;

	private Tbl01GstStateCodeMaster tbl01GstStateCodeMaster;

	private Tbl02CompanyPlantUnit tbl02CompanyPlantUnit;

	private Double cashPaymentLimitAccount;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;

	private String clientId;

	public TblA05UnitAccountCode() {
	}

	public TblA05UnitAccountCode(int id) {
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
	@JoinColumn(name = "fixedAssetsProvisionAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByFixedAssetsProvisionAccountMasterId() {

		return this.tblA03AccountsMasterByFixedAssetsProvisionAccountMasterId;
	}

	public void setTblA03AccountsMasterByFixedAssetsProvisionAccountMasterId(
			TblA03AccountsMaster tblA03AccountsMasterByFixedAssetsProvisionAccountMasterId) {

		this.tblA03AccountsMasterByFixedAssetsProvisionAccountMasterId = tblA03AccountsMasterByFixedAssetsProvisionAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "exchangeDifferenceRealizedAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId() {

		return this.tblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId;
	}

	public void setTblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId(
			TblA03AccountsMaster tblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId) {

		this.tblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId = tblA03AccountsMasterByExchangeDifferenceRealizedAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "igstAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByIgstAccountMasterId() {

		return this.tblA03AccountsMasterByIgstAccountMasterId;
	}

	public void setTblA03AccountsMasterByIgstAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByIgstAccountMasterId) {

		this.tblA03AccountsMasterByIgstAccountMasterId = tblA03AccountsMasterByIgstAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "exchangeDifferenceUnrealizedAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId() {

		return this.tblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId;
	}

	public void setTblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId(
			TblA03AccountsMaster tblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId) {

		this.tblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId = tblA03AccountsMasterByExchangeDifferenceUnrealizedAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cgstAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByCgstAccountMasterId() {

		return this.tblA03AccountsMasterByCgstAccountMasterId;
	}

	public void setTblA03AccountsMasterByCgstAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByCgstAccountMasterId) {

		this.tblA03AccountsMasterByCgstAccountMasterId = tblA03AccountsMasterByCgstAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "bankAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByBankAccountMasterId() {

		return this.tblA03AccountsMasterByBankAccountMasterId;
	}

	public void setTblA03AccountsMasterByBankAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByBankAccountMasterId) {

		this.tblA03AccountsMasterByBankAccountMasterId = tblA03AccountsMasterByBankAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sgstAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterBySgstAccountMasterId() {

		return this.tblA03AccountsMasterBySgstAccountMasterId;
	}

	public void setTblA03AccountsMasterBySgstAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterBySgstAccountMasterId) {

		this.tblA03AccountsMasterBySgstAccountMasterId = tblA03AccountsMasterBySgstAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "negoIntrestAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByNegoIntrestAccountMasterId() {

		return this.tblA03AccountsMasterByNegoIntrestAccountMasterId;
	}

	public void setTblA03AccountsMasterByNegoIntrestAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByNegoIntrestAccountMasterId) {

		this.tblA03AccountsMasterByNegoIntrestAccountMasterId = tblA03AccountsMasterByNegoIntrestAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "postNegoIntrestAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByPostNegoIntrestAccountMasterId() {

		return this.tblA03AccountsMasterByPostNegoIntrestAccountMasterId;
	}

	public void setTblA03AccountsMasterByPostNegoIntrestAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByPostNegoIntrestAccountMasterId) {

		this.tblA03AccountsMasterByPostNegoIntrestAccountMasterId = tblA03AccountsMasterByPostNegoIntrestAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "bankCommAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByBankCommAccountMasterId() {

		return this.tblA03AccountsMasterByBankCommAccountMasterId;
	}

	public void setTblA03AccountsMasterByBankCommAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByBankCommAccountMasterId) {

		this.tblA03AccountsMasterByBankCommAccountMasterId = tblA03AccountsMasterByBankCommAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountMasterId", nullable = false)
	public TblA03AccountsMaster getTblA03AccountsMasterByAccountMasterId() {

		return this.tblA03AccountsMasterByAccountMasterId;
	}

	public void setTblA03AccountsMasterByAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByAccountMasterId) {

		this.tblA03AccountsMasterByAccountMasterId = tblA03AccountsMasterByAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cashAccountMasterId")
	public TblA03AccountsMaster getTblA03AccountsMasterByCashAccountMasterId() {

		return this.tblA03AccountsMasterByCashAccountMasterId;
	}

	public void setTblA03AccountsMasterByCashAccountMasterId(TblA03AccountsMaster tblA03AccountsMasterByCashAccountMasterId) {

		this.tblA03AccountsMasterByCashAccountMasterId = tblA03AccountsMasterByCashAccountMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "exchangeDifferenceUnrealizedAccountSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId() {

		return this.tblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId;
	}

	public void setTblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId(
			TblA03AccountsSubMaster tblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId) {

		this.tblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId = tblA03AccountsSubMasterByExchangeDifferenceUnrealizedAccountSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "exchangeDifferenceRealizedAccountSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId() {

		return this.tblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId;
	}

	public void setTblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId(
			TblA03AccountsSubMaster tblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId) {

		this.tblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId = tblA03AccountsSubMasterByExchangeDifferenceRealizedAccountSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "fixedAssetsProvisionAccountsSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId() {

		return this.tblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId;
	}

	public void setTblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId(
			TblA03AccountsSubMaster tblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId) {

		this.tblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId = tblA03AccountsSubMasterByFixedAssetsProvisionAccountsSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "sgstAccountSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterBySgstAccountSubMasterId() {

		return this.tblA03AccountsSubMasterBySgstAccountSubMasterId;
	}

	public void setTblA03AccountsSubMasterBySgstAccountSubMasterId(TblA03AccountsSubMaster tblA03AccountsSubMasterBySgstAccountSubMasterId) {

		this.tblA03AccountsSubMasterBySgstAccountSubMasterId = tblA03AccountsSubMasterBySgstAccountSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "igstAccountSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByIgstAccountSubMasterId() {

		return this.tblA03AccountsSubMasterByIgstAccountSubMasterId;
	}

	public void setTblA03AccountsSubMasterByIgstAccountSubMasterId(TblA03AccountsSubMaster tblA03AccountsSubMasterByIgstAccountSubMasterId) {

		this.tblA03AccountsSubMasterByIgstAccountSubMasterId = tblA03AccountsSubMasterByIgstAccountSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "cgstAccountSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByCgstAccountSubMasterId() {

		return this.tblA03AccountsSubMasterByCgstAccountSubMasterId;
	}

	public void setTblA03AccountsSubMasterByCgstAccountSubMasterId(TblA03AccountsSubMaster tblA03AccountsSubMasterByCgstAccountSubMasterId) {

		this.tblA03AccountsSubMasterByCgstAccountSubMasterId = tblA03AccountsSubMasterByCgstAccountSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "negoIntrestAccountsSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId() {

		return this.tblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId;
	}

	public void setTblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId(
			TblA03AccountsSubMaster tblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId) {

		this.tblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId = tblA03AccountsSubMasterByNegoIntrestAccountsSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "postNegoIntrestAccountsSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId() {

		return this.tblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId;
	}

	public void setTblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId(
			TblA03AccountsSubMaster tblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId) {

		this.tblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId = tblA03AccountsSubMasterByPostNegoIntrestAccountsSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "accountsSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByAccountsSubMasterId() {

		return this.tblA03AccountsSubMasterByAccountsSubMasterId;
	}

	public void setTblA03AccountsSubMasterByAccountsSubMasterId(TblA03AccountsSubMaster tblA03AccountsSubMasterByAccountsSubMasterId) {

		this.tblA03AccountsSubMasterByAccountsSubMasterId = tblA03AccountsSubMasterByAccountsSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "bankCommAccountsSubMasterId")
	public TblA03AccountsSubMaster getTblA03AccountsSubMasterByBankCommAccountsSubMasterId() {

		return this.tblA03AccountsSubMasterByBankCommAccountsSubMasterId;
	}

	public void setTblA03AccountsSubMasterByBankCommAccountsSubMasterId(
			TblA03AccountsSubMaster tblA03AccountsSubMasterByBankCommAccountsSubMasterId) {

		this.tblA03AccountsSubMasterByBankCommAccountsSubMasterId = tblA03AccountsSubMasterByBankCommAccountsSubMasterId;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = " gstStateCodeId")
	public Tbl01GstStateCodeMaster getTbl01GstStateCodeMaster() {

		return tbl01GstStateCodeMaster;
	}

	public void setTbl01GstStateCodeMaster(Tbl01GstStateCodeMaster tbl01GstStateCodeMaster) {

		this.tbl01GstStateCodeMaster = tbl01GstStateCodeMaster;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "companyPlantUnitId", nullable = false)
	public Tbl02CompanyPlantUnit getTbl02CompanyPlantUnit() {

		return this.tbl02CompanyPlantUnit;
	}

	public void setTbl02CompanyPlantUnit(Tbl02CompanyPlantUnit tbl02CompanyPlantUnit) {

		this.tbl02CompanyPlantUnit = tbl02CompanyPlantUnit;
	}

	@Column(name = "cashPaymentLimitAccount", precision = 12)
	public Double getCashPaymentLimitAccount() {

		return this.cashPaymentLimitAccount;
	}

	public void setCashPaymentLimitAccount(Double cashPaymentLimitAccount) {

		this.cashPaymentLimitAccount = cashPaymentLimitAccount;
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

}
