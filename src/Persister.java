import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Persister
{
    public static void s(ArrayList<User> users)
    {
        try
        {
            BufferedWriter bw =
                    new BufferedWriter(
                            new FileWriter("users.txt"));

            for (int x = 0; x < users.size(); x++)
            {
                bw.write(users.get(x).getn());
                bw.write(" ");
                bw.write(String.valueOf(users.get(x).geti()));
                bw.newLine();
            }

            bw.close();
        }
        catch (IOException e)
        {
            System.out.println("Fejl ved skrivning til fil");
        }
    }
}