class Facebook {

   static void createAccount(String firstname,String lastname,String dateofbirth ,String gender,long phonenumber,String email){
    System.out.println("The users first name is:"+ firstname);
	System.out.println("The users last name is:"+ lastname);
	System.out.println("The users date of birth is:"+ dateofbirth);
	System.out.println("The users gender is :"+ gender);
	System.out.println("The users phone number is:"+ phonenumber);
	System.out.println("The users email is:"+ email);
  }
  
      public static void main (String[] arg){
      Facebook.createAccount("Arpitha", "SB", "12-03-2004", "Female",
                         9876543210L, "arpitha@gmail.com");
      

  
  


}
}