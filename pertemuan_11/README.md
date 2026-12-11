# Pertemuan 11 - Exception Handling

**Nama:** Juanda Syahputra
**NIM:** 20250801067

## Soal 1 - Tebak Output

**Output:**

```text
A
C
D
E
```

**Penjelasan:**

Huruf B tidak tercetak karena terjadi `ArrayIndexOutOfBoundsException` saat program mengakses `angka[3]`. Array tersebut hanya memiliki indeks 0 sampai 2.

Program langsung berpindah ke blok `catch` dan mencetak C, kemudian blok `finally` mencetak D. Setelah itu, program melanjutkan proses dan mencetak E.

## Soal 2 - Identifikasi Jenis Exception

| No | Potongan Kode                             | Jenis Exception                |
| -- | ----------------------------------------- | ------------------------------ |
| 1  | `int hasil = 15 / 0;`                     | ArithmeticException            |
| 2  | `nama.length()` ketika nama bernilai null | NullPointerException           |
| 3  | `Integer.parseInt("sepuluh")`             | NumberFormatException          |
| 4  | `data[5]`                                 | ArrayIndexOutOfBoundsException |

**Penjelasan:**

1. ArithmeticException terjadi karena bilangan bulat dibagi dengan nol.
2. NullPointerException terjadi karena mengakses method dari referensi yang bernilai null.
3. NumberFormatException terjadi karena teks "sepuluh" tidak dapat dikonversi menjadi integer.
4. ArrayIndexOutOfBoundsException terjadi karena indeks yang diakses berada di luar batas array.

## Soal 3 - Cari dan Perbaiki Bug

**Kesalahan:**

1. `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`. Exception yang lebih spesifik seharusnya diletakkan terlebih dahulu.
2. Tidak terdapat `sc.nextLine()` untuk membuang input yang salah, sehingga program dapat mengalami perulangan terus-menerus.

**Perbaikan Codingan:**

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
                break;
            }
        }

        sc.close();
    }
}
```

**Contoh Output:**

```text
Masukkan umur: dua puluh
Harus berupa angka!
Masukkan umur: 20
Umur: 20
```

## Soal 4 - Penggunaan throw dan throws

**Codingan:**

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah)
            throws Exception {

        if (jumlah <= 0) {
            throw new Exception(
                "Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception(
                "Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: "
                + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
```

**Output:**

```text
Saldo tidak mencukupi
```

**Penjelasan:**

`throw` digunakan untuk melempar exception ketika kondisi tidak sesuai. Sedangkan `throws` digunakan untuk menyatakan bahwa method dapat melempar exception.

Method `e.getMessage()` digunakan untuk menampilkan pesan dari exception tersebut.

## Soal 5 - Multi-catch, Loop dan Finally

**Codingan:**

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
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
```

**Contoh Output:**

```text
Masukkan bilangan a: sepuluh
Input harus berupa angka!
--- Proses pengecekan selesai ---

Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak boleh dibagi dengan nol!
--- Proses pengecekan selesai ---

Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

**Penjelasan:**

Program menggunakan `try-catch` untuk menangani kesalahan input dan pembagian dengan nol. Perulangan `while (true)` digunakan agar pengguna dapat mengulang input sampai pembagian berhasil.

Blok `finally` digunakan untuk menampilkan pesan bahwa proses pengecekan telah selesai pada setiap percobaan.

## Kesimpulan

Exception Handling digunakan untuk menangani kesalahan yang terjadi ketika program berjalan. Dengan menggunakan `try`, `catch`, `finally`, `throw`, dan `throws`, program dapat menangani kesalahan dengan lebih baik.
