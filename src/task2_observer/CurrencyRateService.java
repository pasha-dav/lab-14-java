package task2_observer;

import common.Logger;
import java.util.ArrayList;
import java.util.List;

public class CurrencyRateService {
    private final String name = "Служба курсів валют";
    private final List<RateObserver> observers = new ArrayList<>();
    private double currentUsdRate;

    public CurrencyRateService(double initialUsdRate) {
        this.currentUsdRate = initialUsdRate;
    }

    public void subscribe(RateObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            Logger.log(name, "Підписано отримувача: " + observer.getSubscriberName());
        }
    }

    public void unsubscribe(RateObserver observer) {
        if (observers.remove(observer)) {
            Logger.log(name, "Відписано отримувача: " + observer.getSubscriberName());
        }
    }

    public void setUsdRate(double newRate) {
        Logger.log(name, String.format("Оновлено курс USD: %.2f -> %.2f грн", currentUsdRate, newRate));
        this.currentUsdRate = newRate;
        notifyObservers("USD", newRate);
    }

    private void notifyObservers(String currency, double rate) {
        for (RateObserver observer : new ArrayList<>(observers)) {
            observer.update(currency, rate);
        }
    }
}