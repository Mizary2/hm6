//TIP Чтобы <b>запустить</b> код, нажмите <shortcut actionId="Run"/> или
// нажмите на значок <icon src="AllIcons.Actions.Execute"/> на полях.
public class Main {
    public static void main(String[] args) {

        //q1

        for (int a = 1; a <= 10; a++) {
            System.out.println(a);
        }

        //q2

        for (int b = 10; b >= 1; b--) {
            System.out.println(b);
        }

        //q3

        for (int c = 0; c <= 17; c = c + 2){
            System.out.println(c);
        }

        //q4

        for (int d = 10; d >= -10; d--){
            System.out.println(d);
        }

        //q5

        for (int e = 1904; e <= 2096; e = e + 4){
            System.out.println (e + " год является високосным");
        }

        //q6

        for (int f = 7; f <=98; f = f + 7){
            System.out.println(f);
        }

        //q7

        for (int g = 1; g <= 512; g = g * 2){
            System.out.println(g);
        }

        //q8

        int monthlySavings = 29000;
        int savings = 0;

        for (int month = 1; month <= 12; month++) {
            savings += monthlySavings;
            System.out.println("Месяц " + month + ", сумма накоплений равна " + savings + " рублей");
        }

        //q9

        double totalSavings = 0.0;

        for (int month = 1; month <= 12; month++) {
            totalSavings = totalSavings + 29000;
            totalSavings = totalSavings + (totalSavings * 0.01);
            System.out.println("Месяц " + month + ", сумма накоплений равна " + (int)totalSavings + " рублей");
        }

        //q10

        int number = 2;

        for (int i = 1; i <= 10; i++){
            System.out.println(number + " * " + i + " = " + (number * i));
        }
    }
}