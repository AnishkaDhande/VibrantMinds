public class ShiftFirstDigittoLast2  {
    static int reverse(int a){
        int rev=0;
        while(a!=0){
            int rem=a%10;
            rev=rev*10+rem;
            a=a/10;
        }
        return rev;
    } 
    public static void main(String[] args) {
        int a=7456;
        int temp=a;
        int rev=0;
        while(a>9){
            int rem=a%10;
            rev=rev*10+rem;
            a=a/10;
        }
        System.out.println(reverse(rev)*10+a);
          
    }
}

