class Data<T> {
    T data;

    Data(T data) {
        this.data = data;
    }

    void tampil() {
        System.out.println("Data: " + data);
    }
}

public class Soal4H {
    public static void main(String[] args) {
        Data<Double> d = new Data<>(12.5);
        d.tampil();
    }
}