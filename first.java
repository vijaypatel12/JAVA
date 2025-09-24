import java.util.Scanner;
class add {
    public static void main(String[] args){
        int a,b,sum;
        Scanner sc=new Scanner(System.in);

        System.out.println("enter first  no.");

        a=sc.nextInt();

        System.out.println("enter second no.");
        b=sc.nextInt();

        sum=a+b;
        System.out.println("Addition is "+sum);
    }

}

