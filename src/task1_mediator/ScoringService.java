package task1_mediator;

import common.Logger;

public class ScoringService extends CreditDepartment {
    private boolean forceReject = false;

    public ScoringService() {
        super("Скоринг");
    }

    public void setForceReject(boolean forceReject) {
        this.forceReject = forceReject;
    }

    public void evaluate(String applicationId) {
        if (forceReject) {
            Logger.log(name, "Скоринг не пройдено для заявки " + applicationId);
            mediator.notify(this, "SCORING_FAILED", applicationId);
        } else {
            Logger.log(name, "Скоринг успішно пройдено для заявки " + applicationId);
            mediator.notify(this, "SCORING_PASSED", applicationId);
        }
    }
}