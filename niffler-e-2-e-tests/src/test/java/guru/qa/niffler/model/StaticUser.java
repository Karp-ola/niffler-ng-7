package guru.qa.niffler.model;

import java.util.List;

public record StaticUser(
        String username,
        String password,
        List<String> friend,
        List<String> income,
        List<String> outcome
) {
}