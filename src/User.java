public class User
{
    public int c_id;
    public String c_nam;
    public String address;

    public User(String n, int i){
        c_id = i;
        if(n.length() > 100) // Testing length
        {
            return; //If string is invalid, we dont try to store it
        }
        c_nam = n;
    }

    public void setC_nam(String n)
    {
        c_nam = n;
    }

    public void setA(String a)
    {
        a = a;
    }

    public int get(){ return c_id; }

    public String geta(){ return "STREET NAME"; }

    @Override
    public boolean equals(Object o){
        if(o instanceof User u){
            return u.c_nam == c_nam;
        }
        return false;
    }
}
