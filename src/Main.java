import common.Logger;
import task1_mediator.*;
import task2_observer.*;

public class Main {
    public static void main(String[] args) {
        runTask1Scenario();
        System.out.println("\n" + "=".repeat(80) + "\n");
        runTask2Scenario();
    }

    private static void runTask1Scenario() {
        System.out.println("ЗАВДАННЯ 1: ВИДАЧА КРЕДИТУ");
        Logger.resetTime(9, 0);

        CreditProcessCoordinator coordinator = new CreditProcessCoordinator();
        CreditManager manager = new CreditManager();
        ScoringService scoring = new ScoringService();
        SecurityService security = new SecurityService();
        LegalDepartment legal = new LegalDepartment();
        Cashier cashier = new Cashier();

        coordinator.registerDepartments(manager, scoring, security, legal, cashier);

        System.out.println("\nСценарій 1: Позитивні висновки та видача коштів");
        manager.submitApplication("APP-001", "Іваненко Петро", 150000.0);

        System.out.println("\nСценарій 2: Служба безпеки відмовляє");
        security.setForceReject(true);
        manager.submitApplication("APP-002", "Сидоренко Олег", 500000.0);
    }

    private static void runTask2Scenario() {
        System.out.println("ЗАВДАННЯ 2: ЗМІНА КУРСУ ВАЛЮТ");
        Logger.resetTime(12, 0);

        CurrencyRateService rateService = new CurrencyRateService(41.80);

        BranchDisplay display = new BranchDisplay("Центральне відділення");
        OnlineBanking onlineBanking = new OnlineBanking();
        ConversionModule conversionModule = new ConversionModule();
        ClientAlertSubscriber client = new ClientAlertSubscriber("Коваленко Анна", 41.00);

        rateService.subscribe(display);
        rateService.subscribe(onlineBanking);
        rateService.subscribe(conversionModule);
        rateService.subscribe(client);

        System.out.println("\n--- Крок 1: Курс змінюється на 41.50 (вище порогу 41.00) ---");
        rateService.setUsdRate(41.50);

        System.out.println("\n--- Крок 2: Курс змінюється на 40.90 (досягнуто поріг <= 41.00) ---");
        rateService.setUsdRate(40.90);

        System.out.println("\n--- Крок 3: Клієнт відписується, курс змінюється на 41.20 ---");
        rateService.unsubscribe(client);
        rateService.setUsdRate(41.20);
    }
}  