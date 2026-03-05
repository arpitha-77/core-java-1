class Hospital {

    static String doctorNames[] = {
        "Dr. Rajesh Kumar",
        "Dr. Anitha Sharma",
        "Dr. Suresh Reddy",
        "Dr. Priya Singh",
        "Dr. Arjun Patel",
        "Dr. Meena Rao",
        "Dr. Kiran Shetty",
        "Dr. Neha Gupta",
        "Dr. Vinod Das",
        "Dr. Sneha Iyer"
    };

    public static void getDoctorNames() {
        System.out.println("getDoctorNames invoked");

        for(String doctor : doctorNames) {
            System.out.println(doctor);
        }

        System.out.println("end of getDoctorNames");
    }
}