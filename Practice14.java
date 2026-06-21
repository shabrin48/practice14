import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Practice14 {

    static Scanner scanner = new Scanner(System.in);
    static String filePath = "diary.txt";
    static DateTimeFormatter formatter;

    public static void main(String[] args) {
        setupDateTimeFormat();
        setupFileOnStart();

        while (true) {
            System.out.println("1. Додати запис");
            System.out.println("2. Прочитати записи");
            System.out.println("3. Видалити запис за датою");
            System.out.println("0. Вихід");
            System.out.print("Ваш вибір: ");
            int choice;

            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Помилка: Введено некоректний символ. Очікується число.\n");
                scanner.nextLine();
                continue;
            }

            if (choice == 1) {
                writeNote();
            } else if (choice == 2) {
                readNotes();
            } else if (choice == 3) {
                deleteNote();
            } else if (choice == 0) {
                handleExit();
                break;
            } else {
                System.out.println("Некоректний вибір. Спробуйте ще раз.\n");
            }
        }
    }

    private static void setupDateTimeFormat() {
        System.out.println("--- Налаштування формату дати та часу ---");
        System.out.println("1. Стандартний (dd.MM.yyyy HH:mm:ss)");
        System.out.println("2. Власний формат");
        System.out.print("Оберіть варіант: ");
        String option = scanner.nextLine();

        if (option.equals("2")) {
            System.out.print("Введіть ваш шаблон (наприклад, yyyy-MM-dd HH:mm): ");
            try {
                formatter = DateTimeFormatter.ofPattern(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Невірний формат! Встановлено стандартний.");
                formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
            }
        } else {
            formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        }
    }

    private static void setupFileOnStart() {
        System.out.println("\n1. Відновити існуючий щоденник з файлу");
        System.out.println("2. Створити новий щоденник");
        System.out.print("Ваш вибір: ");
        String op = scanner.nextLine();

        System.out.print("Введіть розташування/ім'я файлу (наприклад, diary.txt): ");
        filePath = scanner.nextLine();

        File file = new File(filePath);
        if (op.equals("1")) {
            if (!file.exists()) {
                System.out.println("[Файл не знайдено! Щоденник буде створено автоматично при першому записі]");
            } else {
                System.out.println("Щоденник успішно знайдено та підключено.");
            }
        } else {
            if (file.exists()) {
                file.delete();
            }
            System.out.println("Створено чистий щоденник.");
        }
    }

    public static void writeNote() {
        LocalDateTime now = LocalDateTime.now();
        String date = now.format(formatter);
        System.out.println("Таймстамп запису: " + date);

        System.out.print("Додайте новий запис: ");
        String message = scanner.nextLine();