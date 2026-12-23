package documenteditor;

import java.util.ArrayList;
import java.util.List;

public class Document {

    private String title;
    private List<DocumentElement> elements;

    public Document(String title) {
        this.title = title;
        this.elements = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }
    public List<DocumentElement> getElements() {
        return elements;
    }


    public void addElement(DocumentElement element) {
        elements.add(element);
    }


    public void insertElement(int index, DocumentElement element) {
        if (index >= 0 && index <= elements.size()) {
            elements.add(index, element);
            System.out.println("Element inserted successfully.");
        } else {
            System.out.println("Invalid insertion index.");
        }
    }


    public void updateText(int index, String newText) {
        if (index >= 0 && index < elements.size()) {

            DocumentElement element = elements.get(index);

            if (element instanceof TextElement) {
                TextElement textElement = (TextElement) element;
                textElement.setText(newText);

                System.out.println("Text updated successfully.");
            } else {
                System.out.println("Selected element is not text.");
            }

        } else {
            System.out.println("Invalid element index.");
        }
    }


    public void removeElement(int index) {
        if (index >= 0 && index < elements.size()) {
            elements.remove(index);
            System.out.println("Element removed successfully.");
        } else {
            System.out.println("Invalid element index.");
        }
    }


    public void displayDocument() {
        System.out.println("Document Title: " + title);
        System.out.println("--------------------------");

        for (int i = 0; i < elements.size(); i++) {
            System.out.println("Element Index: " + i);
            elements.get(i).display();
            System.out.println("-----------------------------");
        }
    }
}