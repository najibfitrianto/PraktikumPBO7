interface Cetak {
    void tampil();
}

class Angka extends Number implements Cetak {
    private int nilai;

    Angka(int nilai) {
        this.nilai = nilai;
    }

    public void tampil() {
        System.out.println("Nilai: " + nilai);
    }

    public int intValue() {
        return nilai;
    }

    public long longValue() {
        return nilai;
    }

    public float floatValue() {
        return nilai;
    }

    public double doubleValue() {
        return nilai;
    }
}

class Data<T extends Number & Cetak> {
    T data;

    Data(T data) {
        this.data = data;
    }

    void tampilData() {
        data.tampil();
    }
}

public class Soal4F {
    public static void main(String[] args) {
        Angka a = new Angka(100);
        Data<Angka> d = new Data<>(a);

        d.tampilData();
    }
}