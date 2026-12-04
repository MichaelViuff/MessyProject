import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Persister
{
    private static final String FILE_NAME = "users.txt";

    public static void save(ArrayList<User> users)
    {
        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(FILE_NAME)))
        {
            for (User user : users)
            {
                writer.write(user.getName());
                writer.write(" ");
                writer.write(String.valueOf(user.getId()));
                writer.newLine();
            }
        }
        catch (IOException e)
        {
            System.out.println(
                    "Kunne ikke gemme brugere: "
                            + e.getMessage());
        }
    }
}