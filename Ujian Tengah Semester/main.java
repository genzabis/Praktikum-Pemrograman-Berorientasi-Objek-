// mendefinisikan sebuah class, disini saya menggunakan class barang
class barang {
    // property
    String Nama = "nama barang"; // mendeklarasikan sebuah variabel
    String No; // mendeklarasikan sebuah variabel

    // constructor class barang
    barang(String Nama, String No) { // constructor dengan 2 parameter
        this.Nama = Nama; // mengisikan property Nama dengan nilai parameter Nama
        this.No = No; // mengisikan property No dengan nilai parameter No
    }

    // method tanpa retur dan parameter
    void show() {
        System.out.println("Nama : " + this.Nama); // mencetak nilai Nama
        System.out.println("No : " + this.No); // mencetak nilai No

    }

    // method setter, method tanpa return dengan parameter
    void setNama(String Nama) { // untuk mengubah nilai Nama
        this.Nama = Nama; // untuk mengubah property Nama
    }

    void setNo(String No) { // untuk mengubah nilai No
        this.No = No; // mengubah nilai property No
    }

    // method getter, method dengan return tidak menggunakan parameter
    String getNama() { // method untuk mengambil nilai Nama
        return this.Nama; // mengembalikan nilai property Nama
    }

    String getNo() { // method untuk mengambil nilai No
        return this.No; // mengembalikan nilai property No
    }

    // method dengan return menggunakan parameter
    String Inibarang(String message) { // method dengan parameter message
        return message + "Ini adalah " + this.Nama; // mengembalikan string gabungan

    }

}

public class main {

    public static void main(String[] args) {
        barang barang1 = new barang("Laptop Lenovo", "1"); // membuat objek baru dari class barang
        barang1.show(); // memanggil method show, menampilkan data awal
        barang1.setNama("Laptop Asus"); // mengubah nama barang
        barang1.setNo("2"); // mengubah no barang
        barang1.show(); // menampilkan data setelah diubah
        System.out.println(barang1.getNama()); // mencetak nama menggunakan getter
        System.out.println(barang1.getNo()); // mencetak no menggunakan getter

        String data = barang1.Inibarang(""); // memanggil method Inibarang
        System.out.println(data); // mencetak hasilnyaa

    }

}