package com.BWA.Entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "loan")
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "loan_id")
    private Integer loanId;
    private String name;
    private String email;
    private String mobile;
    private String accountNo;
    private int age;
    private String address;
    private long aadhar;
    private String loantype;
    private double loanamount;
    private int tenure;
    private double income;
    private String purpose;
    private String loanStatus = "Pending"; 
    

    @Override
	public String toString() {
		return "Loan [loanId=" + loanId + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", accountNo="
				+ accountNo + ", age=" + age + ", address=" + address + ", aadhar=" + aadhar + ", loantype=" + loantype
				+ ", loanamount=" + loanamount + ", tenure=" + tenure + ", income=" + income + ", purpose=" + purpose
				+ ", loanStatus=" + loanStatus + "]";
	}
    public Loan() {
        
    }
    

	public Loan(int loanId, String name, String email, String mobile, String accountNo, int age, String address,
			long aadhar, String loantype, double loanamount, int tenure, double income, String purpose,
			String loanStatus) {
		super();
		this.loanId = loanId;
		this.name = name;
		this.email = email;
		this.mobile = mobile;
		this.accountNo = accountNo;
		this.age = age;
		this.address = address;
		this.aadhar = aadhar;
		this.loantype = loantype;
		this.loanamount = loanamount;
		this.tenure = tenure;
		this.income = income;
		this.purpose = purpose;
		this.loanStatus = loanStatus;
	}
    public int getLoanId() {
        return loanId;
    }
    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getMobile() {
        return mobile;
    }
    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
    public String getAccountNo() {
        return accountNo;
    }
    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public long getAadhar() {
        return aadhar;
    }
    public void setAadhar(long aadhar) {
        this.aadhar = aadhar;
    }
    public String getLoantype() {
        return loantype;
    }
    public void setLoantype(String loantype) {
        this.loantype = loantype;
    }
    public double getLoanamount() {
        return loanamount;
    }
    public void setLoanamount(double loanamount) {
        this.loanamount = loanamount;
    }
    public int getTenure() {
        return tenure;
    }
    public void setTenure(int tenure) {
        this.tenure = tenure;
    }
    public double getIncome() {
        return income;
    }
    public void setIncome(double income) {
        this.income = income;
    }
    public String getPurpose() {
        return purpose;
    }
    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }
    public String getLoanStatus() {
        return loanStatus;
    }
    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }
}
