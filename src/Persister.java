import java.io.*;
import java.util.*;

public class Persister
{
    private static final String FILE_NAME = "users.txt";

    public static void save(ArrayList<User> users) throws IOException
    {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME)))
        {
            for (User user : users)
            {
                writer.write(user.getName() + ";" + user.getId());
                writer.newLine();
            }
        }
    }
}
