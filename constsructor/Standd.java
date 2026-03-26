class Standd{

  String color;
  String height;
  //default constructor
  Standd(){
    System.out.println("Constructor is invoked");
	}
	//parameterize constructor
	Standd(String height,String color){
		 this.height = height;
		 this.color = color;
	}
	
	public void displayDetails(){
	 System.out.println(height);
	 System.out.println(color);
	 }
 }