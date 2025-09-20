Feature:[US_024] As a user, I would like to have an account page to see, change or delete the information I entered when I registered on the site

  Background:
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "elif" hesabina giris yapar


  Scenario: TC01  The visibility and activation of the 'My Account' menu confirm that the menu structure is functioning correctly
    Then kullanici sidebar kismindaki myAccount basliginin goruntulendigini dogrular

  Scenario: TC02 Updating the profile picture is to be tested to verify the file upload functionality
    When kullanici myaccount basligina tiklar
    When kullanici Browse kutusuna tiklar
    Then kullanici resmin yuklendigini dogrular

  Scenario: TC03 Visibility of the Basic Info fields is to be tested to ensure the necessary interface elements are present
    When kullanici myaccount basligina tiklar
    When kullanici firstname, lastname, emailAdres, phoneNumber, dateOfBirt textboxlarini goruntuler

  Scenario: TC04 Accuracy of displayed user information is to be tested to confirm correct data retrieval
    When kullanici myaccount basligina tiklar
    Then kullanici fırstname lastname emailAdres duzgun goruntulendigini dogrular

  Scenario: TC05 Updating profile information is to be tested to check if the form is editable
    Given kullanici myaccount basligina tiklar
    When kullanici firstname kutusuna tiklar isim yazar
    And kullanici lastname kutusuna tiklar soyisim yazar
    And kullanici Email Adres kutusuna tiklar email yazar
    And kullanici Phone Number kutusuna tiklar telefon numarasini  yazar
    And kullanici DateOfBirt kutusuna tiklar dogum tarihini ekler
    When kullanici UpdateNow kutusu tiklar ve editlemede hata olup olmadigi sonucunu dogrular