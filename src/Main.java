public class Main {

    public static void main(String[] args) {

//Task 1

        int clientOS = 0;

        if (clientOS == 1){
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        else System.out.println("Установите версию приложения для iOS по ссылке");

//Task 2

        int clientDeviceYear = 2019;

        if (clientOS == 1 && clientDeviceYear >= 2015){
            System.out.println("Установите версию приложения для Android по ссылке");
        } else if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= 2015){
            System.out.println("Установите версию приложения для iOS по ссылке");
        }
        else System.out.println("Установите облегченную версию приложения для iOS по ссылке");

// Task 3

        int year = 2000;

        if (year > 1584 && year % 4 == 0){
            if (year % 100 != 0 || year % 400 == 0){
                System.out.println(year + " год является високосным");
            } else System.out.println(year + " год не является високосным");
        } else System.out.println(year + " год не является високосным");

//Task 4

        int deliveryDistance = 95;
        
        int deliveryTime = 1;

        if (deliveryDistance <= 20 ){
            System.out.println("Потребуется дней: " + deliveryTime);
        } else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            System.out.println("Потребуется дней: " + (deliveryTime + 1));
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            System.out.println("Потребуется дней: " + (deliveryTime + 2));
        } else System.out.println("Доставки нет");

//Task 5

        int monthNumber = 12;

        if ( monthNumber <= 12 && monthNumber >= 1) {
            switch (monthNumber) {
                case 1:
                    System.out.println("Это зима");
                    break;
                case 2:
                    System.out.println("Это зима");
                    break;
                case 3:
                    System.out.println("Это весна");
                    break;
                case 4:
                    System.out.println("Это весна");
                    break;
                case 5:
                    System.out.println("Это весна");
                    break;
                case 6:
                    System.out.println("Это лето");
                    break;
                case 7:
                    System.out.println("Это лето");
                    break;
                case 8:
                    System.out.println("Это лето");
                    break;
                case 9:
                    System.out.println("Это осень");
                    break;
                case 10:
                    System.out.println("Это осень");
                    break;
                case 11:
                    System.out.println("Это осень");
                    break;
                case 12:
                    System.out.println("Это зима");
                    break;
            }
        }

    }
}
