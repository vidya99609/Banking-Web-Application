package com.BWA.Entites;

import jakarta.persistence.*;

@Entity
@Table(name = "atm")
public class Atm {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private int pin;
    private String name;
    private String address;
    private String accountNumber;
    private String cardType;
    private String validThru;
	@Override
	public String toString() {
		return "Atm [id=" + id + ", pin=" + pin + ", name=" + name + ", address=" + address + ", accountNumber="
				+ accountNumber + ", cardType=" + cardType + ", validThru=" + validThru + "]";
	}
	
	public Atm() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Atm(Long id, int pin, String name, String address, String accountNumber, String cardType, String validThru) {
		super();
		this.id = id;
		this.pin = pin;
		this.name = name;
		this.address = address;
		this.accountNumber = accountNumber;
		this.cardType = cardType;
		this.validThru = validThru;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getCardType() {
		return cardType;
	}

	public void setCardType(String cardType) {
		this.cardType = cardType;
	}

	public String getValidThru() {
		return validThru;
	}

	public void setValidThru(String validThru) {
		this.validThru = validThru;
	}
	

   
}
