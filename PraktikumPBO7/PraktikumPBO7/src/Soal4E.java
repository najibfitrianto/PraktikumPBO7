class Printer {
    <T extends Number> void tampil(T data) {
        System.out.println("Nilai: " + data);
    }
}

public class Soal4E {
    public static void main(String[] args) {
        Printer p = new Printer();

        p.tampil(100);
        p.tampil(12.5);
    }
}
