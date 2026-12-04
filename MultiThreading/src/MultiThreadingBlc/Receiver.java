package MultiThreadingBlc;

public class Receiver extends Thread{

	private BankAccount account;

	public Receiver(BankAccount account) {
		super();
		this.account = account;
	}
	
	@Override
	public void run()
	{
		account.receiveMoney();
	}
}
