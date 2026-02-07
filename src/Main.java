public class Main {
    public static void main(String[] args) {
        // Задача 1 ИСПРАВЛЕНО
        System.out.println("Задача 1:");
        int age = 20;
        if (age >= 18) {
            System.out.println("Если возраст человека равен " + age + ", то он совершеннолетний");
        } else {
            System.out.println("Если возраст человека равен " + age +
                    ", то он не достиг совершеннолетия, нужно немного подождать");
        }

        // Задача 2 - ИСПРАВЛЕНО: добавлен else ИСПРАВЛЕНО
        System.out.println("\nЗадача 2:");
        int temperature = 3;
        if (temperature < 5) {
            System.out.println("На улице " + temperature +
                    " градусов, нужно надеть шапку");
        } else {
            System.out.println("На улице " + temperature +
                    " градусов, можно идти без шапки");
        }

        // Задача 3 - ИСПРАВЛЕНО: добавлен else ИСПРАВЛЕНО
        System.out.println("\nЗадача 3:");
        int speed = 70;
        if (speed > 60) {
            System.out.println("Если скорость " + speed +
                    ", то придется заплатить штраф");
        } else {
            System.out.println("Если скорость " + speed +
                    ", то можно ездить спокойно");
        }

        // Задача 4 - ИСПРАВЛЕНО: правильные выражения условного оператора ИСПРАВЛЕНО
        System.out.println("\nЗадача 4:");
        int personAge = 25;
        if (personAge >= 2 && personAge <= 6) {
            System.out.println("Если возраст человека равен " + personAge +
                    ", то ему нужно ходить в детский сад");
        } else if (personAge >= 7 && personAge <= 17) {
            System.out.println("Если возраст человека равен " + personAge +
                    ", то ему нужно ходить в школу");
        } else if (personAge >= 18 && personAge <= 24) {
            System.out.println("Если возраст человека равен " + personAge +
                    ", то ему нужно ходить в университет");
        } else if (personAge > 24) {
            System.out.println("Если возраст человека равен " + personAge +
                    ", то ему нужно ходить на работу");
        } else {
            System.out.println("Если возраст человека равен " + personAge +
                    ", то он слишком мал для учреждений");
        }

        // Задача 5 - ИСПРАВЛЕНО: правильное выражение и вывод в консоль ИСПРАВЛЕНО
        System.out.println("\nЗадача 5:");
        int childAge = 10;
        boolean hasAdult = true; // есть ли взрослый

        if (childAge < 5) {
            System.out.println("Если возраст ребенка равен " + childAge +
                    ", то ему нельзя кататься на аттракционе");
        } else if (childAge >= 5 && childAge <= 14) {
            if (hasAdult) {
                System.out.println("Если возраст ребенка равен " + childAge +
                        ", то ему можно кататься на аттракционе в сопровождении взрослого");
            } else {
                System.out.println("Если возраст ребенка равен " + childAge +
                        ", то ему нельзя кататься на аттракционе, так как нет сопровождения взрослого");
            }
        } else {
            System.out.println("Если возраст ребенка равен " + childAge +
                    ", то ему можно кататься на аттракционе без сопровождения взрослого");
        }

        // Задача 6 ИСПРАВЛЕНО
        System.out.println("\nЗадача 6:");
        int totalCapacity = 102;
        int seatingCapacity = 60;
        int currentPassengers = 95;

        if (currentPassengers < seatingCapacity) {
            System.out.println("В вагоне есть сидячие места");
        } else if (currentPassengers < totalCapacity) {
            System.out.println("В вагоне есть только стоячие места");
        } else if (currentPassengers == totalCapacity) {
            System.out.println("Вагон полностью забит, мест нет");
        } else {
            System.out.println("Вагон переполнен!");
        }

        // Задача 7 - ИСПРАВЛЕНО: правильное выражение и вывод в консоль ИСПРАВЛЕНО
        System.out.println("\nЗадача 7:");
        int one = 10;
        int two = 20;
        int three = 15;

        if (one > two && one > three) {
            System.out.println("Наибольшее число: " + one);
        } else if (two > one && two > three) {
            System.out.println("Наибольшее число: " + two);
        } else if (three > one && three > two) {
            System.out.println("Наибольшее число: " + three);
        } else if (one == two && two == three) {
            System.out.println("Все числа равны: " + one);
        } else if (one == two && one > three) {
            System.out.println("Два наибольших числа равны: " + one);
        } else if (one == three && one > two) {
            System.out.println("Два наибольших числа равны: " + one);
        } else if (two == three && two > one) {
            System.out.println("Два наибольших числа равны: " + two);
        }
    }
}