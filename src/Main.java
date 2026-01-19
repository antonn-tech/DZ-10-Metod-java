import java.util.Arrays;
import java.util.Scanner;

// Головний метод для запуску всіх завдань
void main() {
    Scanner scanner = new Scanner(System.in);

    // 1. Квадрат числа
    System.out.print("1. Введіть ціле число: ");
    int num = scanner.nextInt();
    printSquare(num);

    // 2. Об'єм циліндра
    System.out.print("\n2. Введіть радіус та висоту циліндра: ");
    double radius = scanner.nextDouble();
    double height = scanner.nextDouble();
    double volume = calculateCylinderVolume(radius, height);
    System.out.println("Об'єм циліндра: " + volume);

    // 3. Сума масиву
    int[] numbers = {10, 20, 30, 40, 50};
    System.out.println("\n3. Масив чисел: " + Arrays.toString(numbers));
    System.out.println("Сума елементів: " + sumArray(numbers));

    // 4. Реверс рядка
    scanner.nextLine(); // Очищення буфера
    System.out.print("\n4. Введіть рядок: ");
    String inputStr = scanner.nextLine();
    System.out.println("Рядок у зворотному порядку: " + reverseString(inputStr));

    // 5. Степінь числа
    System.out.print("\n5. Введіть основу (a) та показник (b): ");
    int a = scanner.nextInt();
    int b = scanner.nextInt();
    System.out.println("Результат " + a + "^" + b + " = " + power(a, b));

    // 6. Повторення тексту
    System.out.print("\n6. Введіть кількість повторів (n) та текст: ");
    int n = scanner.nextInt();
    scanner.nextLine(); // Очищення буфера
    String text = scanner.nextLine();
    repeatText(n, text);
}

// --- МЕТОДИ ДЛЯ ЗАВДАНЬ ---

        // 1. Метод виведення квадрата
        void printSquare(int number) {
            System.out.println("Квадрат числа " + number + " дорівнює " + (number * number));
        }

        // 2. Метод розрахунку об'єму циліндра
        double calculateCylinderVolume(double r, double h) {
            return Math.PI * Math.pow(r, 2) * h;
        }

        // 3. Метод суми масиву
        int sumArray(int[] arr) {
            int sum = 0;
            for (int num : arr) {
                sum += num;
            }
            return sum;
        }

        // 4. Метод реверсу рядка
        String reverseString(String str) {
            return new StringBuilder(str).reverse().toString();
        }

        // 5. Метод піднесення до степеня
        long power(int a, int b) {
            return (long) Math.pow(a, b);
        }

        // 6. Метод повторення тексту
        void repeatText(int n, String text) {
            for (int i = 0; i < n; i++) {
                System.out.println(text);
            }
        }