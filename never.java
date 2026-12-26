import java.util.Scanner;
class never {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
       
        for(int i=0; i < a.length; i++) {
         a[i] = sc.nextInt();
        }
        for(int num : a) {
            System.out.print(num + " ");
        }
    }
}
