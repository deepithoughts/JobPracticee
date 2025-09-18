package oopsConcepts;

public class EncapuslationConcept {
	
	//1) All variables should be private-- so calling through object is not possible---security reasons
	//2) for every variable there should be 2 methods( get & Set)
	//3) varaibles can be operated only through methods.
	
	private int accno; //private is for security purpose
	
	public int getAccno() {
		return accno;
	}
	public void setAccno(int accno) {
		this.accno = accno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	private String name;
	private double amount;

}
