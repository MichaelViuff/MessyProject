import java.util.ArrayList;

public class UserList
{
    public ArrayList<User> u = new ArrayList<User>();

    public void add(User u)
    {
        this.u.add(u);
        if(u == null)
        {
            return;
        }
    }

    public ArrayList<User> get(User bob)
    {
        return u;
    }

    public int size() {
        return 0;
    }

    public User get(int x) {
        return null;
    }
}
