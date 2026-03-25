class Camera {

    static int minZoom = 0;
    static int maxZoom = 9;
    static int currentZoom;
    static boolean isCameraOn;

    static void turnOn() {
        isCameraOn = true;
        System.out.println("Camera is turned ON");
    }

    static void increaseZoom() {
        if(isCameraOn == true) {
            if(currentZoom < maxZoom) {
                currentZoom++;
                System.out.println("Zoom : " + currentZoom);
            }
        } else {
            System.out.println("First switch ON the Camera");
        }
    }

    static void decreaseZoom() {
        if(isCameraOn) {
            if(currentZoom > minZoom) {
                currentZoom--;
                System.out.println("Zoom : " + currentZoom);
            }
        } else {
            System.out.println("First switch ON the Camera");
        }
    }
}