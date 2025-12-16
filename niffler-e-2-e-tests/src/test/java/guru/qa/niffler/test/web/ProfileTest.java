package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.config.Config;
import guru.qa.niffler.jupiter.annotation.Category;
import guru.qa.niffler.jupiter.annotation.DisabledByIssue;
import guru.qa.niffler.jupiter.annotation.Spending;
import guru.qa.niffler.jupiter.annotation.User;
import guru.qa.niffler.jupiter.extension.BrowserExtension;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.page.LoginPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(BrowserExtension.class)
public class ProfileTest {

    private static final Config CONF = Config.getInstance();

    @User(
            username = "1234",
            categories = @Category(archive = true),
            spendings = @Spending(category = "Обучение", description = "Обучение Advanced 2.0", amount = 79990)
    )

    @Test
    void archiveCategoryTest(CategoryJson category)  {
        Selenide.open(CONF.frontUrl(), LoginPage.class)
                .login(category.username(), "1234")
                .checkSpendingTitleText()
                .goToProfilePage()
                .checkProfileTitleIsPresent()
                .archiveCategory(category.name())
                .submitArchivation()
                .checkSuccessArchiveMessageShown()
                .clickShowArchivedCategoriesRadioBtn()
                .checkCategoryInArchiveCategoryList(category.name());
    }

    @User(
            username = "1234",
            categories = @Category(archive = true),
            spendings = @Spending(category = "Обучение", description = "Обучение Advanced 2.0", amount = 79990)
    )
    @Test
    void unarchiveCategoryTest(CategoryJson category) {
        Selenide.open(CONF.frontUrl(), LoginPage.class)
                .login(category.username(), "1234")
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
