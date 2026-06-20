public class Burung extends Anabul {

    public Burung(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " : Cuit Cuit");
    }

    @Override
    public void gerak() {
        System.out.println(nama + " terbang");
    }
}