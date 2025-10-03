public class UserSystem {
    public static void main(String[] args) {
        UserManager manager = new UserManager();

        User user1 = new User("Серкебаев Мадияр", "madiyar@zhenis.com", "user");
        User admin1 = new User("Айтбаев Женис", "zhenis@zhenis.com", "admin");

        manager.addUser(user1);
        manager.addUser(admin1);

        System.out.println("текущие пользователи:");
        for (User user : manager.getUsers()) {
            System.out.println(user);
        }
        System.out.println("========================");

        manager.updateUser("madiyar@zhenis.com", "Серкебаев Мадияр", "admin");

        System.out.println("после обновления:");
        for (User user : manager.getUsers()) {
            System.out.println(user);
        }
        System.out.println("========================");

        manager.removeUser("madiyar@zhenis.com");

        System.out.println("после удаления:");
        for (User user : manager.getUsers()) {
            System.out.println(user);
        }
        System.out.println("========================");
    }
}