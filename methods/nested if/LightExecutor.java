class LightExecutor {

    public static void main(String[] args) {

        Light.turnOn();
        System.out.println("Please turn on the Light");

        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();
        Light.increaseBrightness();

        System.out.println("Increasing Brightness : " + Light.currentBrightness);

        Light.decreaseBrightness();
        System.out.println("Decreasing Brightness : " + Light.currentBrightness);
    }
}