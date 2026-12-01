package task1_mediator;

import common.Logger;

public class Cashier extends CreditDepartment {
    public Cashier() {
        super("Касир");
    }

    public void issueFunds(String applicationId) {
        Logger.log(name, "Видано кредитні кошти клієнту за заявкою " + applicationId);
        mediator.notify(this, "FUNDS_ISSUED", applicationId);
    }
}