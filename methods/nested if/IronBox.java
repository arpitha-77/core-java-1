class IronBox {

    static int minHeat = 0;
    static int maxHeat = 9;
    static int currentHeat;
    static boolean isIronOn;

    static void turnOn() {
        isIronOn = true;
        System.out.println("Iron Box is turned ON");
    }

    static void increaseHeat() {
        if(isIronOn == true) {
            if(currentHeat < maxHeat) {
                currentHeat++;
                System.out.println("Heat : " + currentHeat);
            }
        } else {
            System.out.println("First switch ON the Iron Box");
        }
    }

    static void decreaseHeat() {
        if(isIronOn) {
            if(currentHeat > minHeat) {
                currentHeat--;
                System.out.println("Heat : " + currentHeat);
            }
        } else {
            System.out.println("First switch ON the Iron Box");
        }
    }
}