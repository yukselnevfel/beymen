package beymen.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import java.util.List;

public class CategoryPage extends BasePage {

    // Locators
    private static final String TABLET_FILTER = "label:has-text('Tablet'), input[value*='tablet']";
    private static final String PRODUCT_ITEMS = ".product-item, [class*='product'], .o-productCard";
    private static final String PRODUCT_PRICE = "[class*='price'], .product-price, [data-testid*='price']";

    public CategoryPage(Page page) {
        super(page);
    }

    public void selectTabletFilter() {
        waitForPageLoad();
        page.waitForTimeout(1000); // Filtrelerin yüklenmesi için

        Locator tabletFilter = page.locator(TABLET_FILTER).first();
        tabletFilter.scrollIntoViewIfNeeded();
        tabletFilter.click();

        // Filtreleme sonuçlarının yüklenmesini bekle
        page.waitForLoadState();
        page.waitForTimeout(1500);
    }

    public void clickOnMostExpensiveProduct() {
        waitForVisibleAndHover(PRODUCT_ITEMS);
        page.waitForTimeout(1000);

        List<Locator> products = page.locator(PRODUCT_ITEMS).all();

        double maxPrice = 0;
        Locator mostExpensiveProduct = null;

        for (Locator product : products) {
            try {
                Locator priceLocator = product.locator(PRODUCT_PRICE).first();
                String priceText = priceLocator.textContent();

                // Fiyat metninden sadece sayıları al
                String cleanPrice = priceText.replaceAll("[^0-9,.]", "")
                        .replace(".", "")
                        .replace(",", ".");

                double price = Double.parseDouble(cleanPrice);

                if (price > maxPrice) {
                    maxPrice = price;
                    mostExpensiveProduct = product;
                }
            } catch (Exception e) {
                continue;
            }
        }

        if (mostExpensiveProduct != null) {
            mostExpensiveProduct.scrollIntoViewIfNeeded();
            page.waitForTimeout(500);
            mostExpensiveProduct.click();
            waitForPageLoad();
        } else {
            throw new RuntimeException("En pahalı ürün bulunamadı!");
        }
    }
}