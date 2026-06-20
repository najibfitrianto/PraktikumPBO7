public class Soal1A {
    public static void main(String[] args) {
        int angka = 65;

        // konversi int ke char
        char huruf = (char) angka;

        // konversi int ke double
        double real = (double) angka;

        // konversi String ke int
        String teksAngka = "123";
        int nilaiInt = Integer.parseInt(teksAngka);

        // konversi String ke double
        double nilaiDouble = Double.parseDouble(teksAngka);

        // konversi angka ke String
        String hasilString = Integer.toString(angka);

        // output
        System.out.println("Integer : " + angka);
        System.out.println("Char    : " + huruf);
        System.out.println("Double  : " + real);
        System.out.println("String ke Integer : " + nilaiInt);
        System.out.println("String ke Double  : " + nilaiDouble);
        System.out.println("Integer ke String : " + hasilString);
    }
}