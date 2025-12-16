package guru.qa.niffler.test.web;

import com.codeborne.selenide.Selenide;
import guru.qa.niffler.config.Config;
import guru.qa.niffler.jupiter.annotation.UserType;
import guru.qa.niffler.jupiter.extension.BrowserExtension;
import guru.qa.niffler.jupiter.extension.UsersQueueExtension;
import guru.qa.niffler.model.StaticUser;
import guru.qa.niffler.page.FriendsPage;
import guru.qa.niffler.page.LoginPage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static guru.qa.niffler.jupiter.annotation.UserType.Type.*;

@ExtendWith({BrowserExtension.class, UsersQueueExtension.class})
public class FriendTest {

    private static final Config CONF = Config.getInstance();

    @Test
    void testWithEmptyUser(@UserType(EMPTY) StaticUser user) throws InterruptedException {
        FriendsPage friendsPage = new FriendsPage();
        Selenide.open(CONF.frontUrl(),LoginPage.class)
                .login(user.username(), user.password())
                .goToFriendsPage()
                .getTabStatus("Friends")
                .equals("true");
        friendsPage.verifyNoFriendsNotificationIsDisplayed();
    }

    @Test
    void friendShouldBePresentInFriendsTable(@UserType(WITH_FRIENDS) StaticUser user) {
        FriendsPage friendsPage = new FriendsPage();
        Selenide.open(CONF.frontUrl(),LoginPage.class)
                .login(user.username(), user.password())
                .goToFriendsPage()
                .getTabStatus("Friends")
                .equals("true");
        friendsPage.verifyListOfFriend(user);
    }

    @Test
    void incomeInvitationBePresentInFriendsTable(@UserType(WITH_INCOME_REQUEST) StaticUser user) {
        FriendsPage friendsPage = new FriendsPage();
        Selenide.open(CONF.frontUrl(),LoginPage.class)
                .login(user.username(), user.password())
                .goToFriendsPage()
                .getTabStatus("Friends")
                .equals("true");
        friendsPage.verifyListOfRequests(user);
    }

    @Test
    void outcomeInvitationBePresentInAllPeopleTable(@UserType(WITH_OUTCOME_REQUEST) StaticUser user) {
        FriendsPage friendsPage = new FriendsPage();
        Selenide.open(CONF.frontUrl(),LoginPage.class)
                .login(user.username(), user.password())
                .goToAllPeoplePage()
                .getTabStatus("All people")
                .equals("true");
        friendsPage.verifyListOfOutcomeRequests(user);
    }
}
