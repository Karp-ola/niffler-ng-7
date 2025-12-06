package guru.qa.niffler.model;

public record StaticUser(
        String username,
        String password,
        boolean empty
) {
}