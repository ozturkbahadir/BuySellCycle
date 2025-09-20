

Feature: As a user, I would like to have a cart page where I can throw the products I intend to buy while shopping and then I can do my shopping transactions.

  Background:
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "serat" hesabina giris yapar
    And ana sayfada bulunan Cart butonuna tiklar

  Scenario: TC_01 Test to verify that the cart page is accessible from the home page
    Then Cart sayfasina erisildigini dogrular

  Scenario: TC_02 Test to verify that the products added to the cart are listed on the relevant page with product name, price, quantity, and subtotal information
    Then listedeki 1. siradaki urunun bilgilerinin gorunur oldugunu dogrular

  Scenario: TC_03 Test to verify that the detail windows of the products in the cart are accessible
    When 3. urunun linkine tiklar
    Then urunun linkine gittigi dogrulanir

  Scenario: TC_04 Test to verify that the quantity of a product in the cart can be increased and the subtotal is updated accordingly
    When 2. urunun urun sayisini artirir
    Then 2. urun adedinin ve subtotal bilgisinin guncellendigi dogrulanir

  Scenario: TC_05 Test to verify that the quantity of a product in the cart can be decreased when it is above the minimum limit and the subtotal is updated accordingly.
    When 2. urunun sayisini azaltir
    Then 2. urun adedinin ve subtotal bilgisinin guncellendigi dogrulanir

  Scenario: TC_06 Test to verify that the quantity of a product in the cart cannot be decreased when it is at the minimum limit
    When 1. urunun sayisini azaltir
    Then urun sayisi azaltilamayacagini bildiren bir hata verir

  Scenario: TC_07 Test to verify the functionality of the 'Continue Shopping' button on the shopping cart page
    When cart sayfasindaki "CONTINUE SHOPPING" butonuna tiklanir
    Then ilgili sayfaya gittigi dogrulanir

  Scenario: TC_08 Test to verify the functionality of the 'Proceed To Checkout' button on the shopping cart page
    When cart sayfasindaki "PROCEED TO CHECKOUT" butonuna tiklanir
    Then ilgili sayfaya gittigi dogrulanir

  Scenario: TC_09 Test to verify the visibility of the Order Summary information on the cart page
    Then Order Summary basliginin ve altindaki bilgilerin gorundugu dogrulanir

  Scenario: TC_10 Test to verify the deletion of the desired item from the cart list
    When 4. siradaki urunu silmek icin cop kutusu simgesine tiklar
    Then urunun silindigi kontrol edilir

  Scenario: TC_11 Test to verify the display of discount amounts for products listed on the cart page
    Then 2. urunun indirim miktarinin gorunur oldugunu sorgular