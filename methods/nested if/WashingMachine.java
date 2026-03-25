class WashingMachine {

    static int minSpeed = 0;
    static int maxSpeed = 9;
    static int currentSpeed;
    static boolean isMachineOn;

    static void turnOn() {
        isMachineOn = true;
        System.out.println("Washing Machine is turned ON");
    }

    static void increaseSpeed() {
        if(isMachineOn == true) {
            if(currentSpeed < maxSpeed) {
                currentSpeed++;
                System.out.println("Speed : " + currentSpeed);
            }
        } else {
            System.out.println("First switch ON the Washing Machine");
        }
    }

    static void decreaseSpeed() {
        if(isMachineOn) {
            if(currentSpeed > minSpeed) {
                currentSpeed--;
                System.out.println("Speed : " + currentSpeed);
            }
        } else {
            System.out.println("First switch ON the Washing Machine");
        }
    }
}