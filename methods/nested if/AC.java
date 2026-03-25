class AC {

    static int minTemperature = 0;
    static int maxTemperature = 9;
    static int currentTemperature;
    static boolean isAcOn;

    static void turnOn() {
        isAcOn = true;
        System.out.println("AC is turned ON");
    }

    static void increaseTemperature() {
        if(isAcOn == true) {
            if(currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("Temperature : " + currentTemperature);
            }
        }
        else {
            System.out.println("First switch ON the AC");
        }
    }

    static void decreaseTemperature() {
        if(isAcOn) {
            if(currentTemperature > minTemperature) {
                currentTemperature--;
                System.out.println("Temperature : " + currentTemperature);
            }
        }
        else {
            System.out.println("First switch ON the AC");
        }
    }
}