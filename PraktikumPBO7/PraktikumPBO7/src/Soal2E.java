class Mahasiswa2E {
    String nim;
    String nama;
    String programStudi;

    // constructor tanpa parameter
    Mahasiswa2E() {
        nim = "-999";
        nama = "n/a";
        programStudi = "n/a";
    }

    // constructor dengan parameter
    Mahasiswa2E(String nim, String nama, String programStudi) {
        this.nim = nim;
        this.nama = nama;
        this.programStudi = programStudi;
    }
}

public class Soal2E {
    public static void main(String[] args) {
        Mahasiswa2E m1 = new Mahasiswa2E();
        Mahasiswa2E m2 = new Mahasiswa2E("101", "Ali", "Informatika");

        System.out.println("Objek m1:");
        System.out.println("NIM          : " + m1.nim);
        System.out.println("Nama         : " + m1.nama);
        System.out.println("Program Studi: " + m1.programStudi);

        System.out.println();

        System.out.println("Objek m2:");
        System.out.println("NIM          : " + m2.nim);
        System.out.println("Nama         : " + m2.nama);
        System.out.println("Program Studi: " + m2.programStudi);
    }
}