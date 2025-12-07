package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.config.Config;
import guru.qa.niffler.jupiter.annotation.Category;
import guru.qa.niffler.jupiter.extension.BrowserExtension;
import guru.qa.niffler.jupiter.extension.UsersQueueExtension;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.page.LoginPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith({BrowserExtension.class, UsersQueueExtension.class})
public class ProfileTest {

    private static final Config CONF = Config.getInstance();

    @Category(username = "123456", archive = true)
    @Test
    void archiveCategoryTest(CategoryJson category)  {
        Selenide.open(CONF.frontUrl(), LoginPage.class)
                .login("123456", "123456")
                .checkSpendingTitleText()
                .goToProfilePage()
                .checkProfileTitleIsPresent()
                .archiveCategory(category.name())
                .submitArchivation()
                .checkSuccessArchiveMessageShown()
                .clickShowArchivedCategoriesRadioBtn()
                .checkCategoryInArchiveCategoryList(category.name());
    }

    @Category(username = "123456", archive = true)
    @Test
    void unarchiveCategoryTest(CategoryJson category) {
        Selenide.open(CONF.frontUrl(), LoginPage.class)
                .login("123456", "123456")
                .checkSpendingTitleText()
                .goToProfilePage()
                .checkProfileTitleIsPresent()
                .archiveCategory(category.name())
                .submitArchivation()
                .clickShowArchivedCategoriesRadioBtn()
                .unarchiveCategory(category.name())
                .submitUnarchive()
                .checkCategoryInActiveCategoryList(category.name());
    }
}
