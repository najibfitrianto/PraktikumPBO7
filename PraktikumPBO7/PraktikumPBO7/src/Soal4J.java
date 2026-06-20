class Box<T> {
    T isi;

    void setIsi(T isi) {
        this.isi = isi;
    }

    T getIsi() {
        return isi;
    }
}

public class Soal4J {
    public static void main(String[] args) {
        Box<String> b = new Box<>();
        b.setIsi("Polimorfisme");

        System.out.println("Isi box: " + b.getIsi());
    }
}
