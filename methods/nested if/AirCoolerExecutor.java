class AirCoolerExecutor {

    public static void main(String[] args) {

        AirCooler.turnOn();
        System.out.println("Please turn on the Air Cooler");

        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();
        AirCooler.increaseSpeed();

        System.out.println("Increasing Speed : " + AirCooler.currentSpeed);

        AirCooler.decreaseSpeed();
        System.out.println("Decreasing Speed : " + AirCooler.currentSpeed);

    }
}