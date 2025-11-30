package guru.qa.niffler.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class RegisterPage {

    private final SelenideElement usernameInput = $("#username");
    private final SelenideElement passwordInput = $("#password");
    private final SelenideElement submitPasswordInput = $("#passwordSubmit");
    private final SelenideElement signUpButton = $(".form__submit");
    private final SelenideElement successRegisterMessage = $x("//p[contains(text(), 'Congratulations!')]");

    public void registerNewUser(String username, String password) {
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        submitPasswordInput.setValue(password);
        signUpButton.click();
        successRegisterMessage.shouldBe(Condition.visible);
    }

}

