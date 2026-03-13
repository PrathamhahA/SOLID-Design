package DIP.Wrong;

public class Main {
    public static void main(String [] args){
        EmailService e=new EmailService();
        MessageService m=new MessageService();
        NodificationService no=new NodificationService(e,m);

    }
}
