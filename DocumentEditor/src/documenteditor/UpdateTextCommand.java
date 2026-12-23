package documenteditor;

public class UpdateTextCommand implements Command {

    private Document document;
    private int index;

    private String oldText;
    private String newText;

    public UpdateTextCommand(
            Document document,
            int index,
            String newText) {

        this.document = document;
        this.index = index;
        this.newText = newText;

        DocumentElement element = document.getElements().get(index);

        if (element instanceof TextElement) {
            TextElement textElement = (TextElement) element;
            this.oldText = textElement.getText();
        } else {
            throw new IllegalArgumentException(
                    "Selected element is not a text element."
            );
        }
    }

    @Override
    public void execute() {
        document.updateText(index, newText);
    }

    @Override
    public void undo() {
        document.updateText(index, oldText);
    }
}