class RestauranttExecutor{
  public static void main(String[] args){
   Restaurant.toGetGoodFood();
   TableManager.seatGuest();
   Waiter.takeOrder();
   OrderSystem.sendToKitchen();
   Kitchen.recieveOrder();
   HeadChef.cook();
   ReceipeBook.getSteps();
   Ingredientlist.checkStock();
   }}