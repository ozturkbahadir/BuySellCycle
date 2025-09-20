Feature: As a registered user, I would like to have a page on my Dashboard where I can view my orders.

  Scenario: TC01 Test for enabling the MyOrder Menu Title on the dashboard sidebar
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "bahadir" hesabina giris yapar
    Then sidebarda My Order menu basliginin aktif oldugunu dogrular

  Scenario: TC02 Test for visibility filtered as All, To Pay, To Ship, To Receive on separate pages
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "bahadir" hesabina giris yapar
    Then sidebarda My Order menu basligina tiklar
    And  All seceneginin seceneginin ve ilgili urunlerin goruntulendigini dogrular
    And  To pay seceneginin ve ilgili urunlerin goruntulendigini dogrular
    And  To Ship seceneginin ve ilgili urunlerin goruntulendigini dogrular

  Scenario: TC03 Test on visibility of Each order in a separate window (with Order ID, Order date, Status, Order amount, Paid By information).

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    And   All secenegine tiklar
    And   acilan urun penceresinde herbir siparisin Order ID icerdigini dogrular
    And   acilan urun penceresinde herbir siparisin Order date icerdigini dogrular
    And   acilan urun penceresinde herbir siparisin Status icerdigini dogrular
    And   acilan urun penceresinde herbir siparisin Order amount icerdigini dogrular
    And   acilan urun penceresinde herbir siparisin Paid By information icerdigini dogrular

  Scenario: TC04 Test for function of order cancellation

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    And   All secenegine tiklar
    And   Sayfayi Order Details butonuna kadar asagi kaydirir
    And   Order Details Butonuna tiklar
    And   acilan pencerede sayfayi asagi kaydirir ve "CANCEL ORDER" butonuna erişebildigini dogrular

  Scenario: TC05 Test for accessing the product detail page from the ordered product window.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    And   All secenegine tiklar
    Then  acılan urun penceresine tiklar
    And   acilan sayfada Add to Cart butonunun gorunurlugunu dogrular

  Scenario: TC06 Test for visibility Pending, Processing, Shipped, Received, Delivered, and Status description information on the product detail page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    And   All secenegine tiklar
    And   Sayfayi Order Details butonuna kadar asagi kaydirir
    And   Order Details Butonuna tiklar
    Then  acilan pencerede Pending description gorunur oldugunu dogrular
    Then  acilan pencerede Processing description gorunur oldugunu dogrular
    Then  acilan pencerede Shipped description gorunur oldugunu dogrular
    Then  acilan pencerede Received description gorunur oldugunu dogrular
    Then  acilan pencerede Delivered description gorunur oldugunu dogrular

  Scenario: TC07 Test for visibility of the product's Package, Sold By, Price, Shipping Info, Billing Info, Payment Info.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    And   All secenegine tiklar
    And   Sayfayi Order Details butonuna kadar asagi kaydirir
    And   Order Details Butonuna tiklar
    Then  acilan pencerede Package, Sold By, Price, Shipping Info, Billing Info, Payment Info elementlerinin  gorunur oldugunu dogrular

  Scenario: TC08 Test for visibility of the product's Package, Sold By, Price, Shipping Info, Billing Info, Payment Info.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    And   All secenegine tiklar
    And   Sayfayi Order Details butonuna kadar asagi kaydirir
    And   Order Details Butonuna tiklar
    And   acilan pencerede sayfayi asagi kaydirir ve "CANCEL ORDER" butonunun gorunurlugunu dogrular

  Scenario: TC09 Test for visibility of the last number of products on the My Order page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "bahadir" hesabina giris yapar
    Then  sidebarda My Order menu basligina tiklar
    Then  acilan sayfada listelenen urun sayısını degistirebilecegi elementin erisebildigini dogrular