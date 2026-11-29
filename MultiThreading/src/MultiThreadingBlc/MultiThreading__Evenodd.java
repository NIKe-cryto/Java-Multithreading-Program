package MultiThreadingBlc;

public class MultiThreading__Evenodd extends Thread {
	
	@Override
	public void run()
	{
		for(int i=1; i<=100; i++)
		{
			if(i%2!=0)
			{
				System.out.println("Odd Number: "+i);
			}
		}
	}

	public static void main(String[] args) {
		

		
		MultiThreading__Evenodd mt=new MultiThreading__Evenodd();
		mt.start();
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		for(int i=1; i<=100; i++)
		{
			if(i%2==0)
			{
				System.out.println("Even Number: "+i);
			}
		}
	}
	

}
