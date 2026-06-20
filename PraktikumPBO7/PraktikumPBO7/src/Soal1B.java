public class Soal1B {
    public static void main(String[] args) {
        int angkaAwal = 65;

        // int ke double
        double angkaReal = (double) angkaAwal;

        // double ke int
        int angkaKembali = (int) angkaReal;

        System.out.println("Integer awal   : " + angkaAwal);
        System.out.println("Menjadi double : " + angkaReal);
        System.out.println("Kembali ke int : " + angkaKembali);
    }
}