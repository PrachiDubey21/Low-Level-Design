package documenteditor;

public class ImageElement implements DocumentElement {

    private String imagePath;
    private int width;
    private int height;
    private ImageAlignment alignment;

    public ImageElement(String imagePath) {
        this.imagePath = imagePath;
        this.width = 300;
        this.height = 200;
        this.alignment = ImageAlignment.CENTER;
    }


    public void setWidth(int width) {
        if (width > 0) {
            this.width = width;
        }
    }

    public void setHeight(int height) {
        if (height > 0) {
            this.height = height;
        }
    }

    public void setAlignment(ImageAlignment alignment) {
        this.alignment = alignment;
    }


    public String getImagePath() {
        return imagePath;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public ImageAlignment getAlignment() {
        return alignment;
    }

    @Override
    public void display() {
        System.out.println("Image Path: " + imagePath);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Alignment: " + alignment);
    }
}