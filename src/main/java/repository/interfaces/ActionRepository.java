package repository.interfaces;

import model.Action;

import java.io.IOException;
import java.util.List;

public interface ActionRepository
{
    void saveAction(Action action) throws IOException;

    List<Action> getAllActions() throws IOException;
}
