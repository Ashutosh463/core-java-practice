class demo{
    public static int method(int a, int b){
        return a+b;
    }

    public static int method(int a , int b, int c){
        return a+b+c;
    }
}
class OverloadFunction{
    public static void main(String a[]){
        demo obj = new demo();
        int ans = demo.method(2,3);
        System.out.println(ans);
    }
}