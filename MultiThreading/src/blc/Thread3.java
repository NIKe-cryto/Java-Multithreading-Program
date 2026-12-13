package blc;

public class Thread3 extends Thread{
	SharedClass sc;
	public Thread3(SharedClass sc)
	{
		this.sc=sc;
	}
	
		
	
	@Override
	public void run()
	{
       sc.FizzBuzz();

	}


}
