import java.util.Scanner;

public class D7E2 {

    static abstract class Beverage {

        final void prepareRecipe() {
            boilWater();
            brew();

            if (customerWantsCondiments()) {
                addCondiments();
            }

            pourInCup();
        }

        void boilWater() {
            System.out.println("Кипятим воду");
        }

        void pourInCup() {
            System.out.println("Наливаем в чашку");
        }

        abstract void brew();

        abstract void addCondiments();

        boolean customerWantsCondiments() {
            return true;
        }
    }

    static class Tea extends Beverage {

        void brew() {
            System.out.println("Завариваем чай");
        }

        void addCondiments() {
            System.out.println("Добавляем лимон");
        }
    }

    static class Coffee extends Beverage {

        void brew() {
            System.out.println("Завариваем кофе");
        }

        void addCondiments() {
            System.out.println("Добавляем сахар и молоко");
        }

        boolean customerWantsCondiments() {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Добавить сахар и молоко? (yes/no): ");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                return true;
            }
            if (answer.equalsIgnoreCase("no")) {
                return false;
            }

            System.out.println("Некорректный ввод. Добавки не будут добавлены.");
            return false;
        }
    }

    static class HotChocolate extends Beverage {

        void brew() {
            System.out.println("Растворяем какао порошок");
        }

        void addCondiments() {
            System.out.println("Добавляем маршмеллоу");
        }
    }


    public static void main(String[] args) {

        System.out.println("Приготовление чая");
        Beverage tea = new Tea();
        tea.prepareRecipe();

        System.out.println("\nПриготовление кофе");
        Beverage coffee = new Coffee();
        coffee.prepareRecipe();

        System.out.println("\nПриготовление горячего шоколада");
        Beverage chocolate = new HotChocolate();
        chocolate.prepareRecipe();
    }
}