class SpeakerExecutor {

    public static void main(String[] args) {

        Speaker.turnOn();
        System.out.println("Please turn on the Speaker");

        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();
        Speaker.increaseVolume();

        System.out.println("Increasing Volume : " + Speaker.currentVolume);

        Speaker.decreaseVolume();
        System.out.println("Decreasing Volume : " + Speaker.currentVolume);

    }
}