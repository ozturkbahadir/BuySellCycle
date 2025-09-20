Feature:As a user, I would like to have a footer section to view useful links and site access.

  Scenario:This test verifies that users can interact with advanced features in the footer including newsletter subscription.

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When Footer bölümüne dogru ekran asagı kaydırılır
    Then Kullanici bir e-mail girer
    Then Subscribe butonuna tıklar
    Then Subscribe successfully! Thanks For Subscribe message seem. yazısı cıkar.

    Scenario: This test ensures that the copyright notice is displayed correctly in the footer section on the homepage.
    It verifies that the content and format match the expected legal footer statement.

      Given kullanici test data dosyasinda verilen "bscUrl"e gider
      When Footer bölümüne dogru ekran asagı kaydırılır
      Then Copyright yazısının oldugunu test eder.

      Scenario: This test verifies that the user can click the google and apple play store icon.
        When kullanici test data dosyasinda verilen "bscUrl"e gider
        Given Footer bölümüne dogru ekran asagı kaydırılır
        Then Apple ve Google play store iconlarının görünür oldugunu test eder.
        Then Apple ve Google play store iconlarına tıklar.


        Scenario: This test verifies that all the social media footer sites clickable and functional.
          When kullanici test data dosyasinda verilen "bscUrl"e gider
          Given Footer bölümüne dogru ekran asagı kaydırılır
          Then Sosyal medya iconlarının görünür oldugunu test eder.
          Then Sosyal medya iconları tıklanabilir durumdadır.


