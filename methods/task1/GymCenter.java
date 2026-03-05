class GymCenter {

    static String equipmentNames[] = {
        "Treadmill",
        "Exercise Bike",
        "Dumbbells",
        "Barbell",
        "Bench Press",
        "Leg Press Machine",
        "Lat Pulldown Machine",
        "Chest Fly Machine",
        "Shoulder Press Machine",
        "Smith Machine"
    };

    public static void getEquipmentNames() {
        System.out.println("getEquipmentNames invoked");

        for(String equipment : equipmentNames) {
            System.out.println(equipment);
        }

        System.out.println("end of getEquipmentNames");
    }
}