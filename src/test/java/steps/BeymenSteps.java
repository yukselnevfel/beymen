package steps;

import beymen.pages.CartPage;
import beymen.pages.CategoryPage;
import beymen.pages.ProductDetailPage;
import com.microsoft.playwright.Page;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import utils.BrowserManager;

public class BeymenSteps {

    private Page page;
    private com.beymen.pages.HomePage homePage;
    private CategoryPage categoryPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;

    @Before
    public void setUp() {
        page = BrowserManager.getPage();
        homePage = new com.beymen.pages.HomePage(page);
        categoryPage = new CategoryPage(page);
        productDetailPage = new ProductDetailPage(page);
        cartPage = new CartPage(page);
    }

    @After
    public void tearDown() {
        BrowserManager.closeBrowser();
    }

    @Given("Kullanıcı {string} adresine gider")
    public void kullaniciAdresineGider(String url) {
        homePage.navigateToHomePage(url);
    }

    @When("Teknoloji -> Bilgisayar & Tablet kategorisine gider")
    public void teknolojiBilgisayarTabletKategorisineGider() {
        homePage.goToTechnologyCategory();
        homePage.selectComputerTabletCategory();
    }

    @When("Filtrelerden Tablet seçer")
    public void filtrelerdentTabletSecer() {
        categoryPage.selectTabletFilter();
    }

    @When("Sıralama filtresini kullanmadan çıkan sonuçlardan en yüksek fiyatlı ürüne tıklar")
    public void enYuksekFiyatliUruneTiklar() {
        categoryPage.clickOnMostExpensiveProduct();
    }

    @When("Açılan ürün detayı sayfasındaki Sepete ekle butonuna tıklar")
    public void sepeteEkleButonunaTiklar() {
        productDetailPage.getProductPrice();
        productDetailPage.addToCart();
    }

    @Then("Ürünün sepete eklendiğini ve fiyatının ürün detay sayfasıyla aynı fiyat olduğunu doğrular")
    public void urunSepeteEklendiniDogrular() {
        cartPage.goToCart();

        // Ürünün sepette olduğunu doğrula
        Assert.assertTrue("Ürün sepete eklenmedi!",
                cartPage.isProductInCart());

        // Fiyatların eşit olduğunu doğrula
        String expectedPrice = productDetailPage.getSavedProductPrice();
        Assert.assertTrue("Sepetteki fiyat ürün detay sayfasındaki fiyatla eşleşmiyor!",
                cartPage.verifyPriceMatch(expectedPrice));

        System.out.println("Test başarıyla tamamlandı!");
        System.out.println("Ürün Detay Fiyatı: " + expectedPrice + " TL");
        System.out.println("Sepet Fiyatı: " + cartPage.getCartProductPrice() + " TL");
    }
}