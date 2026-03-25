class Laptop {

    static int minBrightness = 0;
    static int maxBrightness = 9;
    static int currentBrightness;
    static boolean isLaptopOn;

    static void turnOn() {
        isLaptopOn = true;
        System.out.println("Laptop is turned ON");
    }

    static void increaseBrightness() {
        if(isLaptopOn == true) {
            if(currentBrightness < maxBrightness) {
                currentBrightness++;
                System.out.println("Brightness : " + currentBrightness);
            }
        } else {
            System.out.println("First switch ON the Laptop");
        }
    }

    static void decreaseBrightness() {
        if(isLaptopOn) {
            if(currentBrightness > minBrightness) {
                currentBrightness--;
                System.out.println("Brightness : " + currentBrightness);
            }
        } else {
            System.out.println("First switch ON the Laptop");
        }
    }
}