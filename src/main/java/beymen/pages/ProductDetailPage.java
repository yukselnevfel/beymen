package beymen.pages;

import com.microsoft.playwright.Page;

public class ProductDetailPage extends BasePage {

    // Locators
    private static final String ADD_TO_CART_BUTTON = "button:has-text('Sepete Ekle'), button[id*='addBasket'], #addBasket";
    private static final String PRODUCT_PRICE = "[class*='price'], .product-price, [id*='priceNew']";

    private String productPrice;

    public ProductDetailPage(Page page) {
        super(page);
    }

    public String getProductPrice() {
        waitForVisibleAndHover(PRODUCT_PRICE);
        page.waitForTimeout(1000);

        String priceText = page.locator(PRODUCT_PRICE).first().textContent();

        // Fiyatı temizle ve sakla
        productPrice = priceText.replaceAll("[^0-9,.]", "")
                .replace(".", "")
                .replace(",", ".");

        return productPrice;
    }

    public void addToCart() {
        waitForVisibleAndHover(ADD_TO_CART_BUTTON);
        page.locator(ADD_TO_CART_BUTTON).first().click();

        // Sepete ekleme işleminin tamamlanmasını bekle
        page.waitForTimeout(2000);
    }

    public String getSavedProductPrice() {
        return productPrice;
    }
}