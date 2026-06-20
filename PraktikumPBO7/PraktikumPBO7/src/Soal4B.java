class Pair<T, U> {
    T data1;
    U data2;

    Pair(T data1, U data2) {
        this.data1 = data1;
        this.data2 = data2;
    }

    void tampilData() {
        System.out.println("Data 1: " + data1);
        System.out.println("Data 2: " + data2);
    }
}

public class Soal4B {
    public static void main(String[] args) {
        Pair<String, Integer> p1 = new Pair<>("Ali", 100);

        p1.tampilData();
    }
}