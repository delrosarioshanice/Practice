public class student{
    String name ;
    int age;
    String course;

    public student(String name, int age, String course){
        this.name = name;
        this.age = age;
        this.course = course;
    }
    public void displayinfo(){
        System.out.println("Student Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Course : " + course );

    }
    public static void main(String[] args){
        student student1 = new student ("Shan",20,"BSIT");
    
    student1.displayinfo();
    }
}