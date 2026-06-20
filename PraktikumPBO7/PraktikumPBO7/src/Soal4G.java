class Data<T> {
    private T data;

    Data(T data) {
        this.data = data;
    }

    T getData() {
        return data;
    }
}

public class Soal4G {
    public static void main(String[] args) {
        Data<String> d1 = new Data<>("Hello");
        Data<Integer> d2 = new Data<>(100);

        System.out.println("Data 1: " + d1.getData());
        System.out.println("Data 2: " + d2.getData());
    }
}
