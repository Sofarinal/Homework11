public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");

        checkLeapYear(2000);
        checkLeapYear(2024);
        checkLeapYear(1900);
        checkLeapYear(2021);

        System.out.println();
        System.out.println("Задание 2");

        recommendApp(0, 2015);
        recommendApp(1, 2025);
        recommendApp(0, 2024);
        recommendApp(1, 2005);

        System.out.println();
        System.out.println("Задание 3");

        delivery(95);
        delivery(15);
        delivery(45);
        delivery(80);
        delivery(120);
    }

    /**
     * @param year
     */
    public static void checkLeapYear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void recommendApp (int osType, int clientDeviceYear) {
        int currentYear = 2025;
        String osName;
        if (osType == 0) {
            osName = "IOS";
        } else {
            osName = "Android";
        }
        String version;
        if (clientDeviceYear < currentYear) {
            version = "облегчённую версию";
        } else {
            version = "обычную версию";
        }
        System.out.println("Установите " + version + " приложение для " + osName + " по ссылке");
    }

    public static void delivery (int distance) {
        int days = calculateDeliveryDays (distance);
        if (days == 0) {
            System.out.println("Доставка на расстояние " + distance + " км невозможна");
        } else {
            System.out.println("Потребуется дней: " + days + " (расстояние: " + distance + " км)");
        }
    }

    public static int calculateDeliveryDays (int distance) {
        if (distance > 100) {
            return 0;
        }
        if (distance <= 20) {
            return 1;
        } else if (distance <= 60) {
            return 2;
        } else {
            return 3;
        }
    }
}