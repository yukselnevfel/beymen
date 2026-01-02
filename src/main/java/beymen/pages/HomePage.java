package com.beymen.pages;

import beymen.pages.BasePage;
import com.microsoft.playwright.Page;

public class HomePage extends BasePage {

    // Locators
    private static final String TECHNOLOGY_MENU = "a:has-text('Teknoloji'), a[href*='teknoloji']";
    private static final String COMPUTER_TABLET_CATEGORY = "a:has-text('Bilgisayar & Tablet')";

    public HomePage(Page page) {
        super(page);
    }

    public void navigateToHomePage(String url) {
        navigateTo(url);
        acceptCookiesIfPresent();
    }

    public void goToTechnologyCategory() {
        waitForVisibleAndHover(TECHNOLOGY_MENU);
        page.hover(TECHNOLOGY_MENU);
        page.waitForTimeout(500); // Menu açılması için kısa bekleme
    }

    public void selectComputerTabletCategory() {
        waitForVisibleAndHover(COMPUTER_TABLET_CATEGORY);
        click(COMPUTER_TABLET_CATEGORY);
        waitForPageLoad();
    }
}