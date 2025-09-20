Feature: As a user I want to be able to see the categories and products of the electronics menu on the home page.

  Scenario: TC01 Verifying Visibility OF The Electronics Category Widget in the body section of the homepage.

    When kullanici test data dosyasinda verilen "bscUrl"e gider
    Then sayfayi asagiya buysellcycle sitesi body bolumu boyunca kaydirir
    Then Electronics kategori butonunun gorunur oldugunu dogrular

  Scenario: TC02 Verifying visibility subcategories in the Electronics category and enabling linked to relevant pages.
    When  kullanici test data dosyasinda verilen "bscUrl"e gider
    Then  sayfayi asagiya buysellcycle sitesi body bolumu boyunca kaydirir
    And   Electronics Category butonu altında Telephone butonunun gorunur oldugunu dogrular
    And   Electronics Category butonu altında Telephone butonuna tiklar
    And   acilan urun penceresinde ilk urune tiklar
    And   acilan sayfada urun aciklamasinin "Telephone" icerdigini dorular.

  Scenario: TC03 Verifying availability of functions like add to cart, product comparison, add to wish list, and product view on the Telephone category page.
    When  kullanici test data dosyasinda verilen "bscUrl"e gider
    Then  sayfayi asagiya buysellcycle sitesi body bolumu boyunca kaydirir
    And   Electronics Category butonu altında Telephone butonuna tiklar
    And   acilan urun penceresinde ilk urune tiklar
    And   acilan urun sayfasinda add to cart butonuna tiklar
    And   acilan bilgilendirici pencerede "Item added to your cart" yazisinin gorunur oldugunu dogrular
    And   acilan bilgilendirici pencereyi kapatir
    And   "ADD TO COMPARE" yazisinin bulunduğu bolume erisilebildigini dogrular
    And   "ADD TO WISHLIST" yazisininin bulundugu bolume erisilebildigini dogrular


  Scenario: TC04 Verifying availability of the first Telephone Card functions (add to cart, compare, add to wish list, and display) on Electronics product section.
    When  kullanici test data dosyasinda verilen "bscUrl"e gider
    Then  sayfayi asagiya buysellcycle sitesi body bolumu boyunca kaydirir
    And   Electronics Category butonu altında Telephone butonuna tiklar
    Then  acilan ilk urun kartı üzerinde add to cart ikonunu tiklar
    And   acilan bilgilendirici pencerede "added" yazisinin gorunur oldugunu dogrular
    And   acilan bilgilendirici pencereyi kapatir


  Scenario: TC05 Verifying visibility of More products in the Electronics window.
    When  kullanici test data dosyasinda verilen "bscUrl"e gider
    Then  sayfayi asagiya buysellcycle sitesi body bolumu boyunca kaydirir
    And   More Deals Butonuna tiklar
    Then  acilan sayfanın basliginin "ELECTRONICS" icerdigini dogrular


