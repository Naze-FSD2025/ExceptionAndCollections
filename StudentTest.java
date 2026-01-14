public class StudentTest {
    public static void main(String[] args) {
        try{
            Student s1 = new Student (101, "Avatar", 18, "Computer Science");
            s1.display();
           
        }

        catch(AgeNotWithinRangeException | NameNotValidException e)

        {
            System.out.println("Exception occurred:" + e.getMessage());
        }
    }
    
}
