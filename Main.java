import java.util.*;

class Mahasiswa {
    private String nim, nama, jurusan;

    public Mahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public void displayInfo() {
        System.out.println("NIM: " + nim + ", Nama: " + nama + ", Jurusan: " + jurusan);
    }
}

public class Main {
    private HashMap<String, Mahasiswa> dataMahasiswa;

    public Main() {
        dataMahasiswa = new HashMap<>();
    }

    public void addMahasiswa(String nim, String nama, String jurusan) {
        Mahasiswa mhs = new Mahasiswa(nim, nama, jurusan);
        dataMahasiswa.put(nim, mhs);
        System.out.println("Data Mahasiswa Berhasil Ditambahkan.\n");
    }

    public void getMahasiswa(String nim) {
        Mahasiswa mhs = dataMahasiswa.get(nim);
        if (mhs != null) {
            mhs.displayInfo();
            System.out.println("");
        } else {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.\n");
        } 
    }

    public void updateMahasiswa(String nim, String namaBaru, String jurusanBaru) {
        Mahasiswa mhs = dataMahasiswa.get(nim);
        if (mhs != null) {
            mhs.setNama(namaBaru);
            mhs.setJurusan(jurusanBaru);
            System.out.println("Data mahasiswa berhasil diupdate.\n");
        } else {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.\n");
        }
    }

    public void deleteMahasiswa(String nim) {
        Mahasiswa mhs = dataMahasiswa.remove(nim);
        if (mhs != null) {
            System.out.println("Data mahasiswa dengan NIM " + nim + " berhasil dihapus.\n");
        } else {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.\n");
        }
    }

    public void displayAllMahasiswa() {
        if (dataMahasiswa.isEmpty()) {
            System.out.println("Tidak ada data mahasiswa.");
        } else {
            System.out.println("Daftar Mahasiswa : ");
            for (Mahasiswa mhs : dataMahasiswa.values()) {
                mhs.displayInfo();
            }
        }
        System.out.println("");
    } 

    public static void main(String[] args) {
        Main app = new Main();
        Scanner input = new Scanner(System.in);

        String inpNim, inpNama, inpJurusan;
        while (true) {
            System.out.println("Menu : ");
            System.out.println("1. Tambahkan Mahasiswa");
            System.out.println("2. Tampilkan Mahasiswa Berdasarkan NIM");
            System.out.println("3. Update Mahasiswa");
            System.out.println("4. Hapus Mahasiswa");
            System.out.println("5. Tampilkan Semua Mahasiswa");
            System.out.println("6. Keluar");
            System.out.print("Pilih Menu : ");
            int pil = input.nextInt();
            input.nextLine();

            if (app.dataMahasiswa.isEmpty() && (pil == 2 || pil ==  3 || pil == 4)) {
                System.out.println("Belum ada data Mahasiswa.\n");
                continue;
            }

            switch (pil) {
                case 1:
                    System.out.print("Masukkan NIM : ");
                    inpNim = input.nextLine();
                    System.out.print("Masukkan Nama : ");
                    inpNama = input.nextLine();
                    System.out.print("Masukkan Jurusan : ");
                    inpJurusan = input.nextLine();

                    app.addMahasiswa(inpNim, inpNama, inpJurusan);
                    break;
                case 2:
                    System.out.print("Masukkan NIM : ");
                    inpNim = input.nextLine(); 

                    app.getMahasiswa(inpNim);
                    break;
                case 3:
                    System.out.print("Masukkan NIM : ");
                    inpNim = input.nextLine();
                    System.out.print("Masukkan Nama Baru : ");
                    inpNama = input.nextLine();
                    System.out.print("Masukkan Jurusan Baru : ");
                    inpJurusan = input.nextLine();

                    app.updateMahasiswa(inpNim, inpNama, inpJurusan);
                    break;
                case 4:
                    System.out.print("Masukkan NIM : ");
                    inpNim = input.nextLine();

                    app.deleteMahasiswa(inpNim);
                    break;
                case 5:
                    app.displayAllMahasiswa();
                    break;
                case 6:
                    System.out.println("Program ditutup..");
                    input.close();
                    return;
                default:
                    System.out.println("Invalid!!\n");
                    break;
            }
        }
    }
}
 