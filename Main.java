import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        PasswordChecker passwordChecker = new PasswordChecker();
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите мин. длину пароля:");
        passwordChecker.setMinLength(sc.nextInt());

        System.out.println("Введите макс.допустимое количество повторений символа подряд:");
        passwordChecker.setMaxRepeats(sc.nextInt());

        while (true) {
            System.out.println("Введите пароль или end:");
            String input = sc.next();
            boolean check = passwordChecker.verify(input);
            if (input.equals("end")) {
                System.out.println("Программа завершена");
                break;
            }
            if (check) {
                System.out.println("Подходит!");
            } else {
                System.out.println("Не подходит!");
            }

        }
    }
}
