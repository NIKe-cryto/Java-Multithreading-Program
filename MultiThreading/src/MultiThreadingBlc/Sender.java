package MultiThreadingBlc;

public class Sender extends Thread{

	private BankAccount account;
	private double amount;
	public Sender(BankAccount account) {
		super();
		this.account = account;
	}
	
	public void sendMoney(double amount)
	{
		this.amount=amount;


		
	}
	@Override
	public void run()
	{
	  account.transferMoney(amount);
	}
	
	
}
