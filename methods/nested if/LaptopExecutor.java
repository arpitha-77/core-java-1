class LaptopExecutor {

    public static void main(String[] args) {

        Laptop.turnOn();
        System.out.println("Please turn on the Laptop");

        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();
        Laptop.increaseBrightness();

        System.out.println("Increasing Brightness : " + Laptop.currentBrightness);

        Laptop.decreaseBrightness();
        System.out.println("Decreasing Brightness : " + Laptop.currentBrightness);

    }
}