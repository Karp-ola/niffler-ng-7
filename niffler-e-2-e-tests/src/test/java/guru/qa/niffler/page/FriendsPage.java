package guru.qa.niffler.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import guru.qa.niffler.model.StaticUser;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.$x;

public class FriendsPage {

    private final SelenideElement friendsTab = $x("//h2[text()='Friends']");
    private final SelenideElement allPeopleTab = $x("//h2[text()='All people']");
    private final SelenideElement noFriendsNotification = $x("//p[text()= 'There are no users yet']");
    private final ElementsCollection listOfFriends = $$(By.xpath("//tbody[@id='friends']//p[1]"));
    private final ElementsCollection listOfRequests = $$(By.xpath("//h2[text()='Friend requests']/following-sibling::table//p[1]"));
    private final ElementsCollection listOfOutcomeRequests = $$(By.xpath("//span[text()='Waiting...']/ancestor::tr//p[1]"));

    public String getTabStatus(String tabValue) {
        return $x("//h2[text()='" + tabValue + "']").parent().getAttribute("aria-selected");
    }

    public FriendsPage verifyNoFriendsNotificationIsDisplayed() {
        noFriendsNotification.shouldBe(visible);
        return new FriendsPage();
    }

    public void verifyListOfFriend(StaticUser user) {
        List<String> friends = user.friend();
        Assertions.assertEquals(friends.size(), listOfFriends.size(),
                "Number of friends is " + listOfFriends.size() + " which is not equal to expected " + friends.size());
        Assertions.assertIterableEquals(friends,
                listOfFriends.texts(),
                "List of friends does not match");
    }

    public void verifyListOfRequests(StaticUser user) {
        List<String> requests = user.income();
        Assertions.assertEquals(requests.size(), listOfRequests.size(),
                "Number of requests is " + listOfRequests.size() + " which is not equal to expected " + requests.size());
        Assertions.assertIterableEquals(
                requests,
                listOfRequests.texts(),
                "List of requests does not match"
        );
    }

    public void verifyListOfOutcomeRequests(StaticUser user) {
        List<String> outcomes = user.outcome();
        Assertions.assertEquals(outcomes.size(), listOfOutcomeRequests.size(),
                "Number of outcome requests is " + listOfOutcomeRequests.size() + " which is not equal to expected " + outcomes.size());
        Assertions.assertIterableEquals(
                outcomes,
                listOfOutcomeRequests.texts(),
                "List of requests does not match"
        );
    }
}
