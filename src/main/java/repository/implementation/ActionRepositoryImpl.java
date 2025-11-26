package repository.implementation;

import model.Action;
import repository.interfaces.ActionRepository;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ActionRepositoryImpl implements ActionRepository
{
    private final String fileName;

    public ActionRepositoryImpl(String fileName)
    {
        this.fileName = fileName;
        File file = new File(fileName);
        try
        {
            if (!file.exists()) file.createNewFile();
        } catch (IOException e)
        {
            System.out.println("Error creating file");
        }

        System.out.println(file.getAbsolutePath());
    }

    @Override
    public void saveAction(Action action) throws IOException
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true)))
        {
            writer.write(action.toString());
            writer.newLine();
        }
    }

    @Override
    public List<Action> getAllActions() throws IOException
    {
        List<Action> result = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName)))
        {
            String line;

            while ((line = reader.readLine()) != null)
            {
                try
                {
                    result.add(Action.parse(line));
                } catch (Exception e)
                {
                    System.out.println("Skipping invalid line: " + line);
                }
            }
        }

        return result;
    }
}

