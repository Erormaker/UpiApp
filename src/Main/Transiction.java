package Main;

public class Transiction {

	private User sender;
	private User reciver;
	private double amount;
	private String status;
	
	public Transiction(User sender, User reciver, double amount, String status) {
		this.sender = sender;
		this.reciver = reciver;
		this.amount = amount;
		this.status = status;
	}
	
	public void PrintTransition() {
		System.out.println("Transiction: " + sender.getName()+" -> "+reciver.getName()+" Rs. " + amount +" status :" + status);
	}
	
	
}
