package guru.qa.niffler.page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ProfilePage {

    private final SelenideElement profileTitle = $x("//h2[text()='Profile']");
    private final SelenideElement submitArchivationBtn = $x("//button[text()= 'Archive']");
    private final SelenideElement successRegistrationMessage = $x("//div[contains(text(), 'is archived')]");

    public ProfilePage archiveCategory(String categoryName) {
        $x("//span[text()='" + categoryName + "']/../..//button[@aria-label='Archive category']")
                .click();
        return new ProfilePage();
    }

    public ProfilePage checkProfileTitleIsPresent() {
        profileTitle.shouldBe(visible);
        return new ProfilePage();
    }

    public ProfilePage submitArchivation() {
        submitArchivationBtn.click();
        return new ProfilePage();
    }

    public void checkSuccessRegistrationMessageShown() {
        successRegistrationMessage.shouldBe(visible);
    }
}
