class CarromBoardExecutor{

  public static void main(String[] args){
  //class name is datatype ->object reference type
  //ClassName ref = new ClassName();
     CarromBoard board= new CarromBoard();
	 //ref variable.property
	 board.boardId = 1;
	 board.price = 7908.00;
	 board.brandName = "JTC";
	 board.noOfHoles = 4;
	 board.color = "white";
	 System.out.println("The board Id is :" + board.boardId );
	 System.out.println("The board price is :"+ board.price);
	 System.out.println("The board brand is :"+ board.brandName);
	 System.out.println("The board no of holes is :"+ board.noOfHoles);
	 System.out.println("The board color is :"+ board.color);
	  
	  
	 CarromBoard anotherBoard = new CarromBoard();
	 anotherBoard.boardId = 2;
	 anotherBoard.price = 290.00;
	 anotherBoard.brandName = "WRF";
	 anotherBoard.noOfHoles = 4;
	 anotherBoard.color = "Black";
	 System.out.println("The board Id is :" + anotherBoard.boardId);
	 System.out.println("The board price is :"+  anotherBoard.price);
	 System.out.println("The board brand is :"+  anotherBoard.brandName);
	 System.out.println("The board no of holes is :"+ anotherBoard.noOfHoles);
	 System.out.println("The board color is :"+ anotherBoard.color);
	 
	 
	 CarromBoard board1 = new CarromBoard();
	 board1.boardId = 3;
	 board1.price = 3500.00;
	 board1.brandName = "ANOLOX";
	 board1.noOfHoles = 4;
	 board1.color = "Red";
	 System.out.println("The board Id is :" + board1.boardId);
	 System.out.println("The board price is :"+ board1.price);
	 System.out.println("The board brand is :"+  board1.brandName);
	 System.out.println("The board no of holes is :"+ board1.noOfHoles);
	 System.out.println("The board color is :"+ board.color);
	 System.out.println("The board color is :"+ board1.color);
	 
	 
	
	
	}
	}