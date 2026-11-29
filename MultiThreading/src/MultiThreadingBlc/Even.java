package MultiThreadingBlc;

public class Even extends Thread{

	public void run() {
	for(int i=1; i<=100; i++)
	{
		if(i%2==0)
		{
			System.out.println(i+" Even Number is: "+getName());
		}
	}
	}
	
}
