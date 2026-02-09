package app.user;

import java.util.List;

import app.bills.Bill;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "USERS")
public class User {

	@Id
	@Column(name = "user_id")
	private String userId;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "password")
	private String password;
	
	@Column(name = "pan_details")
	private String panDetails;
	
	@Column(name = "bank_account")
	private String bankAccountNumber;
	
	@Column(name = "ifsc_code")
	private String ifscCode;
	
	@Column(name = "banking_partner")
	private String bankingPartner;
	
	@Column(name = "failed_attempts")
	private int failedAttempts;
	
	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	private UserStatus status;
	
//	@OneToMany(mappedBy="user")
//    private List<Bill> bills;
//
//	public List<Bill> getBills() {
//		return bills;
//	}
//
//	public void setBills(List<Bill> bills) {
//		this.bills = bills;
//	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getPanDetails() {
		return panDetails;
	}

	public void setPanDetails(String panDetails) {
		this.panDetails = panDetails;
	}

	public String getBankAccountNumber() {
		return bankAccountNumber;
	}

	public void setBankAccountNumber(String bankAccountNumber) {
		this.bankAccountNumber = bankAccountNumber;
	}

	public String getIfscCode() {
		return ifscCode;
	}

	public void setIfscCode(String ifscCode) {
		this.ifscCode = ifscCode;
	}

	public String getBankingPartner() {
		return bankingPartner;
	}

	public void setBankingPartner(String bankingPartner) {
		this.bankingPartner = bankingPartner;
	}

	public int getFailedAttempts() {
		return failedAttempts;
	}

	public void setFailedAttempts(int failedAttempts) {
		this.failedAttempts = failedAttempts;
	}

	public UserStatus getStatus() {
		return status;
	}

	public void setStatus(UserStatus status) {
		this.status = status;
	}
}