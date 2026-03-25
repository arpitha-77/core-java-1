class Projector {

    static int minBrightness = 0;
    static int maxBrightness = 9;
    static int currentBrightness;
    static boolean isProjectorOn;

    static void turnOn() {
        isProjectorOn = true;
        System.out.println("Projector is turned ON");
    }

    static void increaseBrightness() {
        if(isProjectorOn == true) {
            if(currentBrightness < maxBrightness) {
                currentBrightness++;
                System.out.println("Brightness : " + currentBrightness);
            }
        } else {
            System.out.println("First switch ON the Projector");
        }
    }

    static void decreaseBrightness() {
        if(isProjectorOn) {
            if(currentBrightness > minBrightness) {
                currentBrightness--;
                System.out.println("Brightness : " + currentBrightness);
            }
        } else {
            System.out.println("First switch ON the Projector");
        }
    }
}