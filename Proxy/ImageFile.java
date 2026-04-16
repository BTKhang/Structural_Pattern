package Proxy;

public class ImageFile implements DisplayObject {

    private String path;

    public ImageFile(String path) {
        this.path = path;
        load(); // expensive
    }

    private void load() {
        System.out.println("Loading image from disk: " + path);
    }

    @Override
    public void display() {
        System.out.println("Displaying image: " + path);
    }
}
