public class Student {
    int rollNo;
    String name;
    int age;
    String course;

    //parameterized constructor
    Student(int rollNo, String name, int age, String course) throws AgeNotWithinRangeException, NameNotValidException{
        //Age validation
        if (age < 15 || age > 21){
            throw new AgeNotWithinRangeException("Age must be between 15 and 21");
        }
        //Name validation
        if(!name.matches("[a-zA-Z]+"))
        {
            throw new NameNotValidException("Name should contain only alphabets");
        }

        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    void display(){
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
    
}
