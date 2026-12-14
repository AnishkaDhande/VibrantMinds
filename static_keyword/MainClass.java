public class MainClass {
    public static void main(String[] args) {
       Demo d1=new Demo();
       Demo d2=new Demo();
       Demo.b=100;
       Demo.display(); 
       d1.b=200;
       d1.display();
       d2.display();;
    }
     }

