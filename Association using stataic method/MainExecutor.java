class MainExecutor {

    public static void main(String[] args) {

        System.out.println("Order Process");
        OrderSystem.takeOrder();

        System.out.println("\n Country Process ");
        Country.run();

        System.out.println("\n Customer Address");
        Customer.address();

        System.out.println("\n Company Hierarchy ");
        Company.generate();
    }
}