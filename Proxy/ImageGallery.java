package Proxy;

import java.util.List;

public class ImageGallery {

    private List<DisplayObject> images;

    public ImageGallery(List<DisplayObject> images) {
        this.images = images;
    }

    public void show() {
        for (DisplayObject img : images) {
            img.display();
        }
    }
}