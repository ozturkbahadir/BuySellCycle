Feature: As an administrator, I would like to have a profile page to access my profile information and logout.


  Background:
    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "neslihan" hesabina giris yapar
    When Admin ust barda profil ikonuna tiklar

  Scenario: TC_01 Test for the visibility of the profile icon.
    Then Admin Dashboard sayfasinda ust barda profil ikonunun gorunur oldugunu dogrular

  Scenario: TC_02 Test for the visibility of related links when hovering the mouse over the profile icon.
    When Admin profil ikonunun uzerine gelir (hover yapar)
    Then Profil ikonuna ait acilir menunun gorunur oldugunu dogrular
    And Acilan menude My Profile linkinin gorunur oldugunu dogrular
    And Acilan menude Log Out linkinin gorunur oldugunu dogrular

  Scenario: TC_03 Testing access to the profile page by clicking on the 'My Profile' link and the functionality of the logout button.
    When Acilan menuden My Profile linkine tiklar
    Then  Basic Info basligiyla profil sayfasina yonlendirilir
    Then  Logout butonu goruntuler ve cikis yapip islevselligini kontrol eder

  Scenario: TC_04 Test for the visibility of information on the profile page.
    When Acilan menuden My Profile linkine tiklar
    When Basic Info basligiyla profil sayfasinda oldugunu dogrular
    Then Profil sayfasinda asagidaki bilgilerin gorunur oldugunu dogrular:
      | FIRST NAME    |
      | LAST NAME     |
      | EMAIL ADDRESS |
      | PHONE NUMBER  |
      | DATE OF BIRTH |

  Scenario: TC_05 Test for updating profile information
    When Admin ust barda profil ikonuna tiklar
    When Acilan menuden My Profile linkine tiklar
    When Basic Info basligiyla profil sayfasinda oldugunu dogrular
    Then Zorunlu alanların bos birakir hata mesaji mesajini kontrol eder ve dogrular
    Then Zorunlu alanlara gecersiz bilgiler girer ve kontrol eder
    When First Name alanina gecerli yeni bir isim girer
    And Last Name alanina gecerli yeni bir soyisim girer
    And Email Address alanina gecerli yeni bir e-mail girer
    And Phone Number alanina gecerli yeni bir telefon numarasi girer
    And Date of Birth alanina gecerli yeni bir dogum tarihi girer
    And Update butonuna tiklar
    Then Guncellemenin basarili oldugunu mesajla dogrular


  Scenario: TC_06 Test for accessing the Address Page, adding a new address, and viewing it
    When Acilan menuden My Profile linkine tiklar
    When Address butonuna tiklar
    Then Kullanici Address basligiyla adres sayfasinda oldugunu dogrular
    And Sayfada asagidaki alanlarin gorundugunu dogrular:
      | FULL NAME    |
      | ADDRESS      |
      | REGION       |
      | EMAIL        |
      | PHONE NUMBER |
    When Add New Address butonuna tiklar
    Then Yeni adres formunun gorundugunu save butonuyla dogrular
    And Adres formundaki zorunlu alanlari doldurur
    And Save butonuna tiklar
    Then Eklenen adresin adres listesinde Edit butonuyla listede gorundugunu dogrular
    When Adresi silmek icin edit butonuna ve ardından sil butonuna tıklar
    Then Adresin silinip silinmedigini onay mesajiyla dogrular

  Scenario: TC_07 This test checks if the system allows adding an address with invalid data
    When Acilan menuden My Profile linkine tiklar
    And Address butonuna tiklar
    And Add New Address butonuna tiklar
    When Adres formundaki zorunlu alanlari bos birakir ve save butonuna tiklar
    Then Uyari hata mesajini goruntulenip goruntulenmedigini kontrol eder
    When Adres formundaki zorunlu alanlara gecersiz bilgiler girer
    And Save butonuna basar
    Then Gecersiz bilgilerle eklenen adresin listede goruntulenip goruntulenmedigini kontrol eder



