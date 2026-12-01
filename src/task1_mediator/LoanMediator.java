package task1_mediator;

public interface LoanMediator {
    void notify(CreditDepartment sender, String event, String applicationId);
}