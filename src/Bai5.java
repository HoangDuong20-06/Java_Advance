import java.util.Comparator;
import java.util.List;

public class Bai5 {

    public record User(String username) {}

    public static void main(String[] args) {

        List<User> users = List.of(
                new User("alex"),
                new User("alexander"),
                new User("charlotte"),
                new User("ben"),
                new User("Benjamin")
        );

        users.stream()
                .sorted(Comparator.comparingInt(
                        (User u) -> u.username().length()).reversed())
                .limit(3)
                .forEach(user -> System.out.println(user.username()));
    }
}