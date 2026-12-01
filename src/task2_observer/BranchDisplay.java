package task2_observer;

import common.Logger;

public class BranchDisplay implements RateObserver {
    private final String name;

    public BranchDisplay(String branchName) {
        this.name = "Табло (" + branchName + ")";
    }

    @Override
    public void update(String currency, double newRate) {
        Logger.log(name, String.format("Оновлено інформацію на екрані: 1 %s = %.2f грн", currency, newRate));
    }

    @Override
    public String getSubscriberName() {
        return name;
    }
}