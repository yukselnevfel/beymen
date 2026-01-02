package beymen.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BasePage {

    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    protected void hover(String selector) {
        page.locator(selector).hover();
    }

    protected void click(String selector) {
        page.locator(selector).click();
    }

    protected void fill(String selector, String text) {
        page.locator(selector).fill(text);
    }

    protected String getText(String selector) {
        return page.locator(selector).textContent();
    }

    protected void waitForVisibleAndHover(String selector) {
        page.waitForSelector(selector);
        page.locator(selector).hover();
    }


    protected void waitForPageLoad() {
        page.waitForLoadState();
    }

    protected Locator getLocator(String selector) {
        return page.locator(selector);
    }

    protected void navigateTo(String url) {
        page.navigate(url);
        waitForPageLoad();
    }

    protected void acceptCookiesIfPresent() {
        try {
            Locator cookieButton = page.locator("button:has-text('Kabul Et'), button:has-text('Accept')");
            if (cookieButton.isVisible()) {
                cookieButton.click();
                page.waitForTimeout(500);
            }
        } catch (Exception e) {
            // Cookie banner yoksa devam et
        }
    }
}
