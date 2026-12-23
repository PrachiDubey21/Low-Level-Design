package documenteditor;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        // try {
        // Document document = new Document("My Document");
        // UndoManager undoManager = new UndoManager();

        // TextElement heading = new TextElement("Document Editor");
        // heading.getStyle().setBold(true);
        // heading.getStyle().setFontSize(24);
        // heading.getStyle().setTextColor("BLUE");
        // heading.getStyle().setAlignment(TextAlignment.CENTER);

        // TextElement paragraph = new TextElement("Learning Java LLD.");
        // paragraph.getStyle().setItalic(true);
        // paragraph.getStyle().setFontSize(14);

        // ImageElement image = new ImageElement("images/photo.png");
        // image.setWidth(500);
        // image.setHeight(300);
        // image.setAlignment(ImageAlignment.CENTER);

        // System.out.println("ADDING ELEMENTS");

        // undoManager.executeCommand(
        // new InsertElementCommand(document, heading, 0));

        // undoManager.executeCommand(
        // new InsertElementCommand(document, paragraph, 1));

        // undoManager.executeCommand(
        // new InsertElementCommand(document, image, 2));

        // document.displayDocument();

        // System.out.println("\nUPDATING TEXT");

        // undoManager.executeCommand(
        // new UpdateTextCommand(document, 1, "Learning Java System Design."));

        // document.displayDocument();

        // System.out.println("\nUNDO UPDATE");
        // undoManager.undo();
        // document.displayDocument();

        // System.out.println("\nREDO UPDATE");
        // undoManager.redo();
        // document.displayDocument();

        // System.out.println("\nREMOVING IMAGE");

        // undoManager.executeCommand(
        // new RemoveElementCommand(document, 2));

        // document.displayDocument();

        // System.out.println("\nUNDO REMOVE");
        // undoManager.undo();
        // document.displayDocument();

        // System.out.println("\nREDO REMOVE");
        // undoManager.redo();
        // document.displayDocument();

        // System.out.println("\nUNDO INSERTION");
        // undoManager.undo();
        // document.displayDocument();

        // System.out.println("\nREDO INSERTION");
        // undoManager.redo();
        // document.displayDocument();

        // System.out.println("\nSAVING DOCUMENT");

        // String filePath = "documents/my-document.dedoc";

        // DocumentFileManager.saveDocument(document, filePath);

        // System.out.println("\nOPENING DOCUMENT");

        // Document openedDocument =
        // DocumentFileManager.openDocument(filePath);

        // openedDocument.displayDocument();

        // } catch (IOException exception) {
        // System.out.println("File error: " + exception.getMessage());
        // }

        try {

            Document document = new Document("My Document");
            TextElement first = new TextElement("Hello, world!");

            TextElement second = new TextElement(
                    "This is a real-world document editor example.");

            TextElement third = new TextElement(
                    "\tIndented text after a tab space.");

            ImageElement image = new ImageElement("picture.jpg");

            document.addElement(first);
            document.addElement(second);
            document.addElement(third);
            document.addElement(image);

            DocumentFileManager.saveDocument(
                    document,
                    "documents/my-document.dedoc");

            Document openedDocument = DocumentFileManager.openDocument(
                    "documents/my-document.dedoc");

            for (DocumentElement element : openedDocument.getElements()) {

                if (element instanceof TextElement) {
                    System.out.println(
                            ((TextElement) element).getText());
                } else if (element instanceof ImageElement) {
                    ImageElement img = (ImageElement) element;
                    System.out.println("[Image: " + img.getImagePath() + "]");
                }
            }

            System.out.println("Document saved to my-document.dedoc");

        } catch (IOException exception) {
            System.out.println("Error: " + exception.getMessage());
        }

    }
}