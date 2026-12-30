public class NthPalindrom {
    static boolean ispalindrom(int a){
        return a==reverse(a);
    }
    static int reverse(int a){
        int rev=0;
        while(a!=0){
            int rem=a%10;
            rev=rev*10+rem;
            a=a/10;
        }
        return  rev;
    }
    static int NthPalindrom(int last){
        int count =0;
        int a=0;
        while(true){
           if(ispalindrom(a))
            count++;
          if(count==last)
            break;
           a++;
        }
        return a;
    }
    public static void main(String[] args) {
        System.out.println(NthPalindrom(82));
    }
}
