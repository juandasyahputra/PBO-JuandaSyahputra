# Kumpulan Codingan Java PBO - Juanda Syahputra

Nama: Juanda Syahputra  
NIM: 20250801067  
Kampus: Universitas Esa Unggul  
Mata kuliah: Pemrograman Berorientasi Objek (PBO)

Folder ini berisi **23 file `.java`** dari repository GitHub PBO, dikelompokkan per pertemuan. Isi file Java dipertahankan sesuai versi yang tersimpan di GitHub. Semuanya berhasil diuji kompilasi menggunakan `javac` secara terpisah per folder.

## Isi Folder

| Folder | Materi | Jumlah Java | Program utama |
|---|---|---:|---|
| `pertemuan_01/codingan` | Pengenalan Java | 0 | Belum berhasil dipulihkan dari laporan |
| `pertemuan_02/codingan` | Volume Kubus | 1 | `prkubus` |
| `pertemuan_03/codingan` | Control Statement | 4 | `BilanganTerbesar`, `GanjilGenap`, `DiskonPembelian`, `NamaHari` |
| `pertemuan_04/codingan` | Fungsi dan Parameter | 1 | `Barber2` |
| `pertemuan_05/codingan` | Barbershop Sederhana | 1 | `barber5` |
| `pertemuan_06/codingan/Barbershop` | Encapsulation | 3 | `Barbershop` |
| `pertemuan_07/codingan/quiz` | Quiz | 2 | `Quiz1`, `Quiz2` |
| `pertemuan_07/codingan/memory_management` | Memory Management | 3 | `A_TypicalCallingSequence`, `B_SimpleVariables`, `C_ReferenceVariables` |
| `pertemuan_08/codingan/quiz` | Inheritance | 3 | `Quiz1Employee`, `Quiz2Fruits`, `Quiz3Person` |
| `pertemuan_09/codingan/Barbershop` | Hierarchical Inheritance | 5 | `Barbershop` |

## Buka di VS Code

1. Ekstrak ZIP ini terlebih dahulu (klik kanan file ZIP > **Extract All**).
2. Buka **Visual Studio Code**.
3. Pilih **File > Open Workspace from File...** dan pilih `Buka_di_VSCode.code-workspace` dari folder hasil ekstrak.
4. Bila diminta, pasang **Extension Pack for Java** dari Microsoft. Pastikan JDK sudah terpasang.
5. Klik file `.java` yang ingin dibaca atau dijalankan.

Kalau workspace terasa terlalu ramai, pilih **File > Open Folder** lalu buka satu folder codingan saja, misalnya `pertemuan_09/codingan/Barbershop`.

## Menjalankan Lewat Terminal VS Code

Contoh Pertemuan 2:

```powershell
cd pertemuan_02/codingan
javac prkubus.java
java prkubus
```

Contoh Pertemuan 3:

```powershell
cd pertemuan_03/codingan
javac *.java
java BilanganTerbesar
```

Contoh Pertemuan 9:

```powershell
cd pertemuan_09/codingan/Barbershop
javac *.java
java Barbershop
```

Perintah `cd` di atas dimulai dari folder utama hasil ekstrak, bukan dari subfolder yang sudah dibuka. Jika membuka subfolder langsung di VS Code, lewati perintah `cd`.

**Penting:** `Barbershop.java` pada Pertemuan 6 dan 9 mempunyai nama class sama, tetapi berada di folder berbeda. **Jalankan/kompilasi per folder**, bukan seluruh repository sekaligus, agar tidak terjadi bentrok class.

Catatan: source code yang hilang sebelumnya sudah direkonstruksi dari laporan praktikum sebelum disimpan di GitHub. File dalam ZIP ini sesuai dengan versi GitHub tersebut; tidak diklaim identik dengan semua file asli yang hilang. Untuk Pertemuan 1 belum tersedia source yang terverifikasi.
