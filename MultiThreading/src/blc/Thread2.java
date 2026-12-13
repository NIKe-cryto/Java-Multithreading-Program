package blc;

public class Thread2 extends Thread{

SharedClass sc;
	public Thread2(SharedClass sc)
	{
		this.sc=sc;
	}
	
		
	
	@Override
	public void run()
	{
       sc.Buzz();

	}

}
