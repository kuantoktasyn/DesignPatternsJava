import java.util.Scanner;

// 1. Интерфейс стратегии
interface PaymentStrategy {
    void pay(double amount);
}

// 2. Конкретные стратегии
class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("✅ Оплата " + amount + " тг банковской картой выполнена успешно.");
    }
}

class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("✅ Оплата " + amount + " тг через PayPal выполнена успешно.");
    }
}

class CryptoPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("✅ Оплата " + amount + " тг криптовалютой выполнена успешно.");
    }
}

// 3. Контекст
class PaymentContext {
    private PaymentStrategy strategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void executePayment(double amount) {
        if (strategy == null) {
            System.out.println("⚠️ Ошибка: способ оплаты не выбран!");
            return;
        }
        strategy.pay(amount);
    }
}

// 4. Клиентский код
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        System.out.println("=== Выберите способ оплаты ===");
        System.out.println("1 - Банковская карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");
        System.out.print("Ваш выбор: ");
        int choice = scanner.nextInt();

        switch (choice) {
            case 1:
                context.setPaymentStrategy(new CreditCardPayment());
                break;
            case 2:
                context.setPaymentStrategy(new PayPalPayment());
                break;
            case 3:
                context.setPaymentStrategy(new CryptoPayment());
                break;
            default:
                System.out.println("❌ Неверный выбор!");
                return;
        }

        System.out.print("Введите сумму оплаты: ");
        double amount = scanner.nextDouble();

        context.executePayment(amount);
    }
}
