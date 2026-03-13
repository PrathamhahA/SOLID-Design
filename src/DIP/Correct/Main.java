package DIP.Correct;

public class Main {
    public static void main(String [] args){
        EmailService e=new EmailService();
        NodiSer ne=new NodiSer(e);
    }
}
