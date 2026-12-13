package blc;

public class SharedClass {

   int number = 1;
	    int limit;

	    
	    public SharedClass(int number,int limit)
	    {
	    	this.number=number;
	        this.limit = limit;
	    }
	   
	        public synchronized void Fizz() {

	            while (number <= limit) {

	                // Check whether current number is divisible by 3 only
	                while (number <= limit &&!(number % 3 == 0 && number % 5 != 0)) {

	                    try {
	                        wait();
	                    } 
	                    catch (InterruptedException e) {
	                        Thread.currentThread().interrupt();
	                        return;
	                    }
	                }

	                // Stop when range is completed
	                if (number > limit) {
	                    return;
	                }

	                IO.println("Fizz");

	                number++;

	                notifyAll();
	            }
	        }
	       


	        public synchronized void Buzz() {

	            while (number <= limit) {

	                // Check whether current number is divisible by 3 only
	                while (number <= limit &&
	                       !(number % 5 == 0 && number % 3 != 0)) {

	                    try {
	                        wait();
	                    } 
	                    catch (InterruptedException e) {
	                        Thread.currentThread().interrupt();
	                        return;
	                    }
	                }

	                // Stop when range is completed
	                if (number > limit) {
	                    return;
	                }

	                IO.println("Buzz");

	                number++;

	                notifyAll();
	            }
	        }

	        public synchronized void FizzBuzz() {

	            while (number <= limit) {

	                // Check whether current number is divisible by 3 only
	                while (number <= limit &&
	                       !(number % 3 == 0 && number % 5 == 0)) {

	                    try {
	                        wait();
	                    } 
	                    catch (InterruptedException e) {
	                        Thread.currentThread().interrupt();
	                        return;
	                    }
	                }

	                // Stop when range is completed
	                if (number > limit) {
	                    return;
	                }

	                IO.println("FizzBuzz");

	                number++;

	                notifyAll();
	            }
	        }

	        public synchronized void norFizzBuzz() {

	            while (number <= limit) {

	                // Check whether current number is divisible by 3 only
	                while (number <= limit &&
	                       !(number % 3 != 0 && number % 5 != 0)) {

	                    try {
	                        wait();
	                    } 
	                    catch (InterruptedException e) {
	                        Thread.currentThread().interrupt();
	                        return;
	                    }
	                }

	                // Stop when range is completed
	                if (number > limit) {
	                    return;
	                }

	                IO.println("Not diviisble by 5 and 3 both");

	                number++;

	                notifyAll();
	            }
	        }
	    }
	    
	   






