Feature:US_39 Product List Page Functionality
  @wip
  Scenario: TC01 Admin Dashboard üzerinden Product List sayfasina erişebilmelidir

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    Then  Dashboard Sidebarda Product title'inin gorunurlugunu dogrular
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    Then Product List sayfasina erisildiginii dogrular


  @wip
  Scenario Outline: TC02 Product List sayfasinda (General Information, Related Product, Up Sale, Cross sale) bölümleri goruntulenmesi testi
    Given  admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When  admin "sema" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    Then Sayfadaki "<linkler>" gorunurlugunu dogrular

    Examples:
      | linkler                |
      | PRODUCT LIST           |
      | SELLER REQUEST PRODUCT |
      | DISABLED PRODUCT LIST  |
      | PRODUCT BY SKU         |

  @wip
  Scenario: TC03 Product  List'in ürün dollulugu kontrol testi
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    Then Product Type Title'ın, checkboxların gorunurlugu ve aktifliğini dogrular

  @wip
  Scenario: TC04 Disabled Product  List'in ürün dollulugu kontrol testi
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    Then Disabled Product Type Title'ın, checkboxların gorunurlugu ve aktifliğini dogrular

  @wip
  Scenario Outline: TC05 Product  bölümünde textbox'ların gorunur olmasi testi
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    Then Product Information bolumundeki "<ProductListSL>" gorunurlugunu kontrol eder.
    And Başlık altında bir ürün bilgisi olduğunu kontrol eder

    Examples:
      | ProductListSL    |
      | SL           |
      | NAME         |
      | PRODUCT TYPE |
      | BRAND        |
      | IMAGE        |
      | STATUS       |


  @wip
  Scenario: TC06 Product bölümünde Quick Search ile arama yapılabilmesi testi
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    And Quick Search kutusuna geçerli bir kelime girilir
    Then Aramanın sonucu görüntülenir


  @wip
  Scenario: TC07 Product List içinde ürün statusu degistirilebilmeli
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And Dashboard Sidebar'da product'a tiklar
    And Product List'e tiklar
    When Plus butonuna tiklar
    And Select butonuna tiklar
    Then View butonunun gorunurlugunu dogrular
    When View butonuna tiklar
    Then Ürünün detayı goruntulenir




  @wip
  Scenario: TC08 Product  List icinde edit statusu degistirilebilmeli
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    When Plus butonuna tiklar
    When Select butonuna tiklar
    Then Edit butonunun gorunurlugunu dogrular
    When Edit butonuna tiklar
    Then Acilan sayfada urun editlenebildigini dogrular

  @wip
  Scenario Outline: TC09 Product List içinde Clone sayfasında bilgiler görünür olmalı
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And Dashboard Sidebar'da product'a tiklar
    And Product List'e tiklar
    When Plus butonuna tiklar
    And Select butonuna tiklar
    Then Clone butonunun gorunurlugunu dogrular
    When Clone butonuna tiklanir
    Then Clone sayfasinda "<expectedText>" gorunurlugunu kontrol eder.

    Examples:
      | expectedText          |
      | Name                  |
      | Product SKU           |
      | Model Number          |
      | Category              |
      | Brand                 |
      | Barcode Type          |
      | Max Order QTY         |
      | Tags(Comma Separated) |


  @wip
  Scenario: TC10 Product  List icinde delete statusu degistirilebilmeli
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "sema" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Product List'e tiklar
    When Plus butonuna tiklar
    And Select butonuna tiklar
    Then Delete butonunun gorunurlugunu dogrular
    When Delete butonuna tiklar
    Then Delete onay butonuna tiklanir
    Then Ilgi-li alanlar tiklandiktan sonra silinebildigini dogrular









