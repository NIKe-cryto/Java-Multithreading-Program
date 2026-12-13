package blc;

public class Thread1 extends Thread{
	SharedClass sc;
	public Thread1(SharedClass sc)
	{
		this.sc=sc;
	}
	
		
	
	@Override
	public void run()
	{
       sc.Fizz();

	}

}
