public class Data<T> {
    private T[] ruang;
    private int banyak;

    @SuppressWarnings("unchecked")
    public Data() {
        ruang = (T[]) new Object[100];
        banyak = 0;
    }

    public void setIsi(int posisi, T objek) {
        ruang[posisi] = objek;

        if (posisi + 1 > banyak) {
            banyak = posisi + 1;
        }
    }

    public T getIsi(int posisi) {
        return ruang[posisi];
    }

    public int getSize() {
        return banyak;
    }
}