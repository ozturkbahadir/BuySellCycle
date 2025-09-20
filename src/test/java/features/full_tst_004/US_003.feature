

Feature: US_003 When shopping on a website, I want a section where I can view the status of my orders.


  Background:
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "serat" hesabina giris yapar
    And ana sayfada bulunan Track Your Order butonuna tiklar

  Scenario: TC_01 Verify the Visibility of the Order Tracking Number Text Box on the Order Tracking Page
    Then sayfada Order Tracking Number text box'in gorunur oldugunu dogrular

  Scenario: TC_02 Verify visibility of Track Now button on Track Order page and receive error message when sending blank message

    Then Track Now butonunun varligini sorgular
    Then Track Now butonuna tiklar ve zorunlu alan hata mesajinin goruntulendigini dogrular

  Scenario: TC_03 Test to verify that a warning message is displayed when an invalid order number is entered in the Order Tracking Number textbox

    Then Track Your Order text box'ina TestData excelinden "gecersiz" siparis numarasi girer
    Then hata mesaji aldigini dogrular

  Scenario: TC_04 Test to verify that the current order status is displayed when the valid order number is entered in the Order Tracking Number textbox

    Then Track Your Order text box'ina TestData excelinden "gecerli" siparis numarasi girer
    Then siparisin goruntulendigi dogrulanir



