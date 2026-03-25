class MobileExecutor {

    public static void main(String[] args) {

        Mobile.turnOn();
        System.out.println("Please turn on the Mobile");

        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();
        Mobile.increaseVolume();

        System.out.println("Increasing Volume : " + Mobile.currentVolume);

        Mobile.decreaseVolume();
        System.out.println("Decreasing Volume : " + Mobile.currentVolume);

    }
}