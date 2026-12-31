//command
interface Command {
    void execute();
}

//receiver
class TV {

    public void turnOn() {
        System.out.println("TV is ON");
    }

    public void turnOff() {
        System.out.println("TV is OFF");
    }

    public void increaseVolume() {
        System.out.println("Volume increased");
    }
}

// concrete command 
class TurnOnCommand implements Command {

    private final TV tv;

    public TurnOnCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOn();
    }
}

//concrete command 
class TurnOffCommand implements Command {

    private final TV tv;

    public TurnOffCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.turnOff();
    }
}

//concrete command 
class VolumeUpCommand implements Command {

    private final TV tv;

    public VolumeUpCommand(TV tv) {
        this.tv = tv;
    }

    @Override
    public void execute() {
        tv.increaseVolume();
    }
}

//invoker
class Remote {

    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        if (command == null) {
            System.out.println("No command assigned!");
            return;
        }

        command.execute();
    }
}


public class Main {

    public static void main(String[] args) {


        TV tv = new TV();
        Remote remote = new Remote();

        remote.setCommand(new TurnOnCommand(tv));
        remote.pressButton();

        remote.setCommand(new VolumeUpCommand(tv));
        remote.pressButton();

        remote.setCommand(new TurnOffCommand(tv));
        remote.pressButton();
    }
}