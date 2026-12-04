public class User
{
    public int c_id;
    public String c_nam;
    public String address;

    public User(String n, int i)
    {
        c_id = i;

        if (n == null || n.length() > 100)
        {
            return;
        }

        c_nam = n;
    }

    public void setC_nam(String n)
    {
        if (n == null || n.length() > 100)
        {
            return;
        }

        c_nam = n;
    }

    public void setA(String address)
    {
        this.address = address;
    }

    public int geti()
    {
        return c_id;
    }

    public String getn()
    {
        return c_nam;
    }

    public String geta()
    {
        return address;
    }

    @Override
    public boolean equals(Object o)
    {
        if (o instanceof User u)
        {
            return c_nam != null &&
                    c_nam.equals(u.c_nam);
        }

        return false;
    }
}