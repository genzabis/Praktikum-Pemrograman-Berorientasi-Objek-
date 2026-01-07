import java.util.ArrayList; // Mengimpor kelas ArrayList untuk menyimpan data mahasiswa, mata kuliah, dan dosen

// Kelas Abstrak Kampus
abstract class Kampus {
    // Metode abstrak untuk menambah mahasiswa
    public abstract void tambahMahasiswa(Mahasiswa mahasiswa);
    
    // Metode abstrak untuk menambah mata kuliah
    public abstract void tambahMataKuliah(MataKuliah mataKuliah);
    
    // Metode abstrak untuk menambah dosen
    public abstract void tambahDosen(Dosen dosen);
}

// Kelas Mahasiswa
class Mahasiswa {
    private String nama;  // Nama mahasiswa
    private String nim;   // Nomor Induk Mahasiswa (NIM)
    private String prodi; // Program studi mahasiswa
    private ArrayList<Double> nilaiList; // Daftar nilai yang dimiliki oleh mahasiswa
    
    private boolean statusAktif; // Status apakah mahasiswa aktif atau sudah lulus

    // Constructor untuk inisialisasi data mahasiswa
    public Mahasiswa(String nama, String nim, String prodi) {
        this.nama = nama;
        this.nim = nim;
        this.prodi = prodi;
        this.nilaiList = new ArrayList<>(); // Menginisialisasi daftar nilai mahasiswa
        this.statusAktif = true; // Status mahasiswa default aktif
    }

    // Getter untuk nama mahasiswa
    public String getNama() {
        return nama;
    }

    // Setter untuk nama mahasiswa
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter untuk NIM mahasiswa
    public String getNim() {
        return nim;
    }

    // Setter untuk NIM mahasiswa
    public void setNim(String nim) {
        this.nim = nim;
    }

    // Getter untuk program studi mahasiswa
    public String getProdi() {
        return prodi;
    }

    // Setter untuk program studi mahasiswa
    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    // Getter untuk status mahasiswa (aktif atau lulus)
    public boolean isStatusAktif() {
        return statusAktif;
    }

    // Setter untuk status mahasiswa
    public void setStatusAktif(boolean statusAktif) {
        this.statusAktif = statusAktif;
    }

    // Metode untuk menambahkan nilai mahasiswa
    public void tambahNilai(double nilai) {
        nilaiList.add(nilai); // Menambahkan nilai ke daftar nilai mahasiswa
    }

    // Metode untuk menghitung IPK mahasiswa
    public double hitungIPK() {
        double totalNilai = 0;
        for (double nilai : nilaiList) {
            totalNilai += nilai; // Menjumlahkan semua nilai
        }
        // Menghitung rata-rata dari nilai yang dimiliki (IPK)
        return nilaiList.isEmpty() ? 0 : totalNilai / nilaiList.size();
    }

    // Metode untuk menampilkan informasi mahasiswa (nama, NIM, program studi, status, dan IPK)
    public String informasi() {
        return "Nama: " + nama + ", NIM: " + nim + ", Program Studi: " + prodi +
               ", Status: " + (statusAktif ? "Aktif" : "Lulus") + ", IPK: " + hitungIPK();
    }
}

// Kelas MahasiswaPascasarjana yang mewarisi kelas Mahasiswa
class MahasiswaPascasarjana extends Mahasiswa {
    private String topikTesis; // Topik tesis mahasiswa pascasarjana

    // Constructor untuk inisialisasi data mahasiswa pascasarjana
    public MahasiswaPascasarjana(String nama, String nim, String prodi, String topikTesis) {
        super(nama, nim, prodi); // Memanggil constructor kelas Mahasiswa
        this.topikTesis = topikTesis; // Inisialisasi topik tesis
    }

    // Getter untuk topik tesis mahasiswa pascasarjana
    public String getTopikTesis() {
        return topikTesis;
    }

    // Setter untuk topik tesis mahasiswa pascasarjana
    public void setTopikTesis(String topikTesis) {
        this.topikTesis = topikTesis;
    }

    // Override metode informasi untuk menampilkan data tambahan (topik tesis) untuk mahasiswa pascasarjana
    @Override
    public String informasi() {
        return super.informasi() + ", Topik Tesis: " + topikTesis;
    }
}

// Kelas MataKuliah
class MataKuliah {
    private String kode;          // Kode mata kuliah
    private String nama;          // Nama mata kuliah
    private int sks;              // Jumlah SKS mata kuliah
    private Dosen dosenPengajar;  // Dosen pengajar mata kuliah

    // Constructor untuk inisialisasi data mata kuliah
    public MataKuliah(String kode, String nama, int sks, Dosen dosenPengajar) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.dosenPengajar = dosenPengajar; // Menetapkan dosen pengajar untuk mata kuliah
    }

    // Getter untuk kode mata kuliah
    public String getKode() {
        return kode;
    }

    // Setter untuk kode mata kuliah
    public void setKode(String kode) {
        this.kode = kode;
    }

    // Getter untuk nama mata kuliah
    public String getNama() {
        return nama;
    }

    // Setter untuk nama mata kuliah
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter untuk jumlah SKS mata kuliah
    public int getSks() {
        return sks;
    }

    // Setter untuk jumlah SKS mata kuliah
    public void setSks(int sks) {
        this.sks = sks;
    }

    // Getter untuk dosen pengajar
    public Dosen getDosenPengajar() {
        return dosenPengajar;
    }

    // Setter untuk dosen pengajar
    public void setDosenPengajar(Dosen dosenPengajar) {
        this.dosenPengajar = dosenPengajar;
    }

    // Metode untuk menampilkan informasi mata kuliah (kode, nama, SKS, dan dosen pengajar)
    public String informasi() {
        return "Kode: " + kode + ", Nama Mata Kuliah: " + nama + ", SKS: " + sks + 
               ", Dosen Pengajar: " + dosenPengajar.getNama();
    }
}

// Kelas Dosen
class Dosen {
    private String nama; // Nama dosen
    private String nip;  // NIP dosen

    // Constructor untuk inisialisasi data dosen
    public Dosen(String nama, String nip) {
        this.nama = nama;
        this.nip = nip; // Menetapkan NIP dosen
    }

    // Getter untuk nama dosen
    public String getNama() {
        return nama;
    }

    // Setter untuk nama dosen
    public void setNama(String nama) {
        this.nama = nama;
    }

    // Getter untuk NIP dosen
    public String getNip() {
        return nip;
    }

    // Setter untuk NIP dosen
    public void setNip(String nip) {
        this.nip = nip;
    }

    // Metode untuk menampilkan informasi dosen (nama dan NIP)
    public String informasi() {
        return "Nama Dosen: " + nama + ", NIP: " + nip;
    }
}

// Kelas KampusData yang mengimplementasikan Kampus
class KampusData extends Kampus {
    private String namaKampus;           // Nama kampus
    private ArrayList<Mahasiswa> mahasiswaList; // Daftar mahasiswa di kampus
    private ArrayList<MataKuliah> mataKuliahList; // Daftar mata kuliah yang tersedia di kampus
    private ArrayList<Dosen> dosenList;  // Daftar dosen yang mengajar di kampus

    // Constructor untuk inisialisasi kampus
    public KampusData(String namaKampus) {
        this.namaKampus = namaKampus;
        this.mahasiswaList = new ArrayList<>(); // Inisialisasi daftar mahasiswa
        this.mataKuliahList = new ArrayList<>(); // Inisialisasi daftar mata kuliah
        this.dosenList = new ArrayList<>(); // Inisialisasi daftar dosen
    }

    // Metode untuk menambahkan mahasiswa ke dalam kampus
    @Override
    public void tambahMahasiswa(Mahasiswa mahasiswa) {
        mahasiswaList.add(mahasiswa); // Menambahkan mahasiswa ke dalam daftar mahasiswa
    }

    // Metode untuk menambahkan mata kuliah ke dalam kampus
    @Override
    public void tambahMataKuliah(MataKuliah mataKuliah) {
        mataKuliahList.add(mataKuliah); // Menambahkan mata kuliah ke dalam daftar mata kuliah
    }

    // Metode untuk menambahkan dosen ke dalam kampus
    @Override
    public void tambahDosen(Dosen dosen) {
        dosenList.add(dosen); // Menambahkan dosen ke dalam daftar dosen
    }

    // Metode untuk menampilkan semua data mahasiswa
    public void tampilkanMahasiswa() {
        System.out.println("\nData Mahasiswa di " + namaKampus + ":");
        for (Mahasiswa mahasiswa : mahasiswaList) {
            System.out.println(mahasiswa.informasi()); // Menampilkan informasi setiap mahasiswa
        }
    }

    // Metode untuk menampilkan semua data mata kuliah
    public void tampilkanMataKuliah() {
        System.out.println("\nData Mata Kuliah di " + namaKampus + ":");
        for (MataKuliah mataKuliah : mataKuliahList) {
            System.out.println(mataKuliah.informasi()); // Menampilkan informasi setiap mata kuliah
        }
    }

    // Metode untuk menampilkan semua data dosen
    public void tampilkanDosen() {
        System.out.println("\nData Dosen di " + namaKampus + ":");
        for (Dosen dosen : dosenList) {
            System.out.println(dosen.informasi()); // Menampilkan informasi setiap dosen
        }
    }
}

// Kelas Utama yang menjalankan program
public class kampusmanajemen {
    public static void main(String[] args) {
        // Membuat objek kampus
        KampusData kampus1 = new KampusData("UIN Saizu Purwokerto");

        // Membuat dosen
        Dosen dosen1 = new Dosen("Dr. Warto", "A1100");
        Dosen dosen2 = new Dosen("Anas Azhimi Qalban M.Kom", "A1101");

        // Menambahkan dosen ke kampus
        kampus1.tambahDosen(dosen1);
        kampus1.tambahDosen(dosen2);

        // Membuat mahasiswa dan mahasiswa pascasarjana
        Mahasiswa mhs1 = new Mahasiswa("Andika", "23411060100", "Teknik Informatika");
        MahasiswaPascasarjana mhs2 = new MahasiswaPascasarjana("Niamilah N S", "234110601087", "Sistem Informasi", "Analisis Data");

        // Menambah nilai mahasiswa
        mhs1.tambahNilai(4.0);
        mhs1.tambahNilai(4.0);
        mhs2.tambahNilai(4.0);
        mhs2.tambahNilai(4.0);

        // Menambahkan mahasiswa ke kampus
        kampus1.tambahMahasiswa(mhs1);
        kampus1.tambahMahasiswa(mhs2);

        // Membuat mata kuliah
        MataKuliah mk1 = new MataKuliah("B2000", "Pemrograman Berorientasi Objek", 3, dosen1);
        MataKuliah mk2 = new MataKuliah("B2001", "Pemrograman Web", 4, dosen2);

        // Menambahkan mata kuliah ke kampus
        kampus1.tambahMataKuliah(mk1);
        kampus1.tambahMataKuliah(mk2);

        // Menampilkan informasi mahasiswa
        kampus1.tampilkanMahasiswa();

        // Menampilkan informasi mata kuliah
        kampus1.tampilkanMataKuliah();

        // Menampilkan informasi dosen
        kampus1.tampilkanDosen();
    }
}