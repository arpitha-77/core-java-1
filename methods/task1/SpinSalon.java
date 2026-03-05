class SpinSalon {

    static String serviceNames[] = {
        "Hair Cut",
        "Hair Spa",
        "Hair Coloring",
        "Facial",
        "Cleanup",
        "Manicure",
        "Pedicure",
        "Threading",
        "Waxing",
        "Bridal Makeup"
    };

    public static void getServiceNames() {
        System.out.println("getServiceNames invoked");

        for(String service : serviceNames) {
            System.out.println(service);
        }

        System.out.println("end of getServiceNames");
    }
}