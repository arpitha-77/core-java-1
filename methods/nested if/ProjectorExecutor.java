class ProjectorExecutor {

    public static void main(String[] args) {

        Projector.turnOn();
        System.out.println("Please turn on the Projector");

        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();
        Projector.increaseBrightness();

        System.out.println("Increasing Brightness : " + Projector.currentBrightness);

        Projector.decreaseBrightness();
        System.out.println("Decreasing Brightness : " + Projector.currentBrightness);

    }
}