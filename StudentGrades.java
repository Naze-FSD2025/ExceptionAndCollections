import java.util.HashMap;
public class StudentGrades {
    HashMap<String, Integer> studentMap =new HashMap<>();

    //Add a new student
    public void addStudent (String name, int grade){
        studentMap.put(name, grade);
        System.out.println("Student added: " + name);
    }

    //Remove a student 
    public void removeStudent(String name){
        if (studentMap.containsKey(name)){
            studentMap.remove(name);
            System.out.println("Student removed: " + name);
            }
            else{
                System.out.println("Student not found");
            }
    }

    //Display a students grade by name
    public void displayGrade(String name){
        if(studentMap.containsKey(name)){
            System.out.println(name + " 's grade: " + studentMap.get(name));
        } else{
            System.out.println("Student not found");
        }
    }

    public static void main(String[] args) {
        StudentGrades obj = new StudentGrades();

        obj.addStudent("Asha", 85);
        obj.addStudent("Ravi", 78);
        obj.addStudent("Meena", 92);

        obj.displayGrade("Ravi");
        obj.removeStudent("Asha");
        obj.displayGrade("Asha");


    }
    
}
