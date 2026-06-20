class Mahasiswa2D {
    String nim;
    String nama;
    String programStudi;

    Mahasiswa2D(String nim, String nama, String programStudi) {
        this.nim = nim;
        this.nama = nama;
        this.programStudi = programStudi;
    }
}

public class Soal2D {
    public static void main(String[] args) {
        Mahasiswa2D m1 = new Mahasiswa2D("101", "Ali", "Informatika");

        System.out.println("NIM          : " + m1.nim);
        System.out.println("Nama         : " + m1.nama);
        System.out.println("Program Studi: " + m1.programStudi);
    }
}