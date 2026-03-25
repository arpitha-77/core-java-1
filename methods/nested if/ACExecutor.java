class ACExecutor {

    public static void main(String[] args) {

        AC.turnOn();
        System.out.println("Please turn on the AC");

        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();
        AC.increaseTemperature();

        System.out.println("Increasing Temperature : " + AC.currentTemperature);

        AC.decreaseTemperature();
        System.out.println("Decreasing Temperature : " + AC.currentTemperature);
    }
}