package DesignPatterns.FacadeDesignPattern;

//subsystem
class Television {

    public void turnOn() {
        System.out.println("Television is ON");
    }

    public void turnOff() {
        System.out.println("Television is OFF");
    }
}

// subsystem
class SoundSystem {

    public void turnOn() {
        System.out.println("Sound System is ON");
    }

    public void turnOff() {
        System.out.println("Sound System is OFF");
    }
}

// subsystem
class StreamingDevice {

    public void connect() {
        System.out.println("Streaming Device Connected");
    }

    public void disconnect() {
        System.out.println("Streaming Device Disconnected");
    }
}

// Facade
class HomeTheaterFacade {

    private Television television;
    private SoundSystem soundSystem;
    private StreamingDevice streamingDevice;

    public HomeTheaterFacade(
            Television television,
            SoundSystem soundSystem,
            StreamingDevice streamingDevice) {

        this.television = television;
        this.soundSystem = soundSystem;
        this.streamingDevice = streamingDevice;
    }

    public void watchMovie() {

        television.turnOn();
        soundSystem.turnOn();
        streamingDevice.connect();

        System.out.println("Movie is ready to watch!");
    }

    public void stopMovie() {

        streamingDevice.disconnect();
        soundSystem.turnOff();
        television.turnOff();

        System.out.println("Movie session ended!");
    }
}

public class Main {

    public static void main(String[] args) {

        Television television = new Television();
        SoundSystem soundSystem = new SoundSystem();
        StreamingDevice streamingDevice = new StreamingDevice();

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
                television,
                soundSystem,
                streamingDevice);

        homeTheater.watchMovie();
        System.out.println();
        homeTheater.stopMovie();
        
    }
}