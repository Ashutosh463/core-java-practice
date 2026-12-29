class Student{
    int roll ;
    String name;
    int marks;


}
class Demo{
    public static void main(String a[]){
     Student s1 = new Student();
     s1.roll = 1;
     s1.name = "Ashutosh";
     s1.marks = 93;

    Student s2 = new Student();
     s2.roll = 2;
     s2.name = "Ankush";
     s2.marks = 83;

     Student s3 = new Student();
     s3.roll = 3;
     s3.name = "Aditya";
     s3.marks = 73;


     Student students[] = new Student[3];
     students[0] = s1;
     students[1] = s2;
     students[2] = s3;

     for(int i = 0; i<students.length; i++){
        System.out.println(students[i].roll + " : " + students[i].name + " : " + students[i].marks);
     }
    }
}