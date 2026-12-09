public class Recursion{
    static int fact(int n)  //static ko bina object banaye acces kr skte hai
    {
        if(n==0) // base condition
            return 1;
        return n*fact(n-1);
    }

    public static void main(String[] args) {
        System.out.println(fact(2));
    }
}