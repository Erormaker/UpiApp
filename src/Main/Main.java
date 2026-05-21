package Main;

public class Main {

	public static void main(String[] args) {
		
		BankAccount acc1 = new BankAccount("123" ,4000);
		BankAccount acc2 = new BankAccount("098" ,3000);
		
		User vicky = new User("vicky" , "vicky@Upi",acc1);
		User vignesh= new User("vignesh" , "vignesh@Upi",acc2);
		
		UpiService Us = new UpiService();	
		Us.registeruser(vicky);
		Us.registeruser(vignesh);
		
//		vicky.checkBalence();
//		vignesh.checkBalence();
		
//		Us.sendMoney(vicky.getUpiId(),vignesh.getUpiId() ,3000);
		Us.sendMoney(vignesh.getUpiId(),vicky.getUpiId() ,3000);
		
		vicky.checkBalence();
		vignesh.checkBalence();
		
		
		

	}

}
