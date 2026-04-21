import java.util.Scanner;
 
public class SuratDemo22 {
    public static void main(String[] args) {
        StackSurat22 stack = new StackSurat22(10);
        Scanner scan = new Scanner(System.in);
        int pilih;
        int counter = 1;
 
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Terima Surat Izin");
            System.out.println("2. Proses Surat Izin");
            System.out.println("3. Lihat Surat Izin Terakhir");
            System.out.println("4. Cari Surat");
            System.out.print("Pilih: ");
            pilih = scan.nextInt();
            scan.nextLine();
 
            switch (pilih) {
                case 1:
                    System.out.print("Nama Mahasiswa: ");
                    String nama = scan.nextLine();
                    System.out.print("Kelas: ");
                    String kelas = scan.nextLine();
                    System.out.print("Jenis Izin (S=Sakit / I=Izin): ");
                    char jenis = scan.nextLine().toUpperCase().charAt(0);
                    System.out.print("Durasi (hari): ");
                    int durasi = scan.nextInt();
                    scan.nextLine();
                    String idSurat = "SR" + String.format("%03d", counter++);
                    Surat22 surat = new Surat22(idSurat, nama, kelas, jenis, durasi);
                    stack.push(surat);
                    System.out.println("Surat " + idSurat + " dari " + nama + " berhasil diterima.");
                    break;
 
                case 2:
                    Surat22 diproses = stack.pop();
                    if (diproses != null) {
                        System.out.println("Memproses surat dari : " + diproses.namaMahasiswa);
                        System.out.println("Jenis Izin           : " + (diproses.jenisIzin == 'S' ? "Sakit" : "Izin"));
                        System.out.println("Durasi               : " + diproses.durasi + " hari");
                        System.out.println("Status               : Surat berhasil divalidasi.");
                    }
                    break;
 
                case 3:
                    Surat22 teratas = stack.peek();
                    if (teratas != null) {
                        System.out.println("Surat terakhir masuk : " + teratas.namaMahasiswa);
                        System.out.println("ID Surat             : " + teratas.idSurat);
                        System.out.println("Jenis Izin           : " + (teratas.jenisIzin == 'S' ? "Sakit" : "Izin"));
                        System.out.println("Durasi               : " + teratas.durasi + " hari");
                    }
                    break;
 
                case 4:
                    System.out.print("Masukkan nama mahasiswa yang dicari: ");
                    String cari = scan.nextLine();
                    stack.cariSurat(cari);
                    break;
 
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilih >= 1 && pilih <= 4);
 
        scan.close();
    }
}