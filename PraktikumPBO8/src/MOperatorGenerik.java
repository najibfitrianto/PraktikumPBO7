public class MOperatorGenerik {
    public static void main(String[] args) {

        Datum<Integer> a = new Datum<>(3);
        Datum<Integer> b = new Datum<>(6);

        System.out.println("Sebelum");
        System.out.println(a.getIsi());
        System.out.println(b.getIsi());

        OperatorGenerik.tukar(a, b);

        System.out.println("Sesudah");
        System.out.println(a.getIsi());
        System.out.println(b.getIsi());

        Datum<String> s1 = new Datum<>("Halo");
        Datum<String> s2 = new Datum<>("PBO");

        OperatorGenerik.tukar(s1, s2);

        System.out.println(s1.getIsi());
        System.out.println(s2.getIsi());

        Datum<Anabul> x =
                new Datum<>(new Anjing("Doggy"));
        Datum<Anabul> y =
                new Datum<>(new Kucing("Kitty", 4));

        OperatorGenerik.tukar(x, y);

        x.getIsi().bersuara();
        y.getIsi().bersuara();

        Anggora anggora =
                new Anggora("Snow", 4.5);

        KembangTelon kembang =
                new KembangTelon("Oyen", 5.0);

        System.out.println(
                OperatorGenerik.bobot2(
                        anggora,
                        kembang));
    }
}