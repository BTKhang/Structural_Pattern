package Proxy;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        DisplayObject img1 = new ImageProxy("img1.jpg");
        DisplayObject img2 = new ImageProxy("img2.jpg");

        ImageGallery gallery = new ImageGallery(Arrays.asList(img1, img2));

        System.out.println("App started...");

        gallery.show();
    }
}