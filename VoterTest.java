public class VoterTest {
    public static void main(String[] args) {
        
        try{
            Voter v = new Voter(101, "Naze", 16);

        } catch (InvalidVoterAge e){
            System.out.println(e.getMessage());
        }
    }
    
}
