
package MultiThreadingBlc;

public class BankAccount {

    private String senderName;
    private String receiverName;
    private double amount;

    private boolean isMoneyTransferred = false;
    private boolean isMoneyReceived = false;

    public BankAccount(String senderName, String receiverName) {
        this.senderName = senderName;
        this.receiverName = receiverName;
    }

    public synchronized void transferMoney(double amount) {

        this.amount = amount;

        IO.println("Money transfer processing...");
        IO.println("Sender: " + senderName);

        isMoneyTransferred = true;

        IO.println("Status: Money Transferred");

        notifyAll();

        // Sender waits for Receiver confirmation
        while (!isMoneyReceived) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        IO.println("Transaction completed successfully!");
    }

    public synchronized void receiveMoney() {

        IO.println("Welcome to Online Banking System!!!");
        IO.println(receiverName + " is waiting for money from " + senderName);

        // Receiver waits until money is transferred
        while (!isMoneyTransferred) {
            try {
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        IO.println(amount + " Money Received");
        IO.println("Status: Received");

        isMoneyReceived = true;

        notifyAll();
    }

    public String getSenderName() {
        return senderName;
    }

    public String getReceiverName() {
        return receiverName;
    }
}
