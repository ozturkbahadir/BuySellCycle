
  Feature: US_002 He sees and clicks easy-access links on the top bar of the homepage.

    Scenario: TC01 To test the visibility and accessibility of the 'Track Your Order' link in the top navigation bar.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Track Your Order butonuna basar
      Then Track Your Order sayfasina gidildigini test eder

    Scenario: TC02 To test the visibility and accessibility of the 'Compare' link in the top navigation bar.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Compare butonuna basar
      Then Compare sayfasina gidildigini test eder

      Scenario: TC03 To test the visibility and accessibility of the 'Wishlist' link in the top navigation bar.

        Given kullanici test data dosyasinda verilen "bscUrl"e gider
        Then Wishlist tiklanilabilirligini test eder

    Scenario: TC04 To test the visibility and accessibility of the 'Cart' link in the top navigation bar.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Cart butonuna basar
      Then Cart sayfasina gidildigini test eder

    Scenario: TC05 To test the visibility and accessibility of the 'New User Zone' link in the top navigation bar.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When New User Zone butonuna basar
      Then New User Zone sayfasina gidildigini test eder

    Scenario: TC06 To test the visibility and accessibility of the 'Daily Deals' link in the top navigation bar.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Daily Deals butonuna basar
      Then Daily Deals sayfasina gidildigini test eder

    Scenario: TC07 To test the homepage refresh upon clicking the site logo located at the top left.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Ana sayfa uzerinde logoya tiklar
      Then Logoya tiklandiginda ana sayfaya gidildigini test eder

    Scenario: TC08 To test the visibility and functionality of the 'Search Text Box' on the homepage.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Ana sayfa uzerinde search box'a excel uzerinden aldigi datayi yazar ve aratir
      Then Arama sonucunda dogru urun bulunabildigini test eder



