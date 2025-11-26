package service;

import model.Action;
import repository.interfaces.ActionRepository;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

public class ActionService
{
    private final ActionRepository repository;

    public ActionService(ActionRepository repository)
    {
        this.repository = repository;
    }

    public void addAction(String desc) throws IOException
    {
        Action action = new Action(LocalDateTime.now(), desc);
        repository.saveAction(action);
    }

    public List<Action> getAllActions() throws IOException
    {
        return repository.getAllActions();
    }
}

