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
