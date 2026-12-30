class Student{
    public String name;
    private int age;
    protected String college;
    int marks;
   void displaydetails(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(college);
        System.out.println(marks);
    }
    public static void main(String[] args){
        Student s1 = new Student();
        s1.name = "Tharun";
        s1.age = 20;
        s1.college = "SRM";
        s1.marks = 90;
        s1.displaydetails();


    }
    
    }
class teststudent{
        public static void main(String[] args){
            Student s2 = new Student();
            s2.name = "Tharun";
            s2.age = 20;
            s2.college = "SRM";
            s2.marks = 90;
            
        }

    }