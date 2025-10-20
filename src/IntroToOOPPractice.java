import java.util.Scanner;

public class IntroToOOPPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Introduction to OOP
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk memahami
         * perbedaan antara pemrograman prosedural dan object-oriented.
         */

        // ===== SEBELUM OOP: CARA PROSEDURAL =====
        System.out.println("=== SEBELUM OOP: CARA PROSEDURAL ===");

        // Latihan 1: Data mahasiswa dengan variabel terpisah (cara lama)
        // Buat variabel untuk menyimpan data 3 mahasiswa

        // Setiap mahasiswa memiliki: nama, nim, jurusan, ipk

        String namaMhs1 = "Budi"; // Isi dengan data mahasiswa 1
        String nimMhs1 = "12345";
        String jurusanMhs1 = "Akuntansi";
        double ipkMhs1 = 3.4;

        String namaMhs2 = "Asep"; // Isi dengan data mahasiswa 2
        String nimMhs2 = "54321";
        String jurusanMhs2 = "BisDig";
        double ipkMhs2 = 3.5;

        String namaMhs3 = "Risky"; // Isi dengan data mahasiswa 3
        String nimMhs3 = "13254";
        String jurusanMhs3 = "Hukum";
        double ipkMhs3 = 2.9;

        // Print semua data mahasiswa menggunakan cara prosedural
        // Implementasikan printing untuk semua mahasiswa

        System.out.println("- Mahasiswa 1: ");
        System.out.println("Nama: " + namaMhs1);
        System.out.println("NIM: " + nimMhs1);
        System.out.println("Jurusan" + jurusanMhs1);
        System.out.println("IPK: " + ipkMhs1);

        System.out.println("- Mahasiswa 2: ");
        System.out.println("Nama: " + namaMhs2);
        System.out.println("NIM: " + nimMhs2);
        System.out.println("Jurusan" + jurusanMhs2);
        System.out.println("IPK: " + ipkMhs2);

        System.out.println("- Mahasiswa 3: ");
        System.out.println("Nama: " + namaMhs3);
        System.out.println("NIM: " + nimMhs3);
        System.out.println("Jurusan" + jurusanMhs3);
        System.out.println("IPK: " + ipkMhs3);


        System.out.println("\\n=== MASALAH DENGAN CARA PROSEDURAL ===");
        // Tuliskan dalam komentar 3 masalah yang Anda lihat dari cara di atas
        //Terlalu banyak variabel, ribet bikin satu-satu

        // ===== DENGAN OOP: CARA OBJECT-ORIENTED =====
        System.out.println("\\n=== DENGAN OOP: CARA OBJECT-ORIENTED ===");

        // Latihan 2: Menggunakan class Mahasiswa (akan dibuat di bawah)
        // Buat 3 object Mahasiswa
        // Set data untuk setiap mahasiswa
        // Print menggunakan method dari class

        // Buat object mahasiswa dan isi datanya


        // ===== ANALOGI DUNIA NYATA =====
        System.out.println("\\n=== ANALOGI DUNIA NYATA ===");

        // Latihan 3: Implementasi analogi perpustakaan
        // Buat beberapa object Buku
        // Buat object Mahasiswa yang meminjam buku
        // Simulasikan proses peminjaman

        // Implementasikan analogi perpustakaan

        // ===== KEUNTUNGAN OOP =====
        System.out.println("\\n=== KEUNTUNGAN OOP ===");
        // Tuliskan dalam komentar 5 keuntungan OOP yang Anda rasakan
    }
}

// ===== DEFINISI CLASS =====

// Buat class Mahasiswa dengan struktur berikut:
class Mahasiswa {
    // Instance variables
    // Definisikan instance variables untuk nama, nim, jurusan, ipk

    // Constructor
    // Buat constructor untuk inisialisasi data mahasiswa

    // Methods
    // Buat method untuk menampilkan informasi mahasiswa
    // Buat method untuk mengecek apakah mahasiswa lulus (IPK >= 2.75)
    // Buat method untuk menghitung predikat berdasarkan IPK
}

// Buat class Buku dengan struktur berikut:
class Buku {
    // Instance variables
    // Definisikan variables untuk judul, penulis, isbn, tahunTerbit, tersedia

    // Constructor
    // Buat constructor

    // Methods
    // Buat method untuk menampilkan info buku
    // Buat method untuk meminjam buku
    // Buat method untuk mengembalikan buku
}

// Buat class Perpustakaan yang mengelola buku dan peminjaman
class Perpustakaan {
    // Implementasikan class perpustakaan
}
