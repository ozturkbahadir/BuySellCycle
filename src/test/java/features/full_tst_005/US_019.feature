Feature: US19 As a registered user, I want to view products on my Wishlist page in the Dashboard

  Scenario: TC01 Test for accessing the My Wishlist page from the dashboard sidebar
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    Then sidebarda My Wishlist menu basliginin aktif oldugunu test eder

  Scenario: TC02 Test to verify that liked products are displayed on the My Wishlist page
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    Then My Wishlist sayfasinda listelenen urunlerin gorunur oldugunu dogrular

  Scenario: TC03 Test to verify that products on the My Wishlist page can be searched by applying filters
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    And aramak istedigini urun ismini yazarak filtreleme yapar
    Then filtreleme yapilabildigini dogrular

  Scenario: TC04 Test to verify that products on the My Wishlist page can be added to the cart
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    And My wishlist sayfasindaki ilk urunu sepete ekler
    Then urunun sepete eklendigini dogrular

  Scenario: TC05 Test to verify that products on the My Wishlist page can be selected for comparison
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    And My wishlist sayfasindaki ilk urunu karsilastirma sayfasina ekler
    Then urunun compare sayfasina eklendigini dogrular

  Scenario: TC06 Test to verify that products on the My Wishlist page can be viewed
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    And My wishlist sayfasindaki ilk urune tiklar
    Then urunun goruntulendigini dogrular

  Scenario: TC07 Test to verify that products on the My Wishlist page can be deleted
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    And My wishlist sayfasindaki ilk urunu siler
    Then urunun silindigini dogrular

  Scenario: TC08 Test to verify that navigation between pages of the product list on the My Wishlist is functional
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan My Wishlist basligina tiklar
    And urun listesi sayfalari arasinda gecis yapar
    Then urun listesi sayfalari arasinda gecis yapabildigini dogrular


