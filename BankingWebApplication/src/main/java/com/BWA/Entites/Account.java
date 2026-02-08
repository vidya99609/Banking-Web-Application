package com.BWA.Entites;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Account {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
   private long acnum;
   
   @Column(nullable =false)	
   private String acholdername;
   private int acholderage;
   private String acholderaddress;
   @Column(unique =true, nullable= false)
   private long acholderaadharnum;
   private String acholdergender;
   private double acbalance;
   @Override
public String toString() {
	return "Account [acnum=" + acnum + ", acholdername=" + acholdername + ", acholderage=" + acholderage
			+ ", acholderaddress=" + acholderaddress + ", acholderaadharnum=" + acholderaadharnum + ", acholdergender="
			+ acholdergender + ", acbalance=" + acbalance + "]";
}
   public Account() {
	super();
	// TODO Auto-generated constructor stub
}
   public Account(long acnum, String acholdername, int acholderage, String acholderaddress, long acholderaadharnum,
		String acholdergender, double acbalance) {
	super();
	this.acnum = acnum;
	this.acholdername = acholdername;
	this.acholderage = acholderage;
	this.acholderaddress = acholderaddress;
	this.acholderaadharnum = acholderaadharnum;
	this.acholdergender = acholdergender;
	this.acbalance = acbalance;
   }
   public long getAcnum() {
	return acnum;
   }
   public void setAcnum(long acnum) {
	this.acnum = acnum;
   }
   public String getAcholdername() {
	return acholdername;
   }
   public void setAcholdername(String acholdername) {
	this.acholdername = acholdername;
   }
   public int getAcholderage() {
	return acholderage;
   }
   public void setAcholderage(int acholderage) {
	this.acholderage = acholderage;
   }
   public String getAcholderaddress() {
	return acholderaddress;
   }
   public void setAcholderaddress(String acholderaddress) {
	this.acholderaddress = acholderaddress;
   }
   public long getAcholderaadharnum() {
	return acholderaadharnum;
   }
   public void setAcholderaadharnum(long acholderaadharnum) {
	this.acholderaadharnum = acholderaadharnum;
   }
   public String getAcholdergender() {
	return acholdergender;
   }
   public void setAcholdergender(String acholdergender) {
	this.acholdergender = acholdergender;
   }
   public double getAcbalance() {
	return acbalance;
   }
   public void setAcbalance(double acbalance) {
	this.acbalance = acbalance;
   }

}
