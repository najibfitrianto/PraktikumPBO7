class Anabul {
    void suara() {
        System.out.println("Anabul bersuara");
    }
}

class Kucing extends Anabul {
    void suara() {
        System.out.println("Meong");
    }
}

class Anjing extends Anabul {
    void suara() {
        System.out.println("Guk guk");
    }
}

class Burung extends Anabul {
    void suara() {
        System.out.println("Cuit cuit");
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Anabul a1 = new Kucing();
        Anabul a2 = new Anjing();
        Anabul a3 = new Burung();

        a1.suara();
        a2.suara();
        a3.suara();
    }
}
