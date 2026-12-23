package documenteditor;

import java.util.Stack;

public class UndoManager {

    private Stack<Command> undoStack;
    private Stack<Command> redoStack;

    public UndoManager() {
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    public void executeCommand(Command command) {

        command.execute();
        undoStack.push(command);
        redoStack.clear();
    }

    public void undo() {

        if (undoStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return;
        }

        Command command = undoStack.pop();
        command.undo();
        redoStack.push(command);
        System.out.println("Undo successful.");
    }


    public void redo() {

        if (redoStack.isEmpty()) {
            System.out.println("Nothing to redo.");
            return;
        }

        Command command = redoStack.pop();
        command.execute();
        undoStack.push(command);
        System.out.println("Redo successful.");
    }
}