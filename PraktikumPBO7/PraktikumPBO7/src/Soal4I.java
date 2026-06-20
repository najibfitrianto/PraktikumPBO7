class Operasi {
    <T> void tampilArray(T[] data) {
        for (T item : data) {
            System.out.println(item);
        }
    }
}

public class Soal4I {
    public static void main(String[] args) {
        Operasi op = new Operasi();

        Integer[] angka = {1, 2, 3};
        String[] teks = {"A", "B", "C"};

        op.tampilArray(angka);
        op.tampilArray(teks);
    }
}
