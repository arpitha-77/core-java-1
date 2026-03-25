class HeaterExecutor {

    public static void main(String[] args) {

        Heater.turnOn();
        System.out.println("Please turn on the Heater");

        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();
        Heater.increaseTemperature();

        System.out.println("Increasing Temperature : " + Heater.currentTemperature);

        Heater.decreaseTemperature();
        System.out.println("Decreasing Temperature : " + Heater.currentTemperature);

    }
}