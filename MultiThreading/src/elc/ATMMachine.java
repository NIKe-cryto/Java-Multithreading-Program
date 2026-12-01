package elc;

import blc.Account;
import blc.Depositer;
import blc.Drawer;

public class ATMMachine {

	public static void main(String[] args) {
		
              Account ac=new Account();
              Drawer d=new Drawer(ac);
              Depositer d1=new Depositer(ac);
              
              d.start();
             
              d1.start();
              
	}

}
