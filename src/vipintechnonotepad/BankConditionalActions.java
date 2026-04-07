// Assignment 2:  BankConditionalActions

package vipintechnonotepad;

class BankConditionalActions{
	int balance = 3000;
	int dCount = 0;
	int cCount = 0;
	int maxCreditAmt = 5000;
	
	void debitAmt(int amount){
		if(balance >= amount){
			balance = balance - amount;			
			System.out.println("Debit operation for amount " + amount + " rs successfully.");
			dCount++;
		}else{
				System.out.println("InSufficient balance, user requested " + amount + " rs, current balance " + balance + " rs.");
			}	
    }

    void creditAmt(int amount){
		if(maxCreditAmt >= amount){
			balance = balance + amount;
			System.out.println( amount + " rs successfully credited.");
			cCount++;
		}else{
			    System.out.println("Maximum credit amount should be equal or less than " + maxCreditAmt + ".");
		    }
    }	
	
	void display(){
		System.out.println("Debit Operation = " + dCount + ", Credit Operation = " + cCount + ", Current balance = " + balance + ".");
	}
	
	public static void main(String[] args){
		BankConditionalActions bankConditionalActions = new BankConditionalActions();
		bankConditionalActions.debitAmt(2000);
        bankConditionalActions.debitAmt(1500);
        bankConditionalActions.creditAmt(6000);
        bankConditionalActions.creditAmt(4500);
        bankConditionalActions.debitAmt(1000);
        bankConditionalActions.display();
	}
}