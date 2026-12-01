package task1_mediator;

import common.Logger;

public class CreditManager extends CreditDepartment {
    public CreditManager() {
        super("Кредитний менеджер");
    }

    public void submitApplication(String applicationId, String clientName, double amount) {
        Logger.log(name, "Подано заявку " + applicationId + " (клієнт: " + clientName + ", сума: " + amount + " грн)");
        mediator.notify(this, "APPLICATION_SUBMITTED", applicationId);
    }

    public void receiveRejection(String applicationId, String reason) {
        Logger.log(name, "Отримано відмову по заявці " + applicationId + ". Причина: " + reason + ". Повідомляю клієнта.");
    }
}