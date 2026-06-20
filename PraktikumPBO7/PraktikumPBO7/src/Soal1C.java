public class Soal1C {
    public static void main(String[] args) {
        String X = "1234";
        String Y = "5678";

        // konkatenasi string
        String S = X + Y;

        // penjumlahan angka
        int Z = Integer.parseInt(X) + Integer.parseInt(Y);

        System.out.println("X = " + X);
        System.out.println("Y = " + Y);
        System.out.println("S = " + S);
        System.out.println("Z = " + Z);
    }
}