package documenteditor;

public interface Command {

    void execute();
    void undo();
    
}