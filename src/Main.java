public class Main {
    public static void main(String[] args) {
        // Задача 1
        short clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }

        // Задача 2
        int clientDeviceYear = 2015;
        if (clientDeviceYear < 2015) {
            switch (clientOS) {
                case 0:
                    System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                case 1:
                    System.out.println("Установите облегченную версию приложения для Android по ссылке");
            }
        } else {
            switch (clientOS) {
                case 0:
                    System.out.println("Установите версию приложения для iOS по ссылке");
                case 1:
                    System.out.println("Установите версию приложения для Android по ссылке");
            }
        }

        // Задача 3
        int year = 2025;
        if ((year > 1584) && ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }

        // Задача 4
        int deliveryDistance = 95;
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет");
        } else {
            int deliveryDays = 1;
            if (deliveryDistance > 60) {
                deliveryDays += 2;
            }
            else if (deliveryDistance > 20) {
                deliveryDistance += 1;
            }
            System.out.println("Потребуется дней: " + deliveryDays);
        }

        // Задача 5
        int monthNumber = 12;
        String season;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону лето");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println(monthNumber + "-й месяц принадлежит к сезону осень");
                break;
            default:
                System.out.println("некорректный номер месяца");
                break;
        }
    }
}