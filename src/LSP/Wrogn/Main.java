package LSP.Wrogn;

class Main {
    public static void makeBirdFly(Bir b) {
        b.fly();
    }

    public static void main(String[] args) {
        Bir pen = new Penguene();
        Bir spa = new Sparrow();
        makeBirdFly(pen);
        makeBirdFly(spa);
    }
}