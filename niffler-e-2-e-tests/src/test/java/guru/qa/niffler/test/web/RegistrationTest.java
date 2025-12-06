package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.config.Config;
import guru.qa.niffler.jupiter.extension.BrowserExtension;
import guru.qa.niffler.page.LoginPage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Random;
import java.util.stream.Collectors;

@ExtendWith(BrowserExtension.class)
public class RegistrationTest {

    private static final Config CONF = Config.getInstance();

    private LoginPage loginPage;

    String username = "ola";
    String password = "1234";

    Random random = new Random();
    String randomString = random.ints(8, 'a', 'z' + 1)
            .mapToObj(i -> String.valueOf((char) i))
            .collect(Collectors.joining());

    @BeforeEach
    public void openBrowser() {
        loginPage = Selenide.open(CONF.frontUrl(),LoginPage.class);
    }

    @Test
    public void mainPageShouldBeDisplayedAfterSuccessLogin() {
        loginPage
                .login(username, password)
                .checkSpendingTitleText();
    }

    @Test
    public void shouldRegisterNewUser() {
        loginPage
                .clickCreateNewAccount()
                        .registerNewUser(randomString, randomString);
    }

    @Test
    public void shouldNotRegisterNewUserWithExistingUsername() {
        loginPage.clickCreateNewAccount()
                .registerNewUser(randomString, randomString);
                // проверка
    }
}
