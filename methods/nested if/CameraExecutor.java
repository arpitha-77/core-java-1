class CameraExecutor {

    public static void main(String[] args) {

        Camera.turnOn();
        System.out.println("Please turn on the Camera");

        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();
        Camera.increaseZoom();

        System.out.println("Increasing Zoom : " + Camera.currentZoom);

        Camera.decreaseZoom();
        System.out.println("Decreasing Zoom : " + Camera.currentZoom);

    }
}