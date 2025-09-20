Feature:  US_006 As a user, I want to be able to see all the categories on the site under the Categories heading.


  Scenario:TC01 Verifying Visibility of "All Categories" Dropdown in Home Page

    Given kullanici test data dosyasinda verilen "bscUrl"e gider
    And   allCategories butonunun gorunur oldugunu test eder.


  Scenario Outline:TC02 Verifying Visibility of All Specified Category Titles in "All Categories" Dropdown

    Given   kullanici test data dosyasinda verilen "bscUrl"e gider
    Given   kullanici allCategoriesButonuna tıklar.
    Then    allCategories dropdown basliklarinin "<allCategoriesBasliklar>" icerdigini dogrular.

    Examples:
      | allCategoriesBasliklar  |
      | Electronics             |
      | Fashion                 |
      | Baby                    |
      | Home&Furniture          |
      | Sport-Outdoor           |
      | Accessories             |
      | Beauty                  |
      | Book&stationery         |
      | Hobi&music              |
      | Supermarket             |
      | Auto, Garden, DIY Store |

  Scenario: TC03 Verifying Visibility of All Specified Category Titles in "Electronics" Option

    Given   kullanici test data dosyasinda verilen "bscUrl"e gider
    Given   kullanici allCategoriesButonuna tıklar.
    Then    acilan menude Electronics butonuna tıklar
    Then    acılan menu başliklarinda Telephone basliginin gorunur oldugunu dogrular
    Then    acılan menu başliklarinda TV & Picture & Sound basliginin gorunur oldugunu dogrular
    Then    acılan menu başliklarinda Photo & Camera basliginin gorunur oldugunu dogrular
    Then    acılan menu başliklarinda Computer & Tablet basliginin gorunur oldugunu dogrular
    Then    acılan menu başliklarinda Special for Players basliginin gorunur oldugunu dogrular
    Then    acılan menu başliklarinda Electronic Accessories basliginin gorunur oldugunu dogrular

  Scenario: TC04 Verifying enabling of the pages of Subcategories when clicked.

    Given   kullanici test data dosyasinda verilen "bscUrl"e gider
    Given   kullanici allCategoriesButonuna tıklar.
    Then    acilan menude Electronics butonuna tıklar
    And     acilan menude Mobile Phone butonuna tıklar
    And     acilan sayfada Mobile Phone yazisina erişilebildigini dogrular