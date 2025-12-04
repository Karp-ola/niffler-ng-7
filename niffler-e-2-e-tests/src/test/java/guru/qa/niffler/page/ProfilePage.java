package guru.qa.niffler.page;

import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class ProfilePage {

    private final SelenideElement profileTitle = $x("//h2[text()='Profile']");
    private final SelenideElement submitArchivationBtn = $x("//button[text()= 'Archive']");
    private final SelenideElement submitUnarchiveBtn = $x("//button[text()='Unarchive']");
    private final SelenideElement successArchiveMessage = $x("//div[contains(text(), 'is archived')]");
    private final SelenideElement showArchivedCategoriesRadioBtn = $x("//input[@type='checkbox']");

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

    public ProfilePage submitUnarchive() {
        submitUnarchiveBtn.click();
        return new ProfilePage();
    }

    private String getCategoryCssColorInList(String categoryName) {
        SelenideElement categoryElement = $x("//div[@role='button']/span[text()='" + categoryName + "']").shouldBe(visible);
        return categoryElement.getCssValue("color");

    }

    public ProfilePage checkCategoryInActiveCategoryList(String categoryName) {
        Assertions.assertEquals("rgba(255, 255, 255, 1)", getCategoryCssColorInList(categoryName));
        return new ProfilePage();
    }

    public ProfilePage checkCategoryInArchiveCategoryList(String categoryName) {
        Assertions.assertEquals("rgba(0, 0, 0, 0.87)", getCategoryCssColorInList(categoryName));
        return new ProfilePage();
    }

    public ProfilePage checkSuccessArchiveMessageShown() {
        successArchiveMessage.shouldBe(visible);
        return new ProfilePage();
    }

    public ProfilePage clickShowArchivedCategoriesRadioBtn() {
        showArchivedCategoriesRadioBtn.click();
        return new ProfilePage();
    }

    public ProfilePage unarchiveCategory(String category) {
        $x("//span[text()='" + category + "']/parent::div[@role='button']/following-sibling::span")
                .click();
        return new ProfilePage();
    }
}
