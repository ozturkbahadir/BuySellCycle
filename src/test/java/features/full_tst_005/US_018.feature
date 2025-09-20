Feature: US18 As a registered user, I would like to have a page on my dashboard where I can view my shopping history

  Scenario: TC01 Test for accessing the Purchase History page from the dashboard sidebar
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    Then sidebarda Purchase History menu basliginin aktif oldugunu test eder

  Scenario: TC02 Test to verify that purchase history is displayed on the Purchase History page with Details, Amount, Delivery Status, Payment Status, and Action information
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan Purchase History basligina tiklar
    Then Purchase History sayfasinda alisveris gecmisinin (Details,Amount,Delivery Status,Payment Status,Action bilgileri ile) goruntulendigini dogrular


  Scenario Outline: TC03 Test to verify that filtering by Delivery Status is functional on the Purchase History list
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan Purchase History basligina tiklar
    And Purchase history sayfasinda siparisleri arasinda delivery statuse gore filtreler
    Then "<filtre>" sectiginde urunlerin delivery status durumlarina uygun sekilde listelendigini dogrular
    Examples:
      | filtre |
      |PendingOrders|
      |CompletedOrders|
      |ConfirmedOrders|
      |CancelledOrders|

  Scenario: TC04 Test to verify that invoices can be downloaded under the Action column in the Purchase History list
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan Purchase History basligina tiklar
    When action basligi altinda faturayi indirir
    Then faturanin indirildigini dogrular

  Scenario: TC05 Test to verify that invoices can be viewed under the Action column in the Purchase History list
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan Purchase History basligina tiklar
    When action basligi altinda butona tiklayarak faturayi goruntuler
    Then faturanin goruntulendigini dogrular

  Scenario: TC06 Test to verify that invoice details include Order Code, Package Code, Delivery Process, Order Details, Order Summary, and Payment Type information
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "ipek" hesabina giris yapar
    And sidebardan Purchase History basligina tiklar
    When action basligi altinda butona tiklayarak faturayi goruntuler
    Then faturada Order code,Package code,Delivery Process,Order Details,Order Summary,Payment Type bilgilerinin goruntulendigini dogrular









