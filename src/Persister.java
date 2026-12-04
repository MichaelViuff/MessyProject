import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Persister
{
    public static void save(ArrayList<User> users)
    {
        try
        {
            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("users.txt"));

            for (int index = 0; index < users.size(); index++)
            {
                writer.write(users.get(index).getName());
                writer.write(" ");
                writer.write(
                        String.valueOf(
                                users.get(index).getId()));
                writer.newLine();
            }

            writer.close();
        }
        catch (IOException e)
        {
            System.out.println("Fejl ved skrivning til fil");
        }
    }
}