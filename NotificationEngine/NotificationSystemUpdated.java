package NotificationEngine;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

//NOTIFICATION & DECORATORS

// Component
interface INotification {
    String getContent();
}

// Concrete Component
class SimpleNotification implements INotification {

    private final String text;

    public SimpleNotification(String text) {
        this.text = Objects.requireNonNull(text);
    }

    @Override
    public String getContent() {
        return text;
    }
}

// Abstract Decorator
abstract class INotificationDecorator implements INotification {

    protected final INotification notification;

    public INotificationDecorator(INotification notification) {
        this.notification = Objects.requireNonNull(notification);
    }
}

// Timestamp Decorator
class TimestampDecorator extends INotificationDecorator {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public TimestampDecorator(INotification notification) {
        super(notification);
    }

    @Override
    public String getContent() {
        String timestamp = LocalDateTime.now().format(FORMATTER);

        return "[" + timestamp + "] " +
                notification.getContent();
    }
}

// Signature Decorator
class SignatureDecorator extends INotificationDecorator {

    private final String signature;

    public SignatureDecorator(INotification notification, String signature) {
        super(notification);
        this.signature = Objects.requireNonNull(signature);
    }

    @Override
    public String getContent() {
        return notification.getContent() +
                "\n-- " + signature;
    }
}

// OBSERVER PATTERN

// Observer
interface IObserver {
    void update(INotification notification);
}

// Observable
interface IObservable {
    void addObserver(IObserver observer);

    void removeObserver(IObserver observer);

    void notifyObservers(INotification notification);
}

// Concrete Observable
class NotificationObservable implements IObservable {

    private final List<IObserver> observers = new CopyOnWriteArrayList<>();

    @Override
    public void addObserver(IObserver observer) {
        Objects.requireNonNull(observer);

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(INotification notification) {

        for (IObserver observer : observers) {
            try {
                observer.update(notification);
            } catch (RuntimeException exception) {
                System.out.println(
                        "Observer notification failed: " +
                                exception.getMessage());
            }
        }
    }
}

// NOTIFICATION SERVICE

// Singleton
class NotificationService {

    private final NotificationObservable observable = new NotificationObservable();

    private final List<INotification> notifications = new CopyOnWriteArrayList<>();

    private NotificationService() {
    }

    private static class SingletonHelper {
        private static final NotificationService INSTANCE = new NotificationService();
    }

    public static NotificationService getInstance() {
        return SingletonHelper.INSTANCE;
    }

    public NotificationObservable getObservable() {
        return observable;
    }

    public void sendNotification(INotification notification) {

        Objects.requireNonNull(notification);
        notifications.add(notification);
        observable.notifyObservers(notification);
    }

    public List<INotification> getNotifications() {
        return List.copyOf(notifications);
    }
}

// LOGGER

class Logger implements IObserver {

    public Logger(NotificationObservable observable) {
        observable.addObserver(this);
    }

    @Override
    public void update(INotification notification) {

        System.out.println(
                "Logging New Notification:\n" +
                        notification.getContent());
    }
}

// STRATEGY PATTERN

// Strategy Interface
interface INotificationStrategy {
    void sendNotification(String content);
}

// Email Strategy
class EmailStrategy implements INotificationStrategy {

    private final String emailId;

    public EmailStrategy(String emailId) {
        this.emailId = emailId;
    }

    @Override
    public void sendNotification(String content) {

        System.out.println(
                "Sending Email Notification to: " +
                        emailId + "\n" + content);
    }
}

// SMS Strategy
class SMSStrategy implements INotificationStrategy {

    private final String mobileNumber;

    public SMSStrategy(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    @Override
    public void sendNotification(String content) {

        System.out.println(
                "Sending SMS Notification to: " +
                        mobileNumber + "\n" + content);
    }
}

// Popup Strategy
class PopUpStrategy implements INotificationStrategy {

    @Override
    public void sendNotification(String content) {

        System.out.println(
                "Sending Popup Notification:\n" + content);
    }
}

//NOTIFICATION ENGINE

class NotificationEngine implements IObserver {

    private final List<INotificationStrategy> strategies = new CopyOnWriteArrayList<>();

    public NotificationEngine(NotificationObservable observable) {
        observable.addObserver(this);
    }

    public void addNotificationStrategy(INotificationStrategy strategy) {
        Objects.requireNonNull(strategy);

        if (!strategies.contains(strategy)) {
            strategies.add(strategy);
        }
    }

    public void removeNotificationStrategy(
            INotificationStrategy strategy) {

        strategies.remove(strategy);
    }

    @Override
    public void update(INotification notification) {

        String content = notification.getContent();

        for (INotificationStrategy strategy : strategies) {

            try {
                strategy.sendNotification(content);

            } catch (RuntimeException exception) {

                System.out.println(
                        "Notification delivery failed: " +
                                exception.getMessage());
            }
        }
    }
}


//Main

public class NotificationSystemUpdated {

    public static void main(String[] args) {

        // singleton NotificationService
        NotificationService notificationService = NotificationService.getInstance();
        NotificationObservable observable = notificationService.getObservable();

        //register observer Logger and engine
        Logger logger = new Logger(observable);
        NotificationEngine engine = new NotificationEngine(observable);

        //notification strategies
        engine.addNotificationStrategy(
                new EmailStrategy("random.person@gmail.com"));

        engine.addNotificationStrategy(
                new SMSStrategy("+91 9876543210"));

        engine.addNotificationStrategy(
                new PopUpStrategy());


        //notification
        INotification notification = new SimpleNotification(
                "Your order has been shipped!");

        //decorators
        notification = new TimestampDecorator(notification);
        notification = new SignatureDecorator(
                notification,
                "Customer Care");

                
        // Send notification
        notificationService.sendNotification(notification);
    }
}
