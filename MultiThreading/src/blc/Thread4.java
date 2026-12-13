package blc;

public class Thread4 extends Thread{
	
	SharedClass sc;
	public Thread4(SharedClass sc)
	{
		this.sc=sc;
	}
	
		
	
	@Override
	public void run()
	{
       sc.norFizzBuzz();

	}

}
