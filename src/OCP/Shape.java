package OCP;

public class Shape {
    //Method to draw diffferent shape
    public void draw(int val){
        if(val==1){
            System.out.println("Drawing a circle");
        }
        else if(val==2){
            System.out.println("Drawing the trinagle");
        }
    }
    public static void main(String [] args){
        Shape s=new Shape();
        s.draw(1);
        s.draw(2);
    }
}
