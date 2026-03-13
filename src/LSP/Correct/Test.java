package LSP.Correct;

public class Test {
    public static void makeBirdFly(Bird b){
        b.fly();
    }
    public static void main(String [] args){
        Bird pen=new Penguene();
        Bird spa=new Sparrow();
        makeBirdFly(pen);
        makeBirdFly(spa);

    }
}
