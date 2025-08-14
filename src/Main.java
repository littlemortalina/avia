public class Main {
    public static void main(String[] args) {

        // Назначение переменных для хранения стоимости билета
        // стоимости билета и количества рублей для одной бонусной мили
        int price = 18_500;
        int rub = 20;


        // Рассчёт количества бонусных миль
        int miles = price / rub;
        System.out.println("Начислено миль: " + miles);
    }
}