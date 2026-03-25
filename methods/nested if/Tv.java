class TV {

    static int minVolume = 0;
    static int maxVolume = 5;
    static int currentVolume;
    static boolean isTvOn = false;

    static void turnOn() {
        isTvOn = true;
        System.out.println("TV is ON");
    }

    static void increaseVolume() {
        if(isTvOn) {
            if(currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("Volume : " + currentVolume);
            }
        } else {
            System.out.println("First switch ON the TV");
        }
    }

    static void decreaseVolume() {
        if(isTvOn) {
            if(currentVolume > minVolume) {
                currentVolume--;
                System.out.println("Volume : " + currentVolume);
            }
        } else {
            System.out.println("First switch ON the TV");
        }
    }
}