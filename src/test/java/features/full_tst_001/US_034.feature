Feature: As an administrator, I want to have an admin panel to access site data, organize the site, respond to customer requests.

  Scenario: This test verifies that the admin panel URL is accessible and enter into the site.


    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    Given admin "ahmet" hesabina giris yapar
    Then Basarılı giriş yaptıgını dogrular.


  Scenario: This test verifies the Sellers information in a elaborate way.
      Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
      When admin "ahmet" hesabina giris yapar
      And Kullanici dashboard sayfasında oldugunu test eder.
      Then Sol tarafta dashboard kısmında Manager Seller kısmına tıklar.
      Then Seller Setting kısmına tıkladıktan sonra Auto Approve Seller kısmını Inactive yapar.
  Scenario: This negative test verifies that users cannot log in to the Admin Dashboard with invalid credentials.
      The test ensures proper error handling and prevents unauthorized access.
        Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
        When kullanici gecersiz e-mail ve gecersiz password girer.
        Given sign-in olur
        Then kullanici basarısız bir sekilde login olamaz.

  Scenario: This negative test verifies that the "Total Review" section on the Admin Dashboard is either non-clickable or does not lead to any redirection.
          Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
          When admin "ahmet" hesabina giris yapar
          And Kullanici total review bolumune tıklar.
          Then Kullanici total review bolumune tıkladıgında baska bir sayfaya gider.

  Scenario: This test checks the functionality of time-based filters (Today, This Week, This Month, This Year) on the Summary Board of the Admin Dashboard and ensures that data is dynamically updated.
            Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
            When admin "ahmet" hesabina giris yapar
            Then Kullanici Today bolumune tıklar.
            And Kullanici This Month ve This Year bolumlerine tıklar.
            Then Kullanici hepsinin tıklandıgında sayıların guncelledigini gorur.

    Scenario: This negative test shows that in Summary part all sections do not redirect to the another site.
      Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
      Given admin "ahmet" hesabina giris yapar
      Then Kullanici summary kısmında Total Sale kısmına tıklar ve baska sayfaya yonlendirme yapar.

