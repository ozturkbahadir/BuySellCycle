
Feature: [US_025] As a registered user, I would like to have a page where I can create a referral code and perform related actions.

  Background:
    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    When kullanici "elif" hesabina giris yapar

  Scenario: TC01 Visibility and activeness of the Referral menu are to be tested to ensure the menu structure functions properly
    Given Kullanici sidebar kisminda bulunan Referral basliginin grountuledigini dogrular

  Scenario: TC02 Visibility of the My referral code and User List sections on the Referral page is to be tested to confirm all page elements are fully loaded
    Given Kullanici Referral basligina tiklar
    When Kullanici My referral code baslıgini goruntuler
    When Kullanici User list baslıgını goruntuler

  Scenario: TC03 Display of the referral code as user-specific is to be tested to verify that the correct data is retrieved
    Given Kullanici Referral basligina tiklar
    When Kullanici code textBox icersindeki kodu kopyalar

  Scenario: TC04 Ability to copy the referral code is to be tested to ensure the sharing functionality works
    Given Kullanici Referral basligina tiklar
    When Kullanici code textBox icersindeki kodu kopyalar ve kopyalandigini dogrular

  Scenario: TC05 The correct functioning of the User List tests both the complete listing of referral users and the visibility of the empty list
    Given Kullanici Referral basligina tiklar
    When Kullanici User List kısmındaki basliklari listeler
    Then Kullanici Empty List kisminin var oldugunu test eder