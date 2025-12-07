package guru.qa.niffler.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class MainPage {
  private final ElementsCollection tableRows = $("#spendings tbody").$$("tr");
  private final SelenideElement spendingTitle = $x("//div[@id='spendings']/h2");
  private final SelenideElement profileBtn = $x("//button[@aria-label='Menu']");
  private final SelenideElement profileOption = $x("//a[text()='Profile']");
  private final SelenideElement friendsOption = $x("//a[text()='Friends']");
  private final SelenideElement allPeopleOption = $x("//a[text()='All People']");

  private final String spendingTitleText = "History of Spendings";

  public EditSpendingPage editSpending(String spendingDescription) {
    tableRows.find(text(spendingDescription)).$$("td").get(5).click();
    return new EditSpendingPage();
  }

  public void checkThatTableContainsSpending(String spendingDescription) {
    tableRows.find(text(spendingDescription)).should(visible);
  }

  public MainPage checkSpendingTitleText() {
    spendingTitle.text().equals(spendingTitleText);
    return new MainPage();
  }

  public ProfilePage goToProfilePage() {
    profileBtn.click();
    profileOption.click();
    return new ProfilePage();
  }

  public FriendsPage goToFriendsPage() {
    profileBtn.click();
    friendsOption.click();
    return new FriendsPage();
  }

  public FriendsPage goToAllPeoplePage() {
    profileBtn.click();
    allPeopleOption.click();
    return new FriendsPage();
  }
}
