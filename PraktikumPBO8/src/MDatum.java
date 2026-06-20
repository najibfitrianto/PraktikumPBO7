public class MDatum {
    public static void main(String[] args) {

        Anggora a1 = new Anggora("Milo", 3.5);
        Datum<Anggora> d1 = new Datum<>();

        d1.setIsi(a1);

        System.out.println(d1.getIsi().getNama());
        d1.getIsi().bersuara();
        d1.getIsi().gerak();
    }
}