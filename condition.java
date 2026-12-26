import java.util.Scanner;
class condition {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any value of n from 1 to 100");
        int n = sc.nextInt();
        
        if(n%2==0 && n<=5 && n>=2) {
            System.out.println("Not Weird");
        }
        else if (n%2==0 && n<=20 && n>=6) {
            System.out.println("Weird");
            
        }
        else if(n%2==0 && n>20) {
            System.out.println("Not Weird");
        }
        else if(n%2!=0) {
            System.out.println("Weird");
        }
        else {
            System.out.println("Wrong Input");
        }
    }
}                                                                                                                                             