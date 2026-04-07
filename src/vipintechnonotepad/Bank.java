// Assignment 2:  Calculator Example

package vipintechnonotepad;

class Bank{
    int balance = 5000;
	
	void printBalance(){
		System.out.println("Remaining balance is " + balance + " rs.");
	}

    void debitAmt(int amount){
		balance = balance - amount;
    }

    void creditAmt(int amount){
		balance = balance + amount;
    }	
	
	public static void main(String[] args){
		Bank bank = new Bank();
		bank.debitAmt(500);
		bank.debitAmt(1500);
		bank.printBalance();
		bank.creditAmt(3000);
		bank.debitAmt(200);
		bank.printBalance();
	}		
}

