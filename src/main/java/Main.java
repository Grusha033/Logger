import model.Action;
import repository.implementation.ActionRepositoryImpl;
import repository.interfaces.ActionRepository;
import service.ActionService;
import service.OutputService;

import java.util.List;

public class Main
{
    public static void main(String[] args)
    {
        ActionRepository repo = new ActionRepositoryImpl("actions.txt");
        ActionService service = new ActionService(repo);
        OutputService output = new OutputService();
        InputReader reader = new InputReader();

        String desc = reader.readLine("Enter action description: ");

        try
        {
            service.addAction(desc);
            List<Action> all = service.getAllActions();
            output.printStatistics(all);
        } catch (Exception e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
