public class StrongNumber {
    static int fact(int a){
        int fact=1;
       for(int i=1;i<=a;i++){
        fact=fact*i;
       }
        return fact;
    }//145
    static boolean isStrong(int a){
        int temp=a;
        boolean b=false;
        int sum=0;
        while(a!=0){
           int rem=a%10;
           sum=sum+fact(rem);
           a=a/10;
        }
        if(temp==sum)
            b=true;
        return b;
    }
    public static void main(String[] args) {
        int a=145;
      if(isStrong(a)){
        System.out.println("Strong Number");
      }else{
        System.out.println("Not Strong");
      }
    }
}

