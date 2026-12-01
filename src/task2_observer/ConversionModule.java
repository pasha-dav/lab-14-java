package task2_observer;

import common.Logger;

public class ConversionModule implements RateObserver {
    private final String name = "Модуль конвертації";

    @Override
    public void update(String currency, double newRate) {
        Logger.log(name, String.format("Перераховано внутрішні крос-курси для %s за базою %.2f грн", currency, newRate));
    }

    @Override
    public String getSubscriberName() {
        return name;
    }
}