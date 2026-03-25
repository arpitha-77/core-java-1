class Speaker {

    static int minVolume = 0;
    static int maxVolume = 9;
    static int currentVolume;
    static boolean isSpeakerOn;

    static void turnOn() {
        isSpeakerOn = true;
        System.out.println("Speaker is turned ON");
    }
    static void increaseVolume() {
        if(isSpeakerOn == true) {
            if(currentVolume < maxVolume) {
                currentVolume++;
                System.out.println("Volume : " + currentVolume);
            }
        } 
        else {
            System.out.println("First switch ON the Speaker");
        }
    }
    static void decreaseVolume() {
        if(isSpeakerOn) {
            if(currentVolume > minVolume) {
                currentVolume--;
                System.out.println("Volume : " + currentVolume);
            }
        } 
        else {
            System.out.println("First switch ON the Speaker");
        }
    }
}