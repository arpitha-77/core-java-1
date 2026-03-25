class MicrowaveExecutor {

    public static void main(String[] args) {

        Microwave.turnOn();
        System.out.println("Please turn on the Microwave");

        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();
        Microwave.increaseHeat();

        System.out.println("Increasing Heat : " + Microwave.currentHeat);

        Microwave.decreaseHeat();
        System.out.println("Decreasing Heat : " + Microwave.currentHeat);

    }
}