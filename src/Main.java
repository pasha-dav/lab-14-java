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
        System.out.println("=== ЗАВДАННЯ 1: ВИДАЧА КРЕДИТУ (ШАБЛОН MEDIATOR) ===");
        Logger.resetTime(9, 0);

        CreditProcessCoordinator coordinator = new CreditProcessCoordinator();
        CreditManager manager = new CreditManager();
        ScoringService scoring = new ScoringService();
        SecurityService security = new SecurityService();
        LegalDepartment legal = new LegalDepartment();
        Cashier cashier = new Cashier();

        coordinator.registerDepartments(manager, scoring, security, legal, cashier);

        // Сценарій А: Успішна видача кредиту
        System.out.println("\n--- Сценарій 1.1: Позитивні висновки та видача коштів ---");
        manager.submitApplication("APP-001", "Іваненко Петро", 150000.0);

        // Сценарій Б: Відмова служби безпеки
        System.out.println("\n--- Сценарій 1.2: Служба безпеки відмовляє ---");
        security.setForceReject(true);
        manager.submitApplication("APP-002", "Сидоренко Олег", 500000.0);
    }

    private static void runTask2Scenario() {
        System.out.println("=== ЗАВДАННЯ 2: ЗМІНА КУРСУ ВАЛЮТ (ШАБЛОН OBSERVER) ===");
        Logger.resetTime(12, 0);

        CurrencyRateService rateService = new CurrencyRateService(41.80);

        BranchDisplay display = new BranchDisplay("Центральне відділення");
        OnlineBanking onlineBanking = new OnlineBanking();
        ConversionModule conversionModule = new ConversionModule();
        ClientAlertSubscriber client = new ClientAlertSubscriber("Коваленко Анна", 41.00);

        // Підписка учасників
        rateService.subscribe(display);
        rateService.subscribe(onlineBanking);
        rateService.subscribe(conversionModule);
        rateService.subscribe(client);

        // Крок 1: Зміна курсу на 41.50 (клієнт не отримує сповіщення про досягнення порогу)
        System.out.println("\n--- Крок 2.1: Курс змінюється на 41.50 (вище порогу 41.00) ---");
        rateService.setUsdRate(41.50);

        // Крок 2: Зміна курсу на 40.90 (клієнт отримує сповіщення)
        System.out.println("\n--- Крок 2.2: Курс змінюється на 40.90 (досягнуто поріг <= 41.00) ---");
        rateService.setUsdRate(40.90);

        // Крок 3: Клієнт відписується, курс знову змінюється
        System.out.println("\n--- Крок 2.3: Клієнт відписується, курс змінюється на 41.20 ---");
        rateService.unsubscribe(client);
        rateService.setUsdRate(41.20);
    }
}  