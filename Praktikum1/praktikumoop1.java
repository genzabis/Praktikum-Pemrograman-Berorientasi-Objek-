class Mahasiswa {
    String Nama;
    String Nim;
    String Jurusan;

    Mahasiswa(String InputNama, String InputNim, String InputJurusan) {
        Nama = InputNama;
        Nim = InputNim;
        Jurusan = InputJurusan;

        System.out.println(Nama);
        System.out.println(Nim);
        System.out.println(Jurusan);
    }

}

public class praktikumoop1 {

    public static void main(String[] args) throws Exception {
        // instansiasi atau membuat objek
        Mahasiswa mahasiswa1 = new Mahasiswa("Niamilah Nabil Syahputa", "234110601087", "Informatika");
        Mahasiswa mahasiswa2 = new Mahasiswa("Rudi", "234110601088", "Ars");
        /*
         * mahasiswa1.Nama="Niamilah Nabil Syahputra";
         * mahasiswa1.Nim="234110601087";
         * mahasiswa1.Jurusan="Informatika";
         * 
         * System.out.println(mahasiswa1.Nama);
         * System.out.println(mahasiswa1.Nim);
         * System.out.println(mahasiswa1.Jurusan);
         * 
         * Mahasiswa mahasiswa2=new Mahasiswa();
         * mahasiswa2.Nama="Roby";
         * mahasiswa2.Nim="234110601088";
         * mahasiswa2.Jurusan="Arsitektur";
         * 
         * System.out.println(mahasiswa2.Nama);
         * System.out.println(mahasiswa2.Nim);
         * System.out.println(mahasiswa2.Jurusan);
         */
    }
}
