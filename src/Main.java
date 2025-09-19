//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
    int[] weeklyExpenses = { 15000, 18000, 13000, 22000, 12000};
    int total = 0;
        for (int expense : weeklyExpenses) {
            total += expense;
        }
        System.out.println("Сумма трат за месяц составила " + total + " рублей");

        System.out.println("Задача 2");
        int min = weeklyExpenses[0];
        int max = weeklyExpenses[0];

        for (int i = 1; i < weeklyExpenses.length; i++) {
            if (weeklyExpenses[i] < min) min = weeklyExpenses[i];
            if (weeklyExpenses[i] > max) max = weeklyExpenses[i];
        }
        System.out.println("Минимальная сумма трат за неделю составила " + min + " рублей");
        System.out.println("Максимальная сумма трат за неделю составила " + max + " рублей");

        System.out.println("Задача 3");
        double average = (double) total / weeklyExpenses.length;
        System.out.printf("Средняя сумма трат за месяц составила %.2f рублей", average);
        System.out.println();
        System.out.println("Задача 4");
        char[] reverseFullName = {'n', 'a', 'v', 'I', ' ', 'v', 'o', 'n', 'a', 'v', 'I'};
        System.out.print("До разворота: ");
        System.out.println(reverseFullName);
        for (int i = 0; i < reverseFullName.length / 2; i++) {
            char temp = reverseFullName[i];
            reverseFullName[i] = reverseFullName[reverseFullName.length - 1 - i];
            reverseFullName[reverseFullName.length - 1 - i] = temp;
        }

        System.out.print("После разворота: ");
        System.out.println(reverseFullName);
            }
    }