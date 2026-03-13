package ISP.Wrong;

public interface Worker {
    public void code();
    public void manage();
    public void work();
}
class Manager {
    public void code(){
        System.out.println("Dummy implementation of the code");
    }
    public void manage(){
        System.out.println("Manager manages the people ");
    }
    public void work(){
        System.out.println("Manager is working");
    }
}
class Coder implements Worker{
    public void manage(){
        System.out.println("Dummy implementetaion it is not my work");
    }
    public void code(){
        System.out.println("Coder is codeing peacefully");
    }
    public void work(){
        System.out.println("Coder is working ver harn in job");
    }
}

