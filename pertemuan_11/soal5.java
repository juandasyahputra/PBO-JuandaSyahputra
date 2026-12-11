import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException | ArithmeticException e) {

                if (e instanceof InputMismatchException) {
                    System.out.println("Input harus berupa angka!");
                    sc.nextLine();
                } else {
                    System.out.println("Tidak boleh dibagi dengan nol!");
                }

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}