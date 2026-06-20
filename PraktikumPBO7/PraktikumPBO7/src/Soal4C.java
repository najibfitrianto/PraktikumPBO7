class Printer {
    <T> void tampil(T data) {
        System.out.println("Data: " + data);
    }
}

public class Soal4C {
    public static void main(String[] args) {
        Printer p = new Printer();

        p.tampil("Hello");
        p.tampil(100);
        p.tampil(12.5);
    }
}