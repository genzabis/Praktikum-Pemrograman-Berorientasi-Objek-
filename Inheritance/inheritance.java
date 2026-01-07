// Kelas induk (Parent Class/Superclass)
class Orang {
    // Data member (property) pada kelas induk
    String nama;
    
    // Constructor kelas induk
    Orang(String nama) {
        this.nama = nama;
    }
    
    // Method untuk mendapatkan nama
    String getNama() {
        return this.nama;
    }
}

// Kelas Mahasiswa sekarang mewarisi dari kelas Orang
class Mahasiswa extends Orang {
    // Tambahan data member spesifik untuk Mahasiswa
    String nim;

    // Constructor kelas Mahasiswa yang memanggil constructor kelas induk
    Mahasiswa(String nama, String nim) {
        // Memanggil constructor kelas induk menggunakan super
        super(nama);
        // Inisialisasi nim yang spesifik untuk kelas Mahasiswa
        this.nim = nim;
    }

    // Method untuk menampilkan informasi
    void show() {
        System.out.println("Nama : " + this.nama);
        System.out.println("Nim : " + this.nim);
    }

    // Method untuk mengubah NIM
    void setNim(String nim) {
        this.nim = nim;
    }

    // Method untuk mendapatkan NIM
    String getNim() {
        return this.nim;
    }

    // Method dengan return dan parameter
    String Hai(String message) {
        return message + "Hallo Juga " + this.nama;
    }
}

// Kelas utama untuk menjalankan program
public class inheritance{
    public static void main(String[] args) {
        // Membuat objek Mahasiswa
        Mahasiswa mahasiswa1 = new Mahasiswa("Rendi", "12345");
        
        // Menampilkan informasi mahasiswa
        mahasiswa1.show();
        
        // Mengubah nama dan NIM
        mahasiswa1.setNim("2000");
        
        // Menampilkan kembali informasi mahasiswa setelah perubahan
        mahasiswa1.show();
        
        // Menampilkan nama menggunakan method dari kelas induk
        System.out.println(mahasiswa1.getNama());
        
        // Menampilkan NIM
        System.out.println(mahasiswa1.getNim());
        
        // Memanggil method Hai
        String data = mahasiswa1.Hai("Hallo!! ");
        System.out.println(data);
    }
}