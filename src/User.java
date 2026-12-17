public class User
{
    private static final int MAX_NAME_LENGTH = 100;

    private int id;
    private String name;
    private String address;

    public User(int id, String name)
    {
        if (id < 1)
        {
            throw new IllegalArgumentException(
                "ID must be above 0"
            );
        }
        this.id = id;
        setName(name);
    }

    public void setName(String name)
    {
        if (name == null || name.isBlank() || name.length() > MAX_NAME_LENGTH)
        {
            throw new IllegalArgumentException(
                "Name must be between 1 and " + MAX_NAME_LENGTH + " characters");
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
        if (o instanceof User other)
        {
            return other.name.equals(name);
        }
        return false;
    }
}
