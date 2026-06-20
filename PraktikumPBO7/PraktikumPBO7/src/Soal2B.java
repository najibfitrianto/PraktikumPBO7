class Mahasiswa {
    String nim;
    String nama;
    String programStudi;

    // tanpa parameter
    void setProgramStudi() {
        this.programStudi = "Kosong";
    }

    // dengan parameter String
    void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    // dengan parameter objek Mahasiswa
    void setProgramStudi(Mahasiswa m) {
        this.programStudi = m.programStudi;
    }

    void tampilData() {
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Program Studi: " + programStudi);
        System.out.println();
    }
}

public class Soal2B {
    public static void main(String[] args) {

        Mahasiswa m1 = new Mahasiswa();
        m1.nim = "101";
        m1.nama = "Ali";
        m1.setProgramStudi();

        Mahasiswa m2 = new Mahasiswa();
        m2.nim = "102";
        m2.nama = "Budi";
        m2.setProgramStudi("Informatika");

        Mahasiswa m3 = new Mahasiswa();
        m3.nim = "103";
        m3.nama = "Citra";
        m3.setProgramStudi(m2);

        m1.tampilData();
        m2.tampilData();
        m3.tampilData();
    }
}