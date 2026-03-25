class FanExecutor {

    public static void main(String[] args) {

        Fan.turnOn();
        System.out.println("Please turn on the Fan");

        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();
        Fan.increaseSpeed();

        System.out.println("Increasing Speed : " + Fan.currentSpeed);

        Fan.decreaseSpeed();
        System.out.println("Decreasing Speed : " + Fan.currentSpeed);

    }
}