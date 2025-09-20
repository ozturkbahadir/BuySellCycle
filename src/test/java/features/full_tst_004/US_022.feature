

Feature: As a registered user, I would like to have a page on my dashboard where I can display my coupons / perform coupon transactions

  Background:
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "serat" hesabina giris yapar
    When dashboard butonuna tiklar
    When dashboard menusunden My Coupons butonuna tiklar

  Scenario: TC_01 Test to verify that the 'My Coupons' Menu item is visible and active in the Dashboard sidebar
    Then My Coupons sayfasina gittigini dogrular

  Scenario: TC_02 Test to verify that the 'Add Coupons' window is visible on the My Coupons page
    Then Add Coupons penceresinin gorunur oldugunu dogrular

  Scenario: TC_03 Test to verify that the user can add a new coupon by entering a valid coupon code in the 'Add Coupon' Window
    When Add Coupons penceresindeki Code Textbox'ina gecerli data olarak "SMARTTV250" kupon kodunu girer
    When Add Coupons butonuna tiklar
    Then gecerli kuponun Collected Coupons listesinde gorundugunu dogrular

  Scenario: TC_04 Test to verify that the user cannot add a new coupon by entering an invalid coupon code in the 'add coupons' window
    When Add Coupons penceresindeki Code Textbox'ina gecersiz data olarak "GECERSİZ100" kupon kodunu girer
    When Add Coupons butonuna tiklar
    Then gecersiz kuponun Collected Coupons listesine eklenmedigini dogrular

  Scenario: TC_05 Test to verify that the user's previously collected coupons are listed in the 'collected coupons' list
    Then Collected Coupons listesinin bos olmadigini dogrular

  Scenario: TC_06 Test to verify that the coupons in the 'collected coupons' list are copyable from the list
    When listedeki 1.siradaki kuponu kopyalar
    Then kopyalandigini dogrular

  Scenario: TC_07 Test to verify that the coupons in the 'collected coupons' list are deletable from the list
    When listedeki 1. siradaki kuponu siler
    Then kuponun silindigini dogrular