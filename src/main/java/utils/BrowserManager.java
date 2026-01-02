package utils;

import com.microsoft.playwright.*;

public class BrowserManager {
    private static Playwright playwright;
    private static Browser browser;
    private static BrowserContext context;
    private static Page page;

    public static Page getPage() {
        if (page == null) {
            initializeBrowser();
        }
        return page;
    }

    private static void initializeBrowser() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)  // Testleri görmek için
                .setSlowMo(50));     // İşlemleri yavaşlat

        context = browser.newContext(new Browser.NewContextOptions()
                .setViewportSize(1920, 1080)
                .setLocale("tr-TR"));

        page = context.newPage();

        // Timeout ayarları
        page.setDefaultTimeout(30000);
        page.setDefaultNavigationTimeout(30000);
    }

    public static void closeBrowser() {
        if (page != null) {
            page.close();
            page = null;
        }
        if (context != null) {
            context.close();
            context = null;
        }
        if (browser != null) {
            browser.close();
            browser = null;
        }
        if (playwright != null) {
            playwright.close();
            playwright = null;
        }
    }
}