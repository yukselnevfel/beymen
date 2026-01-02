Feature: Beymen Alışveriş Testi
  Kullanıcı Beymen sitesinde tablet kategorisinden en pahalı ürünü sepete ekler
  beymen_shopping.feature - Cucumber

  Scenario: En pahalı tablet ürününü sepete ekleme
    Given Kullanıcı "https://www.beymen.com/tr" adresine gider
    When Teknoloji -> Bilgisayar & Tablet kategorisine gider
    And Filtrelerden Tablet seçer
    And Sıralama filtresini kullanmadan çıkan sonuçlardan en yüksek fiyatlı ürüne tıklar
    And Açılan ürün detayı sayfasındaki Sepete ekle butonuna tıklar
    Then Ürünün sepete eklendiğini ve fiyatının ürün detay sayfasıyla aynı fiyat olduğunu doğrular