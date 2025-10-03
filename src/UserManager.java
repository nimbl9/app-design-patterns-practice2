import java.util.ArrayList;
import java.util.List;

class UserManager {
    private List<User> users;

    public UserManager() {
        this.users = new ArrayList<>();
    }

    public void addUser(User user) {
        users.add(user);
        System.out.println("пользователь добавлен: " + user.getName());
        System.out.println("========================");
    }

    public void removeUser(String email) {
        boolean removed = users.removeIf(user -> user.getEmail().equals(email));
        if (removed) {
            System.out.println("пользователь с почтой " + email + " удален");
        } else {
            System.out.println("пользователь с почтой " + email + " не найден");
        }
        System.out.println("========================");
    }

    public void updateUser(String email, String newName, String newRole) {
        for (User user : users) {
            if (user.getEmail().equals(email)) {
                user.setName(newName);
                user.setRole(newRole);
                System.out.println("данные пользователя обновлены: " + user.getName());
                System.out.println("========================");
                return;
            }
        }
        System.out.println("пользователь с почтой " + email + " не найден");
        System.out.println("========================");
    }

    public List<User> getUsers() {
        System.out.println("список пользователей:");
        for (User user : users) {
            System.out.println(user);
        }
        System.out.println("========================");
        return users;
    }
}