Feature: US_032 The user accesses a review page before making the payment for the selected products.

  Scenario: TC01 To test the visibility of payment information on the Cart page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    Then Cart sayfasina gidildigini test eder

  Scenario Outline: TC02 To test the visibility of product quantity, number of items purchased, and pricing details on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda "<info>" gorunur oldugunu test eder
    Examples:
      | info         |
      | TotalProduct |
      | QtyInfo      |
      | PriceInfo    |

  Scenario: TC03 To test the functionality of the note box on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda odenecek toplam tutarin gorunur oldugunu test eder

  Scenario: TC04 To test the visibility of the 'Contact Information' details on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda Contact Information bilgilerinin gorunur oldugunu test eder

  Scenario: TC05 To test the functionality of the note box on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda Note kutusunun aktifligini test eder

  Scenario: TC06 To test the functionality of the subscriber registration on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda Subscriber aktif calistigini test eder

  Scenario: TC07 To test the mandatory checkbox for "I agree with the terms and conditions" on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda I agree with the terms and conditions kutusunun isaretleme zorunlulugunu test eder

  Scenario Outline: TC08 To test the functionality of the 'Continue To Shipping' and 'Return To Cart' options on the Checkout page.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And kullanici "anil" hesabina giris yapar
    When Cart butonuna basar
    And Proceed To Checkout butona tiklar
    Then Checkout sayfasinda "<button>" aktif oldugunu test eder
    Examples:
      | button                   |
      | ContinueToShippingButton |
      | ReturnToCartButton       |