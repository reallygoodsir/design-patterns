package patterns.gof.behavioral.observer;

public class Main {
    public static void main(String[] args) {
        WeatherStation station = new WeatherStation();

        Observer phone = new PhoneDisplay();
        Observer window = new WindowDisplay();

        station.addObserver(phone);
        station.addObserver(window);

        station.setTemperature(25);  // Notifies both observers
        station.setTemperature(30);  // Notifies again
    }
}

