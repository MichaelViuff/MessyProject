import java.util.ArrayList;

public class UserList
{
    private ArrayList<User> users = new ArrayList<>();

    public void add(User user)
    {
        if (user != null)
        {
            users.add(user);
        }
    }

    public ArrayList<User> getUsers()
    {
        return new ArrayList<>(users);
    }

    @Override
    public String toString()
    {
        return users.toString();
    }
}