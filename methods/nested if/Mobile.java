class Mobile {

    static int minVolume = 0;
    static int maxVolume = 9;
    static int currentVolume;
    static boolean isMobileOn;

    static void turnOn() {
        isMobileOn = true;
        System.out.println("Mobile is turned ON");
    }

    static void increaseVolume() {
        if(isMobileOn == true) {
            if(currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("Volume : " + currentVolume);
            }
        } else {
            System.out.println("First switch ON the Mobile");
        }
    }

    static void decreaseVolume() {
        if(isMobileOn) {
            if(currentVolume > minVolume) {
                currentVolume--;
                System.out.println("Volume : " + currentVolume);
            }
        } else {
            System.out.println("First switch ON the Mobile");
        }
    }
}