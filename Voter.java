public class Voter {
    int voterId;
    String name;
    int age;
    Voter(int voterId, String name, int age) throws InvalidVoterAge{
        if (age<18){
            throw new InvalidVoterAge("Invalid age for voter");
        }

        this.voterId = voterId;
        this.name = name;
        this.age =age;
    }
}
