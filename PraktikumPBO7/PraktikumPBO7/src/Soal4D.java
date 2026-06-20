class Kalkulator<T extends Number> {
    T angka;

    Kalkulator(T angka) {
        this.angka = angka;
    }

    void tampil() {
        System.out.println("Nilai: " + angka);
    }
}

public class Soal4D {
    public static void main(String[] args) {
        Kalkulator<Integer> k1 = new Kalkulator<>(100);
        Kalkulator<Double> k2 = new Kalkulator<>(12.5);

        k1.tampil();
        k2.tampil();
    }
}