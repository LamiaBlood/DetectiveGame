import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Улики, которые собрал игрок
        Set<String> foundClues = new HashSet<>();

        // Заранее заданные улики из базы данных
        Set<String> databaseClues = new HashSet<>();
        databaseClues.add("Отпечаток пальца на двери");
        databaseClues.add("Запись камеры наблюдения");
        databaseClues.add("След обуви у окна");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Добро пожаловать в детективную игру!");

        // Меню повторяется, пока пользователь не выберет выход
        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить улику");
            System.out.println("2 - Проверить наличие улики");
            System.out.println("3 - Удалить улику");
            System.out.println("4 - Сравнить с базой данных");
            System.out.println("5 - Показать все найденные улики");
            System.out.println("6 - Выход");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Введите название новой улики: ");
                    String newClue = scanner.nextLine().trim();

                    if (newClue.isEmpty()) {
                        System.out.println("Название улики не может быть пустым!");
                    } else if (foundClues.add(newClue)) {
                        // add() возвращает true, только если элемент был новым
                        System.out.println("Улика \"" + newClue + "\" добавлена.");
                    } else {
                        System.out.println("Такая улика уже существует!");
                    }
                    break;

                case "2":
                    System.out.print("Введите название улики для проверки: ");
                    String clueToCheck = scanner.nextLine().trim();

                    if (foundClues.contains(clueToCheck)) {
                        System.out.println("Улика найдена.");
                    } else {
                        System.out.println("Такой улики нет среди найденных.");
                    }
                    break;

                case "3":
                    System.out.print("Введите название улики для удаления: ");
                    String clueToRemove = scanner.nextLine().trim();

                    if (foundClues.remove(clueToRemove)) {
                        System.out.println("Улика \"" + clueToRemove + "\" удалена.");
                    } else {
                        System.out.println("Улика не найдена, удалить её нельзя.");
                    }
                    break;

                case "4":
                    // Создаём копию найденных улик, чтобы не изменять исходный набор
                    Set<String> matches = new HashSet<>(foundClues);
                    matches.retainAll(databaseClues);

                    if (matches.isEmpty()) {
                        System.out.println("Совпадений с базой данных нет.");
                    } else {
                        System.out.println("Совпадения с базой данных:");
                        for (String clue : matches) {
                            System.out.println("- " + clue);
                        }
                    }
                    break;

                case "5":
                    if (foundClues.isEmpty()) {
                        System.out.println("Вы пока не нашли ни одной улики.");
                    } else {
                        System.out.println("Найденные улики:");
                        for (String clue : foundClues) {
                            System.out.println("- " + clue);
                        }
                    }
                    break;

                case "6":
                    System.out.println("Детективная игра завершена.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Неверный пункт меню! Выберите число от 1 до 6.");
                    break;
            }
        }
    }
}
