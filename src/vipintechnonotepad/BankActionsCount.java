// Assignment 5

package vipintechnonotepad;

class BankActionsCount{
    int balance = 5000;
	int dCount = 0;
	int cCount = 0;
	int pCount = 0;

    void debitAmt(int amount){
		balance = balance - amount;
		dCount++;
    }

    void creditAmt(int amount){
		balance = balance + amount;
		cCount++;
    }	
	
	void printBalance(){
		System.out.println("Remaining balance is " + balance + " rs.");
		pCount++;
	}
	
	void displayCount(){
		System.out.println("DebitAmt = " + dCount + ", CreditAmt = " + cCount + ", PrintBalance = " + pCount);
	}
	
	public static void main(String[] args){
		BankActionsCount bankActionCount = new BankActionsCount();
		bankActionCount.debitAmt(500);
		bankActionCount.debitAmt(1500);
		bankActionCount.printBalance();
		bankActionCount.creditAmt(3000);
		bankActionCount.debitAmt(200);
		bankActionCount.printBalance();
		bankActionCount.displayCount();
	}		
}

