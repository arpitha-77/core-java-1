class District {

    static void run() {
        System.out.println("District: Running district administration");
        taxing();
    }

    static void taxing() {
        System.out.println("District: Taxing process started");
        measure();
    }

    static void measure() {
        System.out.println("District: Measuring taxable assets");
        collect();
    }

    static void collect() {
        System.out.println("District: Collecting tax");
        revenue();
    }

    static void revenue() {
        System.out.println("District: Revenue generated");
        budget();
    }

    static void budget() {
        System.out.println("District: Budget prepared");
    }
}