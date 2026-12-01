package task2_observer;

import common.Logger;

public class ClientAlertSubscriber implements RateObserver {
    private final String clientName;
    private final double targetThreshold;

    public ClientAlertSubscriber(String clientName, double targetThreshold) {
        this.clientName = clientName;
        this.targetThreshold = targetThreshold;
    }

    @Override
    public void update(String currency, double newRate) {
        if (newRate <= targetThreshold) {
            Logger.log(getSubscriberName(), String.format(
                    "PUSH-СПОВІЩЕННЯ: Курс %s впав до %.2f грн (досягнуто поріг <= %.2f грн)!",
                    currency, newRate, targetThreshold));
        } else {
            Logger.log(getSubscriberName(), String.format(
                    "Ігнорування: поточний курс %.2f грн вищий за встановлений поріг %.2f грн.",
                    newRate, targetThreshold));
        }
    }

    @Override
    public String getSubscriberName() {
        return "Клієнт (" + clientName + ", поріг " + String.format("%.2f", targetThreshold) + ")";
    }
}