class MixerExecutor {

    public static void main(String[] args) {

        Mixer.turnOn();
        System.out.println("Please turn on the Mixer");

        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();
        Mixer.increaseSpeed();

        System.out.println("Increasing Speed : " + Mixer.currentSpeed);

        Mixer.decreaseSpeed();
        System.out.println("Decreasing Speed : " + Mixer.currentSpeed);

    }
}