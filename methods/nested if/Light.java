class Light {

    static int minBrightness = 0;
    static int maxBrightness = 9;
    static int currentBrightness;
    static boolean isLightOn;

    static void turnOn() {
        isLightOn = true;
        System.out.println("Light is turned ON");
    }

    static void increaseBrightness() {
        if(isLightOn == true) {
            if(currentBrightness < maxBrightness) {
                currentBrightness++;
                System.out.println("Brightness : " + currentBrightness);
            }
        } else {
            System.out.println("First switch ON the Light");
        }
    }

    static void decreaseBrightness() {
        if(isLightOn) {
            if(currentBrightness > minBrightness) {
                currentBrightness--;
                System.out.println("Brightness : " + currentBrightness);
            }
        } else {
            System.out.println("First switch ON the Light");
        }
    }
}