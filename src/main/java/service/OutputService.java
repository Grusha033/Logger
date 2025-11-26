package service;

import model.Action;

import java.time.LocalDate;
import java.util.List;

public class OutputService
{
    public void printStatistics(List<Action> actions)
    {

        long total = actions.size();

        long today = actions.stream()
                .filter(a -> a.getTimestamp().toLocalDate().equals(LocalDate.now()))
                .count();

        Action first = actions.isEmpty() ? null : actions.get(0);

        display("===> Statistics <===");
        display("Total actions: " + total);
        display("Actions today: " + today);
        if (first != null) display("First action: " + first);
    }

    public void display(String msg)
    {
        System.out.println(msg);
    }

}
