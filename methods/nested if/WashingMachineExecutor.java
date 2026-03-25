class WashingMachineExecutor {

    public static void main(String[] args) {

        WashingMachine.turnOn();
        System.out.println("Please turn on the Washing Machine");

        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();
        WashingMachine.increaseSpeed();

        System.out.println("Increasing Speed : " + WashingMachine.currentSpeed);

        WashingMachine.decreaseSpeed();
        System.out.println("Decreasing Speed : " + WashingMachine.currentSpeed);
    }
}