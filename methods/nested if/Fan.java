class Fan {

    static int minSpeed = 0;
    static int maxSpeed = 9;
    static int currentSpeed;
    static boolean isFanOn;

    static void turnOn() {
        isFanOn = true;
        System.out.println("Fan is turned ON");
    }

    static void increaseSpeed() {
        if(isFanOn == true) {
            if(currentSpeed < maxSpeed) {
                currentSpeed++;
                System.out.println("Speed : " + currentSpeed);
            }
        }
        else {
            System.out.println("First switch ON the Fan");
        }
    }

    static void decreaseSpeed() {
        if(isFanOn) {
            if(currentSpeed > minSpeed) {
                currentSpeed--;
                System.out.println("Speed : " + currentSpeed);
            }
        }
        else {
            System.out.println("First switch ON the Fan");
        }
    }
}