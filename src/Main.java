public class Main {
    public static void main(String[] args) {
        System.out.println("Задание 1");

        checkLeapYear(2000);
        checkLeapYear(2024);
        checkLeapYear(1900);
        checkLeapYear(2021);
    }

    /**
     * @param year
     */
    public static void checkLeapYear(int year) {
        boolean isLeap = false;
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            isLeap = true;
        }
        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }
}