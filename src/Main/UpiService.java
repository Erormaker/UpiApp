package Main;
import java.util.*;

public class UpiService {
	
	//testUpiId1;
	//testUpiId2;
	private Map<String , User> map = new HashMap<>();
	
	public void registeruser(User user) {
		
		map.put(user.getUpiId(), user);
	}
	
	public void sendMoney(String senderUpi , String reciverUpi , double amount) {
		
		User senderUser = map.get(senderUpi);
		User reciverUser = map.get(reciverUpi);
		
		boolean success = senderUser.getBankAccount().debit(amount);
		
		if(!success) {
			//Failed
			Transiction t = new Transiction(senderUser , reciverUser , amount ," FAILED ");
			t.PrintTransition();
			return;
		}
		else {
			reciverUser.getBankAccount().credit(amount);
			if(senderUser.equals(reciverUser)) {
				System.out.println("UpiId is Same: You can't Send Money to Your own Account " );
			}
			else {
			Transiction t = new Transiction(senderUser , reciverUser , amount ," SUCCESS ");
			t.PrintTransition();
			}
			
		}
		
	}

}
