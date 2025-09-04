import java.util.Scanner;

public class ChanLeZero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap mot so nguyen: ");
        int n = scanner.nextInt();

        // Kiểm tra số chẵn, lẻ, hoặc zero
        if (n == 0) {
            System.out.println("So " + n + " la so zero.");
        } else if (n % 2 == 0) {
            System.out.println("So " + n + " la so chan.");
        } else {
            System.out.println("So " + n + " la so le.");
        }
        scanner.close();
    }
}