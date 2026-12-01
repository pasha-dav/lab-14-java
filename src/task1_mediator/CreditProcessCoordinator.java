package task1_mediator;

import common.Logger;
import java.util.HashMap;
import java.util.Map;

public class CreditProcessCoordinator implements LoanMediator {
    private final String name = "Координатор кредитування";
    private CreditManager manager;
    private ScoringService scoring;
    private SecurityService security;
    private LegalDepartment legal;
    private Cashier cashier;

    // Зберігаємо статуси перевірок для кожної заявки
    private final Map<String, Boolean> scoringResults = new HashMap<>();
    private final Map<String, Boolean> securityResults = new HashMap<>();
    private final Map<String, Boolean> rejectedApplications = new HashMap<>();

    public void registerDepartments(CreditManager manager, ScoringService scoring,
                                    SecurityService security, LegalDepartment legal, Cashier cashier) {
        this.manager = manager;
        this.scoring = scoring;
        this.security = security;
        this.legal = legal;
        this.cashier = cashier;

        manager.setMediator(this);
        scoring.setMediator(this);
        security.setMediator(this);
        legal.setMediator(this);
        cashier.setMediator(this);
    }

    @Override
    public void notify(CreditDepartment sender, String event, String applicationId) {
        if (rejectedApplications.getOrDefault(applicationId, false)) {
            return; // Процес вже зупинено
        }

        switch (event) {
            case "APPLICATION_SUBMITTED":
                scoringResults.put(applicationId, false);
                securityResults.put(applicationId, false);
                Logger.log(name, "Ініційовано перевірку заявки " + applicationId + " -> запуск Скорингу та Служби безпеки");
                scoring.evaluate(applicationId);
                security.checkClient(applicationId);
                break;

            case "SCORING_PASSED":
                scoringResults.put(applicationId, true);
                checkApprovalsAndProceed(applicationId);
                break;

            case "SECURITY_PASSED":
                securityResults.put(applicationId, true);
                checkApprovalsAndProceed(applicationId);
                break;

            case "SCORING_FAILED":
            case "SECURITY_FAILED":
                rejectedApplications.put(applicationId, true);
                Logger.log(name, "Зупинка процесу по заявці " + applicationId + " через відмову від: " + sender.getName());
                manager.receiveRejection(applicationId, "Відмова підрозділу «" + sender.getName() + "»");
                break;

            case "CONTRACT_SIGNED":
                Logger.log(name, "Договір підписано -> передача розпорядження Касиру для заявки " + applicationId);
                cashier.issueFunds(applicationId);
                break;

            case "FUNDS_ISSUED":
                Logger.log(name, "Процес видачі кредиту за заявкою " + applicationId + " успішно завершено!");
                break;
        }
    }

    private void checkApprovalsAndProceed(String applicationId) {
        boolean isScoringOk = scoringResults.getOrDefault(applicationId, false);
        boolean isSecurityOk = securityResults.getOrDefault(applicationId, false);

        if (isScoringOk && isSecurityOk) {
            Logger.log(name, "Обидва висновки (Скоринг та Безпека) позитивні -> передача заявки " + applicationId + " в Юридичний відділ");
            legal.prepareAndSignContract(applicationId);
        }
    }
}