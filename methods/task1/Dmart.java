class Dmart {

    static String productNames[] = {
        "Rice", "Wheat Flour", "Sugar", "Salt", "Cooking Oil",
        "Milk", "Curd", "Bread", "Biscuits", "Soap",
        "Shampoo", "Toothpaste", "Detergent", "Chocolates", "Snacks"
    };

    public static void getProductNames() {
        System.out.println("getProductNames invoked");

        for(String product : productNames) {
            System.out.println(product);
        }

        System.out.println("end of getProductNames");
    }
}