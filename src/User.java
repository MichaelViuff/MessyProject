public class User
{
    public int id;
    public String name;
    public String address;

    public User(String name, int id)
    {
        this.id = id;

        if (name == null || name.length() > 100)
        {
            return;
        }

        this.name = name;
    }

    public void setName(String name)
    {
        if (name == null || name.length() > 100)
        {
            return;
        }

        this.name = name;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    public int getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public String getAddress()
    {
        return address;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o instanceof User user)
        {
            return name != null &&
                    name.equals(user.name);
        }

        return false;
    }
}