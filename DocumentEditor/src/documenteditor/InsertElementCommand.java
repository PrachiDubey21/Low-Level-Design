package documenteditor;

public class InsertElementCommand implements Command {

    private Document document;
    private DocumentElement element;
    private int index;

    public InsertElementCommand(
            Document document,
            DocumentElement element,
            int index) {

        this.document = document;
        this.element = element;
        this.index = index;
    }

    @Override
    public void execute() {
        document.insertElement(index, element);
    }

    @Override
    public void undo() {
        document.removeElement(index);
    }
}