class RefrigeratorExecutor {

    public static void main(String[] args) {

        Refrigerator.turnOn();
        System.out.println("Please turn on the Refrigerator");

        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();
        Refrigerator.increaseTemperature();

        System.out.println("Increasing Temperature : " + Refrigerator.currentTemperature);

        Refrigerator.decreaseTemperature();
        System.out.println("Decreasing Temperature : " + Refrigerator.currentTemperature);
    }
}