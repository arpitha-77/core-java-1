class AirCooler {

    static int minSpeed = 0;
    static int maxSpeed = 9;
    static int currentSpeed;
    static boolean isCoolerOn;

    static void turnOn() {
        isCoolerOn = true;
        System.out.println("Air Cooler is turned ON");
    }

    static void increaseSpeed() {
        if(isCoolerOn == true) {
            if(currentSpeed < maxSpeed) {
                currentSpeed++;
                System.out.println("Speed : " + currentSpeed);
            }
        } else {
            System.out.println("First switch ON the Air Cooler");
        }
    }

    static void decreaseSpeed() {
        if(isCoolerOn) {
            if(currentSpeed > minSpeed) {
                currentSpeed--;
                System.out.println("Speed : " + currentSpeed);
            }
        } else {
            System.out.println("First switch ON the Air Cooler");
        }
    }
}