class Microwave {

    static int minHeat = 0;
    static int maxHeat = 9;
    static int currentHeat;
    static boolean isMicrowaveOn;

    static void turnOn() {
        isMicrowaveOn = true;
        System.out.println("Microwave is turned ON");
    }

    static void increaseHeat() {
        if(isMicrowaveOn == true) {
            if(currentHeat < maxHeat) {
                currentHeat++;
                System.out.println("Heat : " + currentHeat);
            }
        } else {
            System.out.println("First switch ON the Microwave");
        }
    }

    static void decreaseHeat() {
        if(isMicrowaveOn) {
            if(currentHeat > minHeat) {
                currentHeat--;
                System.out.println("Heat : " + currentHeat);
            }
        } else {
            System.out.println("First switch ON the Microwave");
        }
    }
}