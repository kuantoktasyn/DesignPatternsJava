import java.util.ArrayList;
import java.util.List;

// 1. Интерфейс наблюдателя
interface Observer {
    void update(String currency, double rate);
}

// 2. Интерфейс субъекта
interface Subject {
    void attach(Observer o);
    void detach(Observer o);
    void notifyObservers(String currency, double rate);
}

// 3. Класс субъекта
class CurrencyExchange implements Subject {
    private List<Observer> observers = new ArrayList<>();

    @Override
    public void attach(Observer o) {
        observers.add(o);
        System.out.println("👀 Добавлен новый наблюдатель.");
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
        System.out.println("🚫 Наблюдатель удалён.");
    }

    @Override
    public void notifyObservers(String currency, double rate) {
        for (Observer o : observers) {
            o.update(currency, rate);
        }
    }

    public void setRate(String currency, double rate) {
        System.out.println("\n💱 Курс валюты " + currency + " обновлён: " + rate);
        notifyObservers(currency, rate);
    }
}

// 4. Конкретные наблюдатели
class MobileAppObserver implements Observer {
    @Override
    public void update(String currency, double rate) {
        System.out.println("📱 Мобильное приложение: курс " + currency + " = " + rate);
    }
}

class WebSiteObserver implements Observer {
    @Override
    public void update(String currency, double rate) {
        System.out.println("💻 Веб-сайт обновлён: " + currency + " = " + rate);
    }
}

class BankSystemObserver implements Observer {
    @Override
    public void update(String currency, double rate) {
        System.out.println("🏦 Банковская система получила обновление: " + currency + " = " + rate);
    }
}

// 5. Клиентский код
public class ObserverDemo {
    public static void main(String[] args) {
        CurrencyExchange exchange = new CurrencyExchange();

        Observer mobile = new MobileAppObserver();
        Observer web = new WebSiteObserver();
        Observer bank = new BankSystemObserver();

        exchange.attach(mobile);
        exchange.attach(web);
        exchange.attach(bank);

        exchange.setRate("USD", 485.20);
        exchange.setRate("EUR", 512.60);

        exchange.detach(web);

        exchange.setRate("USD", 487.10);
    }
}
