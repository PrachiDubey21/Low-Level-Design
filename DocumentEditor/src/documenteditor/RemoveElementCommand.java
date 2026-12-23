package documenteditor;

public class RemoveElementCommand implements Command {

    private Document document;
    private DocumentElement element;
    private int index;

    public RemoveElementCommand(Document document, int index) {
        this.document = document;
        this.index = index;
        this.element = document.getElements().get(index);
    }

    @Override
    public void execute() {
        document.removeElement(index);
    }

    @Override
    public void undo() {
        document.insertElement(index, element);
    }
}