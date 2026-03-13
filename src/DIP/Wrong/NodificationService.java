package DIP.Wrong;

public class NodificationService {
    EmailService e;
    MessageService m;
    NodificationService(EmailService e,MessageService m){
        this.e=e;
        this.m=m;
        e.sendEmail("Helloe");
    }
}
class EmailService{
    public void sendEmail(String message){
        System.out.println("EmailMessage is send by "+message);
    }
}
class MessageService {
    public void sendMessage(String message){
        System.out.println("Phone is ready to Send normal"+message);
    }
}