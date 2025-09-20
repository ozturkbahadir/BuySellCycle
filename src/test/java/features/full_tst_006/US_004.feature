Feature:[US_004]As a user, I would like to be able to register on the site to take advantage of its functions

  @wip
  Scenario: [TC_01 -> US_004]Test to verify that the "Register" link is visible and clickable (active) on the Home Page top bar.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    Then  Register butonunun gorunur oldugunu ve tıklanabilir oldugunu dogrular.

  @wip
  Scenario:[TC_02 -> US_004]Test to verify that the relevant image and text are visible on the right section of the Register page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    Then  sayfanin sag bolumunde ilgili gorsel ve metnin gorunur oldugunu dogrular

  @wip
  Scenario:[TC_03 -> US_004]Test to verify that the "Sign Up" form is visible on the left section of the Register page.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    Then  sayfasinin sol bolumunde signUp formunun gorunur oldugunu dogrular

  @wip
  Scenario:[TC_04 -> US_004]Test to verify that the "Sign In" button is visible and clickable.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    Then  kullanici SignUp formunun altinda SignIn butonunun gorunur ve aktif olmdugunu dogrular

  @wip
  Scenario Outline:[TC_05 -> US_004]Test to verify that the required fields (First Name, Email or Phone, Password, Confirm Password) are visible in the "Sign Up" form.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    Then  kullanici SignUp formu icerisinde bos birakilamaz alanlarin "<requiredFields>" aktif oldugunu dogrular
    Examples:
      | requiredFields   |
      | First Name       |
      | Email or Phone   |
      | Password         |
      | Confirm Password |


  Scenario:[TC_06 -> US_004]Test to verify that a successful registration is completed when the "Sign Up" form is filled out with valid data.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "Email"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici gecerli test datalar girilerek signIn olabildigini Succesful mesajinin goruntuleyerek dogrular.


  @wip
  Scenario:[TC_07 -> US_004]Test to verify that registration is not allowed when the First Name field is left empty.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "EmptyFirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "Email"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici Firstname box'ı bos biraktiginda firstname zorunlu alan uyarı mesajını goruntuleyerek signIn olamadigini dogrular.

  @wip
  Scenario:[TC_08 -> US_004]Test to verify that registration is not allowed when the Email/Phone field is left empty.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "EmptyEmailPhone"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici EmailPhone box'i bos biraktiginda EmailPhone zorunlu alan uyarı mesajini goruntuleyerek signIn olamadigini dogrular.

  @wip
  Scenario:[TC_09 -> US_004]Test to verify that registration is not allowed when an email without "@" is entered in the Email/Phone field.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "EmailWithout@"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici EmailPhone @ icermeyen bir email girildiginde gecerli bir mail girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.

  @wip
  Scenario:[TC_10 -> US_004]Test to verify that registration is not allowed when an invalid entry like "gmail" is entered in the Email/Phone field.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "EmailWithoutGmail"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici EmailPhone'e gmail icermeyen bir email girildiginde gecerli bir mail girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.

## buradan atıcam

  Scenario:[TC_11 -> US_004]Test to verify that registration is not allowed when an email without ".com" is entered in the Email/Phone field.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "EmailWithout.com"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici EmailPhone'e .com icermeyen bir email girildiginde gecerli bir mail girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.


  Scenario:[TC_12 -> US_004]Test to verify that registration is not allowed when only a 6-digit phone number is entered in the Email/Phone field.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "MissingPhone"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici EmailPhone'e alti haneli bir Phone Number girildiginde minumum yedi karakter girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.


  Scenario:[TC_13 -> US_004]Test to verify that registration is not allowed when a 7-character invalid password is entered in the Password field.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "Email"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "PasswordIsSevenCharacter"i girer
    And   secilen box'ina TestData excelinden "ConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici Password'e yedi haneli bir Password girildiginde minumum sekiz karakterli bir password girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.


  Scenario:[TC_14 -> US_004]Test to verify that registration is not allowed when the Confirm Password field does not match the Password field.
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When  kullanici Register butonuna tiklar
    And   kullanici SigUp formunda firstName Box'a tıklar
    And   secilen box'ina TestData excelinden "FirstName"i girer
    And   secilen box'ina TestData excelinden "LastName"i girer
    And   secilen box'ina TestData excelinden "Email"i girer
    And   secilen box'ina TestData excelinden "ReferalCode"i girer
    And   secilen box'ina TestData excelinden "Password"i girer
    And   secilen box'ina TestData excelinden "MismatchedConfirmPassword"i girer
    And   SignUp butonuna tiklar.
    Then  kullanici ConfirmPassword'e Password ile uyusmayan bir confirmpassword girildiginde password  uyusmadi uyarı mesajini goruntuleyerek signIn olamadigini dogrular.

