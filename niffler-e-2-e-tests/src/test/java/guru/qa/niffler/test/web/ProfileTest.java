package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.config.Config;
import guru.qa.niffler.jupiter.annotation.Category;
import guru.qa.niffler.jupiter.annotation.UserType;
import guru.qa.niffler.jupiter.extension.UsersQueueExtension;
import guru.qa.niffler.model.CategoryJson;
import guru.qa.niffler.model.StaticUser;
import guru.qa.niffler.page.LoginPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(UsersQueueExtension.class)
public class ProfileTest {

    private static final Config CONF = Config.getInstance();

    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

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
                .checkSuccessArchiveMessageShown()
                .clickShowArchivedCategoriesRadioBtn()
                .checkCategoryInArchiveCategoryList(category.name());
    }

    @Category(
            username = "123456",
            archive = true
    )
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

    @Test
    void testWithEmptyUser(@UserType(empty=false) StaticUser user) throws InterruptedException {
        Thread.sleep(2000);
    }
    @Test
    void testWithEmptyUser2(@UserType(empty=false) StaticUser user) throws InterruptedException {
        Thread.sleep(2000);
    }

    @Test
    void testWith2EmptyUser(@UserType(empty=true) StaticUser user) throws InterruptedException {
        Thread.sleep(2000);
    }

    @Test
    void testWith3EmptyUser(@UserType(empty=true) StaticUser user) throws InterruptedException {
        Thread.sleep(2000);
    }
}
