package MultiThreadingELc;

import java.util.Scanner;

import MultiThreadingBlc.BankAccount;
import MultiThreadingBlc.Receiver;
import MultiThreadingBlc.Sender;

public class BankingSystem {

	public static void main(String[] args)    throws InterruptedException {

     Scanner sc=new Scanner(System.in);

     IO.println("Welcome to Online Banking System!!!");
     IO.println("Enter your Sendername: ");
     String senderName=sc.nextLine();
  
     IO.println("Enter your Receivername: ");
     String receiverName=sc.nextLine();
     IO.println("Enter Amount: ");
     double amount = Double.parseDouble(sc.nextLine().trim());
    
     BankAccount ba=new BankAccount(senderName, receiverName);
    
     Sender c=new Sender(ba);
     c.sendMoney(amount);
     Receiver re=new Receiver(ba);
     re.start();
     c.start();
     

c.join();
re.join();
       
       IO.println("Status: Money Transfer Completed Successfully!");
       sc.close();
  
		
	}


}
