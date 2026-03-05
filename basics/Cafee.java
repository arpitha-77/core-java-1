class Cafee {
  public static void main(String[] caf){
    String cafeName = "Sapa";
	String teaNames[] = {"Amruth Chaha","Elachi Chaha","Ginger Chaha","Masala Chaha","Lemon Chaha"};
	 
	String coffeeNames[] = {"Cappuccino","Black Coffee","Cold Coffee","Hot Coffee","Mocha","Americano","Espresso","Greek Coffee","Turkish Coffee"};
	 
	
    String snackNames[] = {"Cup Cake","Brownie","Cheese Cake","Donuts","Choconut Cookie","Butter Croissant","Pista Croissant"};
	
	
	System.out.println("The cafe name is" + cafeName);
	int noOfsnackNames =  snackNames.length;
	
	
	//looping staetements
	//for each
	for(String teaName : teaNames){
	  System.out.println(teaName);
	}
	for(String coffeeName : coffeeNames){
		System.out.println(coffeeName);
		
	}
	for(String snackName : snackNames){
		System.out.println(snackName);
	}
	
  }
}

    