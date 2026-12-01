package task1_mediator;

import common.Logger;

public class LegalDepartment extends CreditDepartment {
    public LegalDepartment() {
        super("Юридичний відділ");
    }

    public void prepareAndSignContract(String applicationId) {
        Logger.log(name, "Підготовлено та підписано кредитний договір для заявки " + applicationId);
        mediator.notify(this, "CONTRACT_SIGNED", applicationId);
    }
}