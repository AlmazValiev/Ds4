import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Введите год в формате ____");

        Scanner scanner = new Scanner(System.in);
        int x = scanner.nextInt();

        while (true) {
            if (x % 400 == 0 || x % 4 == 0 ) {
                System.out.println("В этом году 366 дней!");
                break;
            }
            else if (x % 400 > 0) {
                System.out.println("В этом году 365 дней!");
                break;
                }
            }
        }
    }