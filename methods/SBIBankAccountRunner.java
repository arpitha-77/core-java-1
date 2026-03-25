class SBIBankAccountRunner{

public static void main(String[] bank){
	
	double balance = SBIBankAccount.getBalance();
	System.out.println("The Available balance is:" + balance);
 

  SBIBankAccount.credit(5000.0);
 balance = SBIBankAccount.getBalance();
 System.out.println("The Available balance after credit is:" + balance);
 
 SBIBankAccount.debit(1500.0);
 balance = SBIBankAccount.getBalance();
 System.out.println("The Available balance after debit is:" + balance);
 
 SBIBankAccount.credit(1000.0);
 balance = SBIBankAccount.getBalance();
 System.out.println("The Available balance after credit is:" + balance);
 
 SBIBankAccount.debit(350.0);
 balance = SBIBankAccount.getBalance();
 System.out.println("The Available balance after debit is:" + balance);
 
 SBIBankAccount.credit(0.0);
 balance = SBIBankAccount.getBalance();
 System.out.println("The Available balance after credit is:" + balance);
 
}

}