class Refrigerator {

    static int minTemperature = 0;
    static int maxTemperature = 9;
    static int currentTemperature;
    static boolean isFridgeOn;

    static void turnOn() {
        isFridgeOn = true;
        System.out.println("Refrigerator is turned ON");
    }

    static void increaseTemperature() {
        if(isFridgeOn == true) {
            if(currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("Temperature : " + currentTemperature);
            }
        } else {
            System.out.println("First switch ON the Refrigerator");
        }
    }

    static void decreaseTemperature() {
        if(isFridgeOn) {
            if(currentTemperature > minTemperature) {
                currentTemperature--;
                System.out.println("Temperature : " + currentTemperature);
            }
        } else {
            System.out.println("First switch ON the Refrigerator");
        }
    }
}