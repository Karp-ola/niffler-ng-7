package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.config.Config;
import guru.qa.niffler.jupiter.Category;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.page.LoginPage;
import org.junit.jupiter.api.Test;

public class ProfileTest {

    private static final Config CONF = Config.getInstance();

    @Category(
            username = "123456",
            archive = true
    )

    @Test
    void archiveCategoryTest(CategoryJson category)  {
        Selenide.open(CONF.frontUrl(), LoginPage.class)
                .login("123456", "123456")
                .checkSpendingTitleText()
                .goToProfilePage()
                .checkProfileTitleIsPresent()
                .archiveCategory(category.name())
                .submitArchivation()
                .checkSuccessRegistrationMessageShown();
    }

}
