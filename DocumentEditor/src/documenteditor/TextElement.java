package documenteditor;

public class TextElement implements DocumentElement {

    private String text;
    private TextStyle style;

    public TextElement(String text) {
        this.text = text;
        this.style = new TextStyle();
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public TextStyle getStyle() {
        return style;
    }

    @Override
    public void display() {
        System.out.println("Text: " + text);
        style.displayStyle();
    }
}