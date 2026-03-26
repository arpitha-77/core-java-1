class StanddExecutor{

  public static void main(String[] arg){
   Stand.color = "Black";
   Stand stand = new Stand();
   stand.height ="3m";
   System.out.println("The stand height is:" + stand.height );
   System.out.println("The stand color is:" + stand.color );
   
   
   Stand stand1 = new Stand();
   stand.height ="3m";
   System.out.println("The stand height is:" + stand1.height );
   System.out.println("The stand color is:" + stand1.color );
   }}