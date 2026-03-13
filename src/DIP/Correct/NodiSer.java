package DIP.Correct;

public class NodiSer {
    TextService t;
    NodiSer(TextService t){
        this.t=t;
        t.message("hello dear");
    }

}
interface TextService{
    public void message(String message);
}

class EmailService implements TextService{
    public void message(String message){
        System.out.println("EmailMessage is send by "+message);
    }
}
class MessageService implements TextService{
    public void message(String message){
        System.out.println("Phone is ready to Send normal"+message);
    }
}