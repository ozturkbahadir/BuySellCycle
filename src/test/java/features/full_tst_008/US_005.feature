
@wip
Feature: US_005 As a user,I would like to be able to log in with the email and password I registered with the site.


  Background:
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When Kullanici ana sayfada Login butonuna gorur ve tiklar ve Sign In sayfasina gider


  Scenario: TC_01  Login Link Visibility Test
    Then Login butonu aktif oldugunu Sign In yazisiyla dogrular.

  Scenario: TC_02 Right Section Verification Test on the Login Page
    Then Login sayfasinin dogru yüklendigini Sign In basligiyla görür ve dogrular
    And Login sayfasinin sag bolumunde bir fotograf gorunur oldugunu dogrular
    And Login sayfasinin sag bolumunde Turn your ideas into reality yazisini oldugunu dogrular


  Scenario:TC_03 Sign-In Form Visibility and Sign-In Button Activity Test
    Then Sign In formunun görüntüler ve görünür oldugunu dogrular
    And Kullanici gecerli email ve sifresini  girer
    And Sign In butonuna tiklar ve aktif oldugunu logout butonuyla dogrular
    Then Kullanici dashboard sayfasina guvenli giris yapildi mesaji görür ve test eder

  Scenario: TC_04 Test for the correct functionality of the Remember Me checkbox and Forgot Password link.
    Then Kullanici Remember Me kutusunu secilebildigini dogrular ve tiklar
    Then Kullanici Forgot Password yazisini gordugunu dogrular
    And  Click Here butonuna tiklayarak  Forgot Password sayfasina gecis yapilabildigini Send Link butonuyla dogrular

  Scenario: TC_05 Test for the ability to navigate to the Register page.
    Then Kullanici Login sayfasinda Sing Up butonuna tiklayarak Register sayfasinda oldugunu Sign Up basligiyla gecis yaptigini dogrular


  Scenario: TC_06 Test for logging in with invalid data.
    When Kullanici Email alanina gecersiz bir email girer
    And Kullanici Şifre alanina gecersiz bir sifre girer
    And Sign In butonuna tiklar
    Then Kullanıcı geçersiz bilgilerle giriş yaptığı için uyarı mesajı alır ve doğrular
    When Kullanici Email alanini bos birakir
    And Sign In butonuna tiklar
    Then Kullanici Email alani bos biraktigi icin uyari mesaji alir ve dogrular
    When Kullanici Sifre alanini bos birakir
    And Sign In butonuna tiklar
    Then Kullanici Sifre alani bos biraktigi icin uyari mesaji alir ve dogrular



  Scenario: TC_07 Test for successful login with valid registered data.
    When  kullanici login sayfasinda gecerli email ve sifresiyle giris yapar
    Then Kullanici Dashboard sayfasina basarili bir sekilde giris yaptigini basarili giris yapildi mesajiyla dogrular
    And Kullanici ismini gorur ve Dashboard sayfasinda oldugunu dogrular
    And Kullanici logout butonuyla guvenli bir sekilde cikis yapar ve dogrular








      



