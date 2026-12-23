package documenteditor;

public class TextStyle {

    private boolean bold;
    private boolean italic;
    private boolean underline;

    private int fontSize;
    private String fontFamily;

    private String textColor;
    private String highlightColor;

    private TextAlignment alignment;

    public TextStyle() {
        this.bold = false;
        this.italic = false;
        this.underline = false;

        this.fontSize = 12;
        this.fontFamily = "Arial";

        this.textColor = "BLACK";
        this.highlightColor = "NONE";

        this.alignment = TextAlignment.LEFT;
    }


    public void setBold(boolean bold) {
        this.bold = bold;
    }

    public void setItalic(boolean italic) {
        this.italic = italic;
    }

    public void setUnderline(boolean underline) {
        this.underline = underline;
    }

    public void setFontSize(int fontSize) {
        if (fontSize > 0) {
            this.fontSize = fontSize;
        }
    }

    public void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
    }

    public void setTextColor(String textColor) {
        this.textColor = textColor;
    }

    public void setHighlightColor(String highlightColor) {
        this.highlightColor = highlightColor;
    }

    public void setAlignment(TextAlignment alignment) {
        this.alignment = alignment;
    }

    public boolean isBold() {
        return bold;
    }

    public boolean isItalic() {
        return italic;
    }

    public boolean isUnderline() {
        return underline;
    }

    public int getFontSize() {
        return fontSize;
    }

    public String getFontFamily() {
        return fontFamily;
    }

    public String getTextColor() {
        return textColor;
    }

    public String getHighlightColor() {
        return highlightColor;
    }

    public TextAlignment getAlignment() {
        return alignment;
    }

    public void displayStyle() {
        System.out.println("Bold: " + bold);
        System.out.println("Italic: " + italic);
        System.out.println("Underline: " + underline);
        System.out.println("Font Size: " + fontSize);
        System.out.println("Font Family: " + fontFamily);
        System.out.println("Text Color: " + textColor);
        System.out.println("Highlight Color: " + highlightColor);
        System.out.println("Alignment: " + alignment);
    }
}