package patterns.gof.behavioral.template;

public class Main {
    public static void main(String[] args) {
        DrinkMaker tea = new Tea();
        tea.prepareDrink();

        System.out.println();

        DrinkMaker coffee = new Coffee();
        coffee.prepareDrink();
    }
}
