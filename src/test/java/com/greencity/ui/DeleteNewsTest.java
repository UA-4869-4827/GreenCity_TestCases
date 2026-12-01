package com.greencity.ui;

import com.greencity.ui.locale.UiMessage;
import com.greencity.ui.page.econews.EcoNewsPage;
import com.greencity.ui.page.econews.NewsDetailsPage;
import com.greencity.ui.testrunners.AuthenticatedBaseTestRunner;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Eco News")
@Feature("Delete News")
public class DeleteNewsTest extends AuthenticatedBaseTestRunner {

    private static final Logger LOG = LoggerFactory.getLogger(DeleteNewsTest.class);

    private static final String NOT_FOUND_MESSAGE = "The Eco-news was not found";

    private long createdNewsId;

    @Test
    @DisplayName("User can delete own news")
    @Story("Delete own news")
    @Severity(SeverityLevel.CRITICAL)
    @Description("User publishes a news, deletes it after confirmation, "
            + "and the news is no longer available.")
    void userShouldBeAbleToDeleteOwnNews() {
        LOG.info("START TEST: User deletes own news");

        String title = "Delete News Test " + System.nanoTime();
        LOG.info("Deleting own news");
        NewsDetailsPage newsDetailsPage = publishNews(title, "Test content for news deletion");
        long newsId = newsDetailsPage.getNewsId();
        createdNewsId = newsId;
        LOG.info("News created: id={}, title='{}'", newsId, title);

        Allure.step("Open delete confirmation dialog", () -> {
            LOG.info("Opening delete confirmation dialog");
            newsDetailsPage.openDeleteConfirmation();
            assertTrue(newsDetailsPage.isDeleteConfirmationDisplayed(),
                    "The deletion confirmation dialog is not displayed");
        });

        EcoNewsPage ecoNewsAfterDelete = Allure.step("Confirm news deletion", () -> {
            LOG.info("Confirming deletion of news id={}", newsId);
            return newsDetailsPage.confirmDelete();
        });
        createdNewsId = 0;

        Allure.step("Verify news is removed from the Eco news list", () -> {
            LOG.info("Verifying redirect to Eco news list and that news is not displayed");
            assertTrue(ecoNewsAfterDelete.isNewsListOpened(),
                    "The user was not redirected to the Eco news list");
            assertFalse(ecoNewsAfterDelete.isNewsDisplayedByTitle(title),
                    "The deleted news is still displayed in the list");
        });

        Allure.step("Open deleted news by URL and verify 'not found' message", () -> {
            LOG.info("Opening URL of the deleted news id={}", newsId);
            ecoNewsAfterDelete.openDeletedNewsUrl(newsId);

            assertTrue(ecoNewsAfterDelete.isNewsListOpened(),
                    "The deleted news URL did not stay on the Eco news list");
            String actualMessage = ecoNewsAfterDelete.getNewsNotFoundMessageText();
            LOG.debug("Not-found message actual='{}'", actualMessage);
            assertEquals(NOT_FOUND_MESSAGE, actualMessage,
                    "The missing-news message was not displayed");
        });

        LOG.info("END TEST: passed");
    }

    @Test
    @DisplayName("User can cancel news deletion")
    @Story("Cancel news deletion")
    @Severity(SeverityLevel.NORMAL)
    @Description("User opens the delete confirmation, cancels it, and the news stays available.")
    void userShouldBeAbleToCancelNewsDeletion() {
        LOG.info("START TEST: User cancels news deletion");

        String title = "Cancel Delete News Test " + System.nanoTime();
        LOG.info("Cancelling deletion of own news");
        NewsDetailsPage newsDetailsPage = publishNews(title, "Test content for cancelling news deletion");
        createdNewsId = newsDetailsPage.getNewsId();
        LOG.info("News created: id={}, title='{}'", createdNewsId, title);

        Allure.step("Open delete confirmation dialog", () -> {
            LOG.info("Opening delete confirmation dialog");
            newsDetailsPage.openDeleteConfirmation();
            assertTrue(newsDetailsPage.isDeleteConfirmationDisplayed(),
                    "The deletion confirmation dialog is not displayed");
        });

        Allure.step("Cancel deletion and verify user stays on the news details page", () -> {
            LOG.info("Clicking cancel in the delete dialog");
            newsDetailsPage.cancelDelete();

            assertEquals(title, newsDetailsPage.getTitleText(),
                    "The user did not remain on the news details page");
        });

        Allure.step("Reopen the news and verify it is still available", () -> {
            LOG.info("Reopening news id={} to verify it still exists", createdNewsId);
            newsDetailsPage.open(createdNewsId);
            assertEquals(title, newsDetailsPage.getTitleText(),
                    "The news is not available after refresh");
        });

        LOG.info("END TEST: passed");
    }

    @AfterEach
    void deleteCreatedNews() {
        if (createdNewsId > 0) {
            Allure.step("Cleanup: delete created news with id " + createdNewsId, () -> {
                LOG.info("Cleanup: deleting news id={}", createdNewsId);
                new NewsDetailsPage(driver).open(createdNewsId).deleteNews();
                createdNewsId = 0;
            });
        } else {
            LOG.debug("Cleanup: nothing to delete");
        }
    }

    private NewsDetailsPage publishNews(String title, String content) {
        return Allure.step("Precondition: publish news '" + title + "'", () -> {
            LOG.info("Publishing news: title='{}'", title);
            NewsDetailsPage page = new EcoNewsPage(driver)
                    .open()
                    .createNews()
                    .enterTitle(title)
                    .enterContent(content)
                    .selectTag(UiMessage.CREATE_NEWS_TAG_NEWS)
                    .publish()
                    .open()
                    .openSearch()
                    .searchNews(title)
                    .openNewsByTitle(title);
            LOG.info("News published and opened: title='{}'", title);
            return page;
        });
    }
}
