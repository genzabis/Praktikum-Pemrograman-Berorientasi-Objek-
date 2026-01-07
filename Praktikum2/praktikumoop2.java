import uas2.Mahasiswa;

class Mahasiswa {
    // data member (Property)
    String Nama = "nama mahasiswa";
    String Nim;

    // constructor
    Mahasiswa(String Nama, String Nim) {
        this.Nama = Nama;
        this.Nim = Nim;
    }

    // method tanpa return dan tanpa parameter
    void show() {
        System.out.println("Nama : " + this.Nama);
        System.out.println("Nim : " + this.Nim);

    }

    // method tanpa return, dengan parameter
    void setNama(String Nama) {
        this.Nama = Nama;
    }

    void setNim(String Nim) {
        this.Nim = Nim;
    }

    // method dengan return tidak menggunakan parameter
    String getNama() {
        return this.Nama;
    }

    String getNim() {
        return this.Nim;
    }

    // method dengan return dan menggunakan parameter
    String Hai(String message) {
        return message + "Hallo Juga " + this.Nama;

    }

}

public class praktikumoop2 {

    public static void main(String[] args) {
        Mahasiswa mahasiswa1 = new Mahasiswa("Rendi", "12345");
        mahasiswa1.show();
        mahasiswa1.setNama("Niam");
        mahasiswa1.setNim("2000");
        mahasiswa1.show();
        System.out.println(mahasiswa1.getNama());
        System.out.println(mahasiswa1.getNim());

        String data = mahasiswa1.Hai("Hallo!! ");
        System.out.println(data);

    }

}
