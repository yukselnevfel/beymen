package beymen.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage extends BasePage {

    // Locators
    private static final String CART_ICON = "[class*='cart'], a[href*='sepet'], [data-testid*='cart']";
    private static final String CART_ITEMS = "[class*='cart-item'], .basket-item, [class*='basketItem']";
    private static final String CART_PRICE = "[class*='price'], .product-price, [class*='productPrice']";
    private static final String GO_TO_CART_BUTTON = "button:has-text('Sepete Git'), a:has-text('Sepete Git')";

    public CartPage(Page page) {
        super(page);
    }

    public void goToCart() {
        // Önce sepet ikonuna tıkla
        try {
            page.locator(CART_ICON).first().click();
            page.waitForTimeout(1000);

            // Sepete git butonunu ara ve tıkla
            if (page.locator(GO_TO_CART_BUTTON).count() > 0) {
                page.locator(GO_TO_CART_BUTTON).first().click();
                waitForPageLoad();
            }
        } catch (Exception e) {
            // Alternatif: Direkt sepet URL'sine git
            page.navigate(page.url().split("\\?")[0].replace("/p/", "/sepet"));
            waitForPageLoad();
        }
    }

    public boolean isProductInCart() {
        page.waitForTimeout(1000);
        return page.locator(CART_ITEMS).count() > 0;
    }

    public String getCartProductPrice() {
        waitForVisibleAndHover(CART_ITEMS);
        page.waitForTimeout(1000);

        Locator cartItem = page.locator(CART_ITEMS).first();
        String priceText = cartItem.locator(CART_PRICE).first().textContent();

        // Fiyatı temizle
        return priceText.replaceAll("[^0-9,.]", "")
                .replace(".", "")
                .replace(",", ".");
    }

    public boolean verifyPriceMatch(String expectedPrice) {
        String cartPrice = getCartProductPrice();

        // Fiyatları karşılaştır (küsuratlı sayı olarak)
        try {
            double expected = Double.parseDouble(expectedPrice);
            double actual = Double.parseDouble(cartPrice);

            // Küçük farkları tolere et (0.01 TL fark olabilir)
            return Math.abs(expected - actual) < 0.02;
        } catch (NumberFormatException e) {
            return cartPrice.equals(expectedPrice);
        }
    }
}