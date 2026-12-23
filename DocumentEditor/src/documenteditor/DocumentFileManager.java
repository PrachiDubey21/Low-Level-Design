package documenteditor;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentFileManager {

    private static final int FILE_MAGIC = 0x44454431;
    private static final int VERSION = 1;

    public static void saveDocument(Document document, String filePath)
            throws IOException {

        Path path = Path.of(filePath);

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (DataOutputStream output =
                new DataOutputStream(Files.newOutputStream(path))) {

            output.writeInt(FILE_MAGIC);
            output.writeInt(VERSION);

            output.writeUTF(document.getTitle());
            output.writeInt(document.getElements().size());

            for (DocumentElement element : document.getElements()) {

                if (element instanceof TextElement) {

                    TextElement text = (TextElement) element;
                    TextStyle style = text.getStyle();

                    output.writeByte(1);
                    output.writeUTF(text.getText());

                    output.writeBoolean(style.isBold());
                    output.writeBoolean(style.isItalic());
                    output.writeBoolean(style.isUnderline());

                    output.writeInt(style.getFontSize());

                    output.writeUTF(style.getFontFamily());
                    output.writeUTF(style.getTextColor());
                    output.writeUTF(style.getHighlightColor());

                    output.writeUTF(style.getAlignment().name());

                }

                else if (element instanceof ImageElement) {

                    ImageElement image = (ImageElement) element;

                    output.writeByte(2);
                    output.writeUTF(image.getImagePath());

                    output.writeInt(image.getWidth());
                    output.writeInt(image.getHeight());

                    output.writeUTF(image.getAlignment().name());

                }

                else {
                    throw new IOException("Unsupported document element.");
                }
            }
        }

        System.out.println("Document saved successfully!");
    }


    public static Document openDocument(String filePath)
            throws IOException {

        try (DataInputStream input =
                new DataInputStream(Files.newInputStream(Path.of(filePath)))) {

            int magic = input.readInt();

            if (magic != FILE_MAGIC) {
                throw new IOException("Invalid document file.");
            }

            int version = input.readInt();

            if (version != VERSION) {
                throw new IOException("Unsupported document version.");
            }

            String title = input.readUTF();
            Document document = new Document(title);
            int count = input.readInt();

            if (count < 0 || count > 100000) {
                throw new IOException("Invalid element count.");
            }

            for (int i = 0; i < count; i++) {

                int type = input.readByte();

                if (type == 1) {

                    String text = input.readUTF();
                    TextElement element = new TextElement(text);
                    TextStyle style = element.getStyle();

                    style.setBold(input.readBoolean());
                    style.setItalic(input.readBoolean());
                    style.setUnderline(input.readBoolean());

                    style.setFontSize(input.readInt());

                    style.setFontFamily(input.readUTF());
                    style.setTextColor(input.readUTF());
                    style.setHighlightColor(input.readUTF());

                    style.setAlignment(
                            TextAlignment.valueOf(input.readUTF())
                    );

                    document.addElement(element);
                }

                else if (type == 2) {

                    String imagePath = input.readUTF();

                    int width = input.readInt();
                    int height = input.readInt();

                    ImageElement image = new ImageElement(imagePath);

                    image.setWidth(width);
                    image.setHeight(height);

                    image.setAlignment(
                            ImageAlignment.valueOf(input.readUTF())
                    );

                    document.addElement(image);
                }

                else {
                    throw new IOException("Unknown element type.");
                }
            }

            return document;

        } catch (IllegalArgumentException exception) {
            throw new IOException("Invalid formatting data.", exception);
        }
    }
}