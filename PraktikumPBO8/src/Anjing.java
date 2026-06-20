public class Anjing extends Anabul {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " : Guk Guk");
    }

    @Override
    public void gerak() {
        System.out.println(nama + " berlari");
    }
}