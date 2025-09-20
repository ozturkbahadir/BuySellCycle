Feature: Sisteme login olmus bir kullanici olarak siteden logout olabilmek istiyorum

  Scenario: Ana sayfada Logout linkinin görünür olması testi

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "esra" hesabina giris yapar
    Then ana sayfada logout linkinin gorunurlugunu dogrular


  Scenario: Ana sayfadaki Logout linkine tiklayinca hesaptan cikis yapilabilme testi

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "esra" hesabina giris yapar
    And Logout linkine tıklar
    Then Cikis yapabildigini dogrular



  Scenario: Dashboard Side Bar'da Logout linki gorunur ve aktif olması testi

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici "esra" hesabina giris yapar
    And Sidebarda logout butonunun oldugunu dogrular
    Then Sidebardaki logout butonunun aktif oldugunu dogrular


  Scenario: Dashboard Side Bar'daki Logout linkine tiklaninca hesaptan cikis yapilabilmesi testi

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "esra" hesabina giris yapar
    And  sidebarda bulunan logout butonuna tiklar
    Then Cikis yapabildiğini dogrular