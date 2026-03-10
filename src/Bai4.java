import java.util.*;
import java.util.stream.Collectors;

public class Bai4 {

    public record User(String username, String email) {}

    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alice", "a@gmail.com"),
                new User("bob", "b@gmail.com"),
                new User("alice", "a2@gmail.com"),
                new User("charlie", "c@gmail.com")
        );

        List<User> result = new ArrayList<>(
                users.stream()
                        .collect(Collectors.toMap(
                                User::username,
                                user -> user,
                                (u1, u2) -> u1
                        ))
                        .values()
        );

        System.out.println("Danh sách user sau khi loại bỏ trùng:");

        result.forEach(user ->
                System.out.println("Username: " + user.username()
                        + " | Email: " + user.email())
        );
    }
}