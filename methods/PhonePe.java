class PhonePe{
    static double searchInsurancePremium(String insuranceName)
	{
	   
	   if(insuranceName == "Hdfc Ergo"){
	      return 8999.98;
	   }
	   else if(insuranceName == "star" ){   	//insuranceName.equalsIgnoreCase("star")){
         return 788.88;
	   }
	   else if(insuranceName == "Icici Lombard"){
	    return 699.99;
	   }
	   else if(insuranceName == "Aqua"){
	    return 899.99;
		}
	   else if (insuranceName == "care health"){
	     return 888.99;
	   }
	   else{
	    System.out.println("Insurance not found");
		}
		return 0.0;
	}
}