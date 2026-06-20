public class Soal1D {
    public static void main(String[] args) {
        String P = "12.34";
        String Q = "56.78";

        // konkatenasi string
        String R = P + Q;

        // penjumlahan angka
        double D = Double.parseDouble(P) + Double.parseDouble(Q);

        System.out.println("P = " + P);
        System.out.println("Q = " + Q);
        System.out.println("R = " + R);
        System.out.println("D = " + D);
    }
}