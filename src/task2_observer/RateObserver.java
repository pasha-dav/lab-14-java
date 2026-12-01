package task2_observer;

public interface RateObserver {
    void update(String currency, double newRate);
    String getSubscriberName();
}