class SBIBankAccount {
  static double balance;
  
static double getBalance(){
     return balance;
}
   static void credit(double amount){
     if(amount > 0){
	 balance = balance + amount;
   }
   
   else {
     System.out.println("Insufficient Balnce");
	 }
   }
   static void debit(double amount){
     balance = balance - amount;
      } 

 }