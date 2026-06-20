class Mahasiswa2C {
    String nim;
    String nama;
    String programStudi;

    // konstruktor tanpa parameter
    Mahasiswa2C() {
        nim = "-999";
        nama = "n/a";
        programStudi = "n/a";
    }

    void tampilData() {
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Program Studi: " + programStudi);
    }
}

public class Soal2C {
    public static void main(String[] args) {
        Mahasiswa2C m1 = new Mahasiswa2C();
        m1.tampilData();
    }
}
