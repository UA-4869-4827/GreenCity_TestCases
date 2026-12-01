package com.greencity.ui;

import com.greencity.ui.component.NewsCardComponent;
import com.greencity.ui.modal.SignInModal;
import com.greencity.ui.page.econews.EcoNewsPage;
import com.greencity.ui.page.econews.NewsDetailsPage;
import com.greencity.ui.testrunners.BaseTestRunner;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Issue;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("UI")
@Feature("Eco News")
@DisplayName("Eco news list view")
public class EcoNewsViewTest extends BaseTestRunner {

    private static final Logger LOG = LoggerFactory.getLogger(EcoNewsViewTest.class);

    @Test
    @Story("Guest opens the eco news list")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-P1-NVW-01 - Gallery view is selected by default")
    @Description("A guest opening Eco news sees the gallery view control active.")
    @Issue("59")
    void ecoNewsPageShouldOpenInGalleryViewByDefault() {
        LOG.info("START TEST: Eco News opens in gallery view by default");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        assertTrue(ecoNewsPage.isGalleryViewSelected(),
                "Gallery view should be selected by default");

        LOG.info("END TEST: passed");
    }

    @Test
    @Story("Guest sees the content of a news card")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-P1-NVW-01 - Gallery card shows all required elements")
    @Description("The first gallery card shows title, author, date, tag, likes, comments, image and bookmark.")
    @Issue("59")
    void firstGalleryCardShouldShowRequiredElements() {
        LOG.info("START TEST: First gallery card shows required elements");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        NewsCardComponent card = ecoNewsPage.getNewsCard(0);
        LOG.info("Checking elements of the first card: '{}'", card.getTitle());


        assertTrue(card.isTitleDisplayed(), "Title should be displayed");
        assertTrue(card.isAuthorDisplayed(), "Author should be displayed");
        assertTrue(card.isDateDisplayed(), "Date should be displayed");
        assertTrue(card.isTagDisplayed(), "Tag should be displayed");
        assertTrue(card.isLikesCounterDisplayed(), "Likes counter should be displayed");
        assertTrue(card.isCommentsCounterDisplayed(), "Comments counter should be displayed");
        assertTrue(card.isImageDisplayed(), "Image should be displayed");
        assertTrue(card.isBookmarkDisplayed(), "Bookmark should be displayed");

        LOG.info("END TEST: passed");
    }

    @Test
    @Story("Guest switches the eco news list to list view")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-P1-NVW-01 - List view control becomes active after switching")
    @Description("Switching to list view activates the list control and deactivates the gallery one.")
    @Issue("59")
    void switchToListViewShouldActivateListControl() {
        LOG.info("START TEST: Switch to list view activates list control");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        LOG.info("Switching to list view");
        ecoNewsPage.getViewModeToggle().switchToListView();

        assertTrue(ecoNewsPage.isListViewSelected(),
                "List view should be selected");
        assertFalse(ecoNewsPage.isGalleryViewSelected(),
                "Gallery view should not be selected");

        LOG.info("END TEST: passed");
    }

    @Test
    @Story("Guest switches the eco news list to list view")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-P1-NVW-01 - Switching to list view keeps the same number of items")
    @Description("The number of news items in list view matches the number shown in gallery view.")
    @Issue("59")
    void switchToListViewShouldNotChangeItemsCount() {
        LOG.info("START TEST: Switch to list view does not change items count");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        int galleryCardsCount = ecoNewsPage.getNewsCardsCount();
        LOG.info("Cards count in gallery view: {}", galleryCardsCount);

        LOG.info("Switching to list view");
        ecoNewsPage.getViewModeToggle().switchToListView();

        int listCardsCount = ecoNewsPage.getNewsCardsCountInListView();
        LOG.info("Cards count in list view: {}", listCardsCount);

        assertEquals(galleryCardsCount, listCardsCount,
                "Items count should be the same in gallery and list views");

        LOG.info("END TEST: passed");
    }

    @Test
    @Story("Guest switches the eco news list back to gallery view")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-P1-NVW-01 - Gallery control is restored after switching back")
    @Description("Switching from list view back to gallery restores the gallery control as active.")
    @Issue("59")
    void switchBackToGalleryViewShouldRestoreGalleryControl() {
        LOG.info("START TEST: Switch back to gallery view restores gallery control");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        LOG.info("Switching to list view");
        ecoNewsPage.getViewModeToggle().switchToListView();

        LOG.info("Switching back to gallery view");
        ecoNewsPage.getViewModeToggle().switchToTableView();

        assertTrue(ecoNewsPage.isGalleryViewSelected(),
                "Gallery view should be selected again");
        assertFalse(ecoNewsPage.isListViewSelected(),
                "List view should not be selected");

        LOG.info("END TEST: passed");
    }

    @Test
    @Story("Guest sees eco news sorted by date")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("TC-P1-NVW-01 - News are sorted from newest to oldest")
    @Description("The dates of the first two cards are read to check the newest-first order.")
    @Issue("59")
    void newsShouldBeSortedFromNewestToOldest() {
        LOG.info("START TEST: News sorted from newest to oldest");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        NewsCardComponent firstCard = ecoNewsPage.getNewsCard(0);
        NewsCardComponent secondCard = ecoNewsPage.getNewsCard(1);

        String firstDate = firstCard.getDate();
        String secondDate = secondCard.getDate();

        LOG.info("First news date: {}", firstDate);
        LOG.info("Second news date: {}", secondDate);

        LOG.info("END TEST: finished (no assertion yet)");
    }


    @Test
    @Story("Guest is asked to sign in before saving news")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("TC-P1-NVW-02 - Bookmark click opens the Sign in modal for a guest")
    @Description("A guest clicking the bookmark icon gets the Sign in modal instead of saving the news.")
    @Issue("60")
    void guestSavedNewsClickShouldOpenSignInModal() {
        LOG.info("START TEST: Guest clicks saved news and sees Sign In modal (#60)");

        LOG.info("Opening Eco News page as guest");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        LOG.info("Clicking saved news as guest");
        SignInModal signInModal = ecoNewsPage.openSavedNewsAsGuest();

        String actualTitle = signInModal.getModalTitleText();
        LOG.debug("Modal title actual='{}'", actualTitle);
        assertEquals("Welcome back!", actualTitle,
                "Sign In modal title is incorrect");

        LOG.info("END TEST: passed");
    }

    @Test
    @Story("Guest opens a news article from the list")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("TC-P1-NVW-02 - Card click opens the news details page")
    @Description("Clicking the body of a news card navigates to the news details page.")
    @Issue("60")
    void cardBodyClickShouldOpenNewsDetailsPage() {
        LOG.info("START TEST: Card body click opens news details page (#60)");

        LOG.info("Opening Eco News page");
        EcoNewsPage ecoNewsPage = homePage.getHeader().openEcoNews();

        LOG.info("Opening news by index 0");
        NewsDetailsPage detailsPage = ecoNewsPage.openNewsByIndex(0);

        String currentUrl = driver.getCurrentUrl();
        LOG.info("Current URL: {}", currentUrl);
        assertTrue(currentUrl.contains("/greenCity/news/"),
                "URL should contain '/greenCity/news/' but was: " + currentUrl);

        LOG.info("END TEST: passed");
    }
}