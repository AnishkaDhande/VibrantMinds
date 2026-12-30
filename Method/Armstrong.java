public class Armstrong {
    public static void main(String args[]){
        int a=153;
        int sum=0;
        int temp=a;
        int count =0;
        while(a!=0){
            a=a/10;
            count++;
        }
        a=temp;
        while(a!=0){
            int rem=a%10;
            sum=sum+(int)Math.pow(rem, count);
            a=a/10;
        }
        if(sum==temp){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not Armstrong");
        }
    }
}
