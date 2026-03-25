class Mixer {

    static int minSpeed = 0;
    static int maxSpeed = 9;
    static int currentSpeed;
    static boolean isMixerOn;

    static void turnOn() {
        isMixerOn = true;
        System.out.println("Mixer is turned ON");
    }

    static void increaseSpeed() {
        if(isMixerOn == true) {
            if(currentSpeed < maxSpeed) {
                currentSpeed++;
                System.out.println("Speed : " + currentSpeed);
            }
        }
        else {
            System.out.println("First switch ON the Mixer");
        }
    }

    static void decreaseSpeed() {
        if(isMixerOn) {
            if(currentSpeed > minSpeed) {
                currentSpeed--;
                System.out.println("Speed : " + currentSpeed);
            }
        }
        else {
            System.out.println("First switch ON the Mixer");
        }
    }
}