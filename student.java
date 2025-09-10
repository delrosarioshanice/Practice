public class student{
    String name ;
    int age;
    String course;
    int id;

    public student(String name, int age, String course,int id){
        this.name = name;
        this.age = age;
        this.course = course;
        this.id = id;

    }
    public void displayinfo(){
        System.out.println("Student Name : " + name);
        System.out.println("Age : " + age);
        System.out.println("Course : " + course );
        System.out.println("Student ID " + id);

    }
    public static void main(String[] args){
        student student1 = new student ("Shan",20,"BSIT",12346);
    
    student1.displayinfo();
    }
}