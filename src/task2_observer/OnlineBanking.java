package task2_observer;

import common.Logger;

public class OnlineBanking implements RateObserver {
    private final String name = "Онлайн-банкінг «Прут-24»";

    @Override
    public void update(String currency, double newRate) {
        Logger.log(name, String.format("Синхронізовано курс %s у веб-кабінеті: %.2f грн", currency, newRate));
    }

    @Override
    public String getSubscriberName() {
        return name;
    }
}