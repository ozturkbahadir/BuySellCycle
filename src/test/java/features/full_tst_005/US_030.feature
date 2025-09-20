Feature: US30 As a user, I want the products I like to be listed on a page for later evaluation and perhaps purchase.


  Scenario: TC01 Test to verify that the My Wishlist page can be accessed from the homepage
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    Then ana sayfadan excel test data dosyasinda verilen "MyWishlistUrl" page'e erisebildigini test eder

  Scenario: TC02 Test to verify that the selected products by the user are listed on the My Wishlist page
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    Then My Wishlist sayfasinda listelenen urunlerin gorunur oldugunu dogrular


  Scenario Outline: TC03 Test to verify that products in the Wishlist can be filtered and displayed based on New, Old, Price (Low to High), and Price (High to Low) criteria
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    Then urunleri filtreler ve urunlerin secilen "<filtre>"ye uygun sekilde listelendigini dogrular
    Examples:
      | filtre |
      | New |
      | Old |
      | Price (low to high)|
      | Price (high to low)|


  Scenario Outline: TC04 Test to verify that the number of items displayed on the Wishlist page can be changed
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    And wishlist sayfasinda gosterilecek item sayisini degistirir
    Then secilen "<itemSayisi>" kadar sayida urun listelendigini dogrular
    Examples:
      |itemSayisi|
      |Show 8 Item's|
      |Show 12 Item's|
      |Show 26 Item's|
      |Show 24 Item's|
      |Show 32 Item's|


  Scenario: TC05 Test to verify that the Compare icon is displayed when hovering over products on the Wishlist
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    Then Wishlist'te urunlerin uzerine gelindiginde Compare ikonunun goruntulendigini dogrular



  Scenario: TC06 Test to verify that products from the Wishlist can be added to the Compare page
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    And My wishlist sayfasindaki ilk urunu karsilastirma sayfasina ekler
    Then urunun compare sayfasina eklendigini dogrular



  Scenario: TC07 Test to verify that product details can be accessed from the Wishlist
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    And My wishlist sayfasindaki ilk urune tiklar
    Then urunun goruntulendigini dogrular



  Scenario: TC08 Test to verify that a desired product can be removed from the Wishlist
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    And My wishlist sayfasindaki ilk urunu siler
    Then urunun silindigini dogrular


  Scenario: TC09 Test to verify that a selected product can be added to the shopping cart from the Wishlist
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And ana sayfa header bolumunden My Wishlist page'e erisir
    And My wishlist sayfasindaki ilk urunu sepete ekler
    Then urunun sepete eklendigini dogrular









