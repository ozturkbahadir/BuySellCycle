Feature: As an administrator I would like to have a page to view and manage orders.

  Scenario: TC_01 Access total order page from dashboard

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then total order sayfasında oldugunu dogrular

  Scenario: TC_02 US_044]Display of All Order Status Lists on Total Orders Page

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then pending orders gorunurlugunu dogrular
    Then confirmed orders gorunurlugunu dogrular
    Then completed orders gorunurlugunu dogrular
    Then pending payment orders gorunurlugunu dogrular
    Then refused orders gorunurlugunu dogrular
    Then inhouse orders gorunurlugunu dogrular

  Scenario: TC_03 Access Order Details from Pending Orders List

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then select ddm butonuna tiklar
    Then ddm details butonuna tiklar
    Then details sayfasında oldugunu dogrular

  Scenario: TC_04 Verify Order Detail Sections Are Displayed

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then select ddm butonuna tiklar
    Then ddm details butonuna tiklar
    Then billing info bilgilerini goruntuler
    Then shipping info bilgilerini goruntuler
    Then payment info bilgilerini goruntuler
    Then order info bilgilerini goruntuler

  Scenario: TC_05 Verify Order Status Updates on Detail Page

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then select ddm butonuna tiklar
    Then ddm details butonuna tiklar
    Then order confirmation ddm butonuna tiklar
    Then ddm confirmed butonuna tiklar
    Then payment status ddm butonuna tiklar
    Then ddm pending butonuna tiklar
    Then is completed ddm butonuna tiklar
    Then ddm complete butonuna tiklar
    Then delivery status ddm butonuna tiklar
    Then ddm received butonuna tiklar
    Then update butonuna tiklar
    Then confirmed oldugunu dogrular
    Then pending oldugunu dogrular
    Then complete oldugunu dogrular
    Then received oldugunu dogrular

  Scenario:  TC_06 Approve selected order from Pending Orders

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then select ddm butonuna tiklar
    Then ddm confirm butonuna tiklar

  Scenario: TC_07  Search pending orders using Quick Search box

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then quick search butonuna tiklar
    Then urun id girer
    Then sonucu dogrular

  Scenario: TC_08 Search confirmed orders list using Quick Search box

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then confirmed orders butonuna tiklar
    Then confirmed orders quick search butonuna tiklar
    Then confirmed orders urun id girer
    Then confirmed orders sonucunu dogrular

  Scenario:  TC_09 Access Detailed Information from Confirmed Orders List

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then confirmed orders butonuna tiklar
    Then confirmed orders select ddm butonuna tiklar
    Then confirmed orders ddm details butonuna tiklar

  Scenario: TC_10 Search Completed Orders List from Quick Search textBox

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then completed orders butonuna tiklar
    Then completed orders search butonuna tiklar
    Then completed orders order id girer
    Then completed orders sonucunu dogrular

  Scenario: TC_11 Access Detailed Order Info selected from Completed Orders List

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then completed orders butonuna tiklar
    Then completed orders select ddm butonuna tiklar
    Then completed orders ddm details butonuna tiklar
    Then completed orders details sayfasinda oldugunu dogrular

  Scenario: TC_12 Search Pending Payment Orders List with Quick Search textBox

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then pending payment orders butonuna tiklar
    Then pending payment orders search box butonuna tiklar
    Then pending payment orders order id girer
    Then pending payment orders sonucunu dogrular

  Scenario: TC_13 Access Detailed Order Info from Pending Payment Order List.

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then pending payment orders butonuna tiklar
    Then pending payment orders select ddm butonuna tiklar
    Then pending payment orders ddm details butonuna tiklar
    Then pending payment orders details sayfasinda oldugunu dogrular

  Scenario: TC_14  Search Refused/Cancelled Orders List with Quick Search textBox.

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then refused orders butonuna tiklar
    Then refused orders search box butonuna tiklar
    Then refused orders order id girer
    Then refused orders sonucunu dogrular

  Scenario: TC_15  Access Detailed Order Info from Refused/Cancelled Order List

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "bahadir" hesabina giris yapar
    Then total order butonuna tiklar
    Then refused orders butonuna tiklar
    Then refused orders select ddm butonuna tiklar
    Then refused orders ddm details butonuna tiklar
    Then refused orders details sayfasinda oldugunu dogrular