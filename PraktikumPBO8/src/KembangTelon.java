public class KembangTelon extends Kucing {

    public KembangTelon(String nama, double bobot) {
        super(nama, bobot);
    }

    @Override
    public void bersuara() {
        System.out.println(nama + " : Meong Kembang Telon");
    }
}