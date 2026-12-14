public class OverloadingExample {
    public void showMsg()
    {
        System.err.println("Example of overloading");
    }
    public void showMsg(int id)
    {
        System.err.println("Message Id"+"\t"+id);
    }
    public void showMsg(int id,String msg)
    {
        System.out.println("Message Id"+"\t"+id+"\n"+"Message"+"\t"+msg);
    }
    public static void main(String[] args) {
        OverloadingExample obj = new OverloadingExample();
        obj.showMsg();
        obj.showMsg(1);
        obj.showMsg(1, "Overloading Example");
    }
}