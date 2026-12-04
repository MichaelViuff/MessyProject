public class Main
{
    public static void main(String[] args)
    {
        User user1 = new User("Bob", 10);
        User user2 = new User("Alice", 20);
        User user3 = new User("Carl", 30);

        UserList userList = new UserList();

        userList.add(user1);
        userList.add(user2);
        userList.add(user3);

        System.out.println(userList.getUsers());

        Persister.save(userList.getUsers());
    }
}
