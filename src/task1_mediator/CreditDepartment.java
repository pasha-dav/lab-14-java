package task1_mediator;

public abstract class CreditDepartment {
    protected LoanMediator mediator;
    protected final String name;

    public CreditDepartment(String name) {
        this.name = name;
    }

    public void setMediator(LoanMediator mediator) {
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }
}