public class MData {
    public static void main(String[] args) {

        Data<Anabul> data =
                new Data<>();

        data.setIsi(
                0,
                new Anjing("Bruno"));

        data.setIsi(
                1,
                new Anggora("Milo", 3.5));

        data.setIsi(
                2,
                new KembangTelon("Oyen", 4.2));

        System.out.println(
                "Jumlah Data : "
                        + data.getSize());

        for (int i = 0;
             i < data.getSize();
             i++) {

            Anabul a =
                    data.getIsi(i);

            System.out.println(
                    a.getNama());

            a.bersuara();
            a.gerak();

            System.out.println();
        }
    }
}