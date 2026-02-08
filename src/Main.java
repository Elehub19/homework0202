//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задача 1");
        int age = 19;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний" + "\n");
        }
        if (age < 18) {
            System.out.println("Если возраст человека равен " + age + ", то он не достиг совершеннолетия, нужно немного подождать" + "\n");
        }

        System.out.println("Задача 2");
        int temp = 6;
        if (temp < 5) {
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку" + "\n");
        }
        if (temp > 5) {
            System.out.println("На улице " + temp + " градусов, можно идти без шапки" + "\n");
        }

        System.out.println("Задача 3");
        int speed = 50;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + " км/ч, то придется заплатить штраф" + "\n");
        }
        if (speed < 60) {
            System.out.println("Если скорость " + speed + " км/ч, то можно ездить спокойно" + "\n");
        }

        System.out.println("Задача 4");
        int age1 = 25;
        if (age1 >= 2 && age1 <= 6) {
            System.out.println("Если возраст человека равен " + age1 + " лет, то ему нужно ходить в детский сад" + "\n");
        }
        if (age1 >= 7 && age1 <= 17) {
            System.out.println("Если возраст человека равен " + age1 + " лет, то ему нужно ходить в школу" + "\n");
        }
        if (age1 >= 18 && age1 <= 24) {
            System.out.println("Если возраст человека равен " + age1 + " лет, то его место в университете" + "\n");
        }
        if (age1 > 24) {
            System.out.println("Если возраст человека равен " + age1 + " лет, то ему пора ходить на работу" + "\n");
        }

        System.out.println("Задача 5");
        int age2 = 12;
        if (age2 < 5) {
            System.out.println("Если возраст ребенка равен " + age2 + " лет, то ему нельзя кататься на аттракционе" + "\n");
        }
        if (age2 > 5 && age2 <= 14) {
            System.out.println("Если возраст ребенка равен " + age2 + " лет, то ему можно кататься на аттракционе с сопровождением взрослого" + "\n");
        }
        if (age2 > 14) {
            System.out.println("Если возраст ребенка равен " + age2 + " лет, то ему можно кататься на аттракционе без сопровождения взрослого" + "\n");
        }

        System.out.println("Задача 6");
        int seat = 103;
        if (seat <= 102) {
            System.out.println("Место в вагоне есть" + "\n");
        } else {
            System.out.println("Свободных мест нет, вагон переполнен" + "\n");
        }
        if (seat <= 60) {
            System.out.println("Сидячее" + "\n");
        }
        if (seat > 60 && seat <= 102) {
            System.out.println("Стоячее" + "\n");
        }

        System.out.println("Задача 7");
        int one = 2;
        int two = 5;
        int three = 9;
        if (one >= two && two >= three) {
            System.out.println("Наибольшее число: " + one + "\n");
        } else if (two >= one && two >= three) {
            System.out.println("Наибольшее число: " + two + "\n");
        } else {
            System.out.println("Наибольшее число: " + three + "\n");
        }

    }
}