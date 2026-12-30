class Human{
    private int age ;
    private String name;
     
    public int getAge(){
        return age;
    }

    public String getName(){
        return name;
    }

    public void setAge(int a){
        age = a;
    }

    public void setName(String n){
        name = n;
    }
    
}
class Demo1{
    public static void main(String a[]){
    Human obj = new Human();
    obj.setName("Ashutosh");
    obj.setAge(20);

    System.out.println(obj.getName() + " : "+ obj.getAge());
    }
}