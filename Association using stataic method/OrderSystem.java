class OrderSystem {

    static void takeOrder() {
        System.out.println("OrderSystem: Order received from customer");
        InventoryCheck.validate();
    }
}