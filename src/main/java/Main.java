import entities.Trainee;
import util.EntityInputHandler;
import util.SqlGenerator;

public class Main {
    public static void main(String[] args) {
        Trainee trainee = EntityInputHandler.createEntity(Trainee.class);

        String insertQuery = SqlGenerator.generateInsert(trainee);

        System.out.println(insertQuery);
    }
}
