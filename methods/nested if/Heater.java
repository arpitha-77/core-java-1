class Heater {

    static int minTemperature = 0;
    static int maxTemperature = 9;
    static int currentTemperature;
    static boolean isHeaterOn;

    static void turnOn() {
        isHeaterOn = true;
        System.out.println("Heater is turned ON");
    }

    static void increaseTemperature() {
        if(isHeaterOn == true) {
            if(currentTemperature < maxTemperature) {
                currentTemperature++;
                System.out.println("Temperature : " + currentTemperature);
            }
        } else {
            System.out.println("First switch ON the Heater");
        }
    }

    static void decreaseTemperature() {
        if(isHeaterOn) {
            if(currentTemperature > minTemperature) {
                currentTemperature--;
                System.out.println("Temperature : " + currentTemperature);
            }
        } else {
            System.out.println("First switch ON the Heater");
        }
    }
}