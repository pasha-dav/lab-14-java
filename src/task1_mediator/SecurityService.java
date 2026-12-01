package task1_mediator;

import common.Logger;

public class SecurityService extends CreditDepartment {
    private boolean forceReject = false;

    public SecurityService() {
        super("Служба безпеки");
    }

    public void setForceReject(boolean forceReject) {
        this.forceReject = forceReject;
    }

    public void checkClient(String applicationId) {
        if (forceReject) {
            Logger.log(name, "ВІДМОВА по заявці " + applicationId + " (виявлено негативну кредитну історію/ризики)");
            mediator.notify(this, "SECURITY_FAILED", applicationId);
        } else {
            Logger.log(name, "Перевірку безпеки пройдено для заявки " + applicationId);
            mediator.notify(this, "SECURITY_PASSED", applicationId);
        }
    }
}