class StandExec
{
	public static void main(String ref[])
	{
		//Stand.color = "Black";
		Stand s1 = new Stand();
		s1.height = 0;
		System.out.println("The height of a stand is "+s1.height);
		s1.height =3;
		System.out.println("The height of a stand is "+s1.height);
		s1.color = "";
		System.out.println("The color of a stand is "+s1.color);
		s1.color = "Black";
		System.out.println("The color of a stand is "+s1.color);
		s1.cost = 3560.00;
		System.out.println("The cost of a stand is "+s1.cost);
		s1.cost = 2900.59;
		System.out.println("the cost of a stand is "+s1.cost);
		s1.ispaid = false;
		System.out.println("is amount paid "+s1.ispaid);
		s1.ispaid = true;
		System.out.println("is amount paid "+s1.ispaid);
		s1.holdingCapacity = 0.0f;
		System.out.println("The holding capacity of a stand is "+s1.holdingCapacity);
		s1.holdingCapacity = 5.7f;
		System.out.println("The holding capacity of a stand is "+s1.holdingCapacity);
		
		/*Stand s2 = new Stand();
		s2.height =4;
		System.out.println("The height of a stan is "+s2.height);
		System.out.println("The color of a stand is "+s2.color);*/	
	}
}