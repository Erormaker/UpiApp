package Main;

public class BankAccount {
	
	private String accNo;
	private double balence;
	public BankAccount(String accNo, double balence) {
		this.accNo = accNo;
		this.balence = balence;
	}
	public void credit(double amount) {
		this.balence += amount;
	}
	
	public boolean debit(double amount) {
		if(amount > this.balence) {
			return false;
		}
		else {
			this.balence -= amount;
			return true;
		}
	}
	
	public String getAccNo() {
		return accNo;
	}
	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}
	public double getBalence() {
		return balence;
	}
	public void setBalence(double balence) {
		this.balence = balence;
	}
	
	
	

}
