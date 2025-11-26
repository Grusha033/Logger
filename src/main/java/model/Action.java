package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Action
{
    private final LocalDateTime timestamp;
    private final String description;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-ddHH:mm");

    public Action(LocalDateTime timestamp, String description)
    {
        this.timestamp = timestamp;
        this.description = description;
    }

    public LocalDateTime getTimestamp()
    {
        return timestamp;
    }

    public String getDescription()
    {
        return description;
    }

    @Override
    public String toString()
    {
        return timestamp.format(FORMATTER) + "—" + description;
    }

    public static Action parse(String line) throws Exception
    {
        String[] parts = line.split("—", 2);
        if (parts.length < 2) throw new Exception("Invalid format");
        LocalDateTime dt = LocalDateTime.parse(parts[0], FORMATTER);
        return new Action(dt, parts[1]);
    }
}
