
Feature: US_017 Test to verify that registered users have their own personalized dashboard page

  Scenario: TC01 To test the visibility and functionality of the 'Dashboard' as a registered user.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    Then Ana sayfa uzerinde Dashboard linkinin aktifligini test eder

  Scenario: TC02 To test the visibility of user information on the Dashboard page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Ana sayfa uzerinde Dashboard butonuna tiklar
    Then Dashboard sayfasinda profil bilgileri gorunurlulugunu test eder

  Scenario: TC03 To test the visibility of the 'Total Balance' label and its corresponding amount on the Dashboard page

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Ana sayfa uzerinde Dashboard butonuna tiklar
    Then Dashboard sayfasinda Total Balance bilgilerinin gorunurlulugunu test eder

  Scenario: TC04 To test the visibility of the 'Last Transaction' section on the Dashboard page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Ana sayfa uzerinde Dashboard butonuna tiklar
    Then Dashboard sayfasinda Last Transaction bilgileri gorunurlulugunu test eder

  Scenario Outline: TC05 To test the functionality of summary info boards for the user on the Dashboard page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Ana sayfa uzerinde Dashboard butonuna tiklar
    Then "<summary>" dashboard sayfasindaki ozet bilgilerin aktif oldugunu test eder
    Examples:
      | summary           |
      | TotalOrderSum     |
      | MyWishlistSum     |
      | RefundSuccessSum  |
      | ProductInCartSum  |
      | CouponUsedSum     |
      | CompletedOrderSum |

  Scenario Outline: TC06 To test the visibility of 'Purchase History', 'My Wishlist', 'Recent Order', and 'Product in Cart' information on the Dashboard page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Ana sayfa uzerinde Dashboard butonuna tiklar
    Then "<title>" dashboard sayfasinda body bolumundeki basliklarin gorunur oldugunu test eder

    Examples:
      | title               |
      | PurchaseHistoryInfo |
      | MyWishlistInfo      |
      | RecentOrderInfo     |
      | ProductInCartInfo   |