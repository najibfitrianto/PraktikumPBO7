class Data<T> {
    T nilai;

    void setNilai(T nilai) {
        this.nilai = nilai;
    }

    T getNilai() {
        return nilai;
    }
}

public class Soal4A {
    public static void main(String[] args) {
        Data<String> dataString = new Data<>();
        dataString.setNilai("Hello");

        Data<Integer> dataInt = new Data<>();
        dataInt.setNilai(100);

        System.out.println("Data String : " + dataString.getNilai());
        System.out.println("Data Integer: " + dataInt.getNilai());
    }
}
