class InventoryCheck {

    static void validate() {
        System.out.println("InventoryCheck: Checking item availability");
        WareHouse.fetchFromAisle();
    }
}