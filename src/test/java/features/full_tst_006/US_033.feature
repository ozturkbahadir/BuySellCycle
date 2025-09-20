Feature: As a registered user, I want to have a payment page where I can pay for my orders that I control.


  Scenario: [TC_01 -> US_033]Test to verify that the user can navigate from the Checkout page to the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   payment type stripe tıklar
    #And   Checkout  sayfasndan  Order now butonuna tıklar.
    And   Checkout  sayfasndan  Pay now butonuna tıklar.
    Then  kullanici odeme sayfasina gecis yapabildigini Pay butonunun aktifligi ile dogrular.

  Scenario: [TC_02 -> US_033]Test to verify that "Ship to" information is visible on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then  kullanici Shipto bilgileri goruntuleyerek dogrular.


  Scenario:[TC_03 -> US_033]Test to verify that "Contact" information is visible on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then  kullanici Contact bilgileri goruntuleyerek dogrular.

  Scenario:[TC_04 -> US_033]Test to verify that "Ship to" information can be edited on the Payment page. (BUG)
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   ship to  informationu editlemek icin change linkine tıklar
    Then  shipto bilgilerini editleyebildigini adresslist goruntuleyerek dogrular


  Scenario:[TC_05 -> US_033]Test to verify that "Contact" information can be edited on the Payment page. (BUG)
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   contact  informationu editlemek icin change linkine tıklar
    Then  contact bilgilerini editleyebildigini emailbox goruntuleyerek dogrular


  Scenario Outline:[TC_06 -> US_033]Test to verify that available Payment Types can be clickable (active) on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then  kullanici odeme seceneklerinden "<paymentTypes>" butonlarinin aktif oldugunu dogrular
    Examples:
      | paymentTypes   |
      | First Name     |
      | Email or Phone |

  Scenario Outline:[TC_07 -> US_033]Test to verify that available Billing Types can be clickable (active) on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then  kullanici fatura seceneklerinden "<billingTypes>" butonlarinin aktif oldugunu dogrular
    Examples:
      | billingTypes      |
      | Same Address      |
      | Different Address |

  Scenario:[TC_08 -> US_033]Test to verify that the Order Summary is displayed correctly on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then  Order Summary basligi altinda subtotalPrice'in gorundugu dogrulanir


  Scenario:[TC_09 -> US_033]Test to verify that a valid coupon can be applied on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   kupon kutusuna excel uzerinden aldigi gecerli kupon girer
    And   Apply butonuna tiklar
    Then  kuponun gecerli oldugunu test eder


  Scenario:[TC_10 -> US_033]Test to verify that an invalid (non-existent) coupon cannot be applied on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   kupon kutusuna excel uzerinden aldigi gecersiz kupon girer
    And   Apply butonuna tiklar
    Then  kuponun gecersiz oldugunu test eder

  Scenario:[TC_11 -> US_033]Test to verify that the "Order Now" button is visible and active on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then  Order now butonunun aktif oldugunu test eder

  Scenario:[TC_12 -> US_033]Test to verify that the "Return to Information" button is visible and active on the Payment page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    Then Return to Information butonunun aktif oldugunu test eder


  Scenario:[TC_13 -> US_033]Test to verify that the user can proceed from the Payment page to the Order Confirmation page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   payment type cash on delivery tıklar
    And   Order now butonuna tıklar
    Then  Order Confirmation sayfasına gidildigini test eder

  Scenario:[TC_14 -> US_033]Test to verify that the message "Thank you for your purchase!" is visible on the Order Confirmation page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   kupon kutusuna excel uzerinden aldigi gecerli kupon girer
    And   Apply butonuna tiklar
    And   payment type cash on delivery tıklar
    And   Order now butonuna tıklar
    Then  Thank you for your purchase!  mesajinin görünür olduğunu test eder




  Scenario:[TC_15 -> US_033]Test to verify that the Order Number is visible on the Order Confirmation page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   payment type cash on delivery tıklar
    And   Order now butonuna tıklar
    Then  Order Number numarasının görünür olduğunu test eder

  Scenario:[TC_16 -> US_033]Test to verify that the "My Purchase Order Details" page is accessible.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   Order now butonuna tıklar
    And   view order butonuna tıklar
    Then  My Purchase Order Details sayfasına gidildigini test eder

  Scenario:[TC_17 -> US_033]Test to verify that the user is redirected to the homepage after completing the order.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "ceren" hesabina giris yapar
    And   HomePage Header'da bulunan cart'a tıklar.
    And   Cart sayfasinda Proceed to checkout butonuna tıklar.
    And   Checkout sayfasında Continue To Shipping butonuna tıklar
    And   payment type cash on delivery tıklar
    And   Order now butonuna tıklar
    And   Continue Shopping butonuna tıklar
    Then  Continue Shopping butonunun ana sayfaya yönlendirdigini test eder
