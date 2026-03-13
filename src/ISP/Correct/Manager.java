package ISP.Correct;

public interface Manager {
    public void manage();
    public void work();
}
interface Coder{
    public void code();
    public void work();
}
class ManagerImp implements Manager{
    public void manage(){
        System.out.println("manager is managing");
    }
    public void work(){
        System.out.println("Manager is working for managing coder");
    }
}
class CoderImp implements Coder{
    public void work(){
        System.out.println("Coder is workig on code");
    }
    public void code(){
        System.out.println("Coder is codeing");
    }
}
