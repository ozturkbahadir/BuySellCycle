Feature: US_038 Bir yönetici olarak siteye yeni bir ürün ekleyebilmek icin bir sayfanin olmasini istiyorum.

  Scenario: TC_01 Dashboard Side Bar'indan Add New Product sayfasina erisilebilme testi.

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    Then  Dashboard Sidebarda Product title'inin gorunurlugunu dogrular
    And   Dashboard Sidebar'da product'a tiklar
    Then  Add New Product gorunurlugunu dogrular
    And   Add New Product'a tiklar
    Then  Add New Product sayfasina erisildigini dogrular.



  Scenario Outline: TC_02 Add New Product sayfasinda(General Information, Related Product, Up Sale, Cross sale) bölümleri goruntulenmesi testi

    Given  admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When  admin "esra" hesabina giris yapar
    And  Dashboard Sidebar'da product'a tiklar
    And  Add New Product'a tiklar
    Then Sayfadaki "<Linkler>" gorunurlugunu dogrular
    Examples:
      |      Linkler               |
      |GENERAL INFORMATION         |
      |RELATED PRODUCT             |
      |UP SALE                     |
      |CROSS SALE                  |






  Scenario: TC_03 Product Information bölümünde Type secenekleri goruntulenmesi ve en az biri secilebilir olmasi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then Type Title'ın, checkboxların gorunurlugu ve aktifligini dogrular



  Scenario: TC_04 Product Information Bölümünde Name, Product SKU, Model Number, Category, Brand, Unit, Barcod Type, Minimum Order QTY, Max Order QTY, Tags(Comma Separated)
  Text Box'larinin gorunur olmasi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then  Text boxlarin gorunurlugunu dogrular


#Then Product Information bolumundeki "<TextBoxes>" gorunurlugunu kontrol eder.

# Examples:
   #|      TextBoxes      |
   #|NAME                 |
  # |PRODUCT SKU          |
   #|MODEL NUMBER         |
  # |CATEGORY             |
  # |BRAND                |
   #|BARCODE TYPE         |
  # |MAX ORDER QTY        |
  # |TAGS(COMMA SEPERATED)|






  Scenario: TC_05 Product Information Bölümünden Category ekleme sayfasina yonlendirme yapilma testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    When  Categori ekleme butonuna tiklar
    Then  CreateCategory sayfasinda oldugunu dogrular



  Scenario: TC_06 Product Information Bölümünden Brand ekleme sayfasina yonlendirme yapilma testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    When Brand ekleme butonuna tiklar
    Then CreateBrand sayfasinda oldugunu dogrular


  Scenario: TC_07 Product Information Bölümünden Unit ekleme sayfasina yonlendirme yapilma testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    When Unit ekleme butonuna tiklar
    Then CreateUnit sayfasinda oldugunu dogrular


  Scenario: TC_08  Eklenecek urun eger fiziksel bir urun ise urunun fiziksel bilgileri girilebilmeli.

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then Is physical Product? yazisinin goruntulendigini dogrular
    Then Is physical Product? checbox'inin aktif oldugunu dogrular
    Then Ilgili kutulara data girilebildigini dogrular



  Scenario: TC_09 Price Info And Stock bilgilerinin girilebildigi bir bolum olmasi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then Price Info And Stock title'ini dogrular


  Scenario: TC_10 Price Info And Stock bilgilerinin girilebildigi bölümdeki Selling price,Discount, Discount type, tax  boxların görünür ve işlevsel olmasi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then  Selling price,Discount, Discount type, tax  boxlarinin gorunurlugunu dogrular
    Then  Selling price,Discount, Discount type, tax  boxlarinin islevselligini dogrular


  Scenario: TC_11 Istenen bilgiler girilerek siteye bir urun eklemesi yapilabilmesi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    And   Zorunlu alanlara test data dosyasinda verilen datalari girer
    Then Is physical Product? checbox'inin aktif oldugunu dogrular
    Then Ilgili kutulara data girilebildigini dogrular
    When  Browse butonuna tiklar
    And   Upload New butonuna tiklar
    And   Browse files linkine tiklar ve fotografi yukler
    When  Done'a tiklar
    And   Select files butonuna tiklar
    And   Son yuklenen fotografa tiklar
    And   Add files butonuna tiklar
    When Cross sale linkine tiklar
    And İlgili urunu secer.
    And Cross sale Save & Publish butonuna tiklar










  Scenario: TC_12 Add New Product sayfasinda eklenecek urun icin iliskili urunlerin belirlenebilme testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    And   Zorunlu alanlara test data dosyasinda verilen datalari girer
    When Related products linkine tiklar
    And  baby play mat urununu secer
    Then Save & Publish butonuna tiklar




  Scenario: TC_13 Eklenenecek urun icin siteye gorsel yuklenebilmesi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When  admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then  Product Image Info yazisinin goruldugunu dogrular
    When  Browse butonuna tiklar
    And   Upload New butonuna tiklar
    And   Browse files linkine tiklar ve fotografi yukler
    When  Done'a tiklar
    And   Select files butonuna tiklar
    And   Son yuklenen fotografa tiklar
    And   Add files butonuna tiklar
    And   Zorunlu alanlara test data dosyasinda verilen datalari girer
    And  Save & Publish butonuna tiklar
    Then acilan sayfada eklenen urunun bulundugunu dogrular



  Scenario: TC_14  Add New Product sayfasinda eklenecek urun icin Up Sale urun secilebilme testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    And  Zorunlu alanlara test data dosyasinda verilen datalari girer
    When Up Sale linkine tiklar
    And ıstenilen urunu secer
    And Save & Publish butonuna tiklar




  Scenario: TC_15 Add New Product sayfasinda eklenecek urun icin Cross Sale urun secilebilme testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    And   Zorunlu alanlara test data dosyasinda verilen datalari girer
    When Cross sale linkine tiklar
    And İlgili urunu secer.
    And Save & Publish butonuna tiklar




  Scenario: TC_16 Add New Product sayfasinda Save & Publish ve Save butonlari gorunur ve aktif olmasi testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then Save & Publish ve Save butonlarinin gorunur oldugunu dogrular
    Then Save & Publish ve Save butonlarinin  aktifligini dogrular



  Scenario: TC_17 Tum alanları bos biraktiginda uyari mesaji alabilme testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    When  Zorunlu alanlarin birini bos birakir
    And Save & Publish butonuna tiklar
    Then  Bos birakilan zorunlu alanda uyari mesaji gorur


  Scenario: TC_18  Add New Product sayfasinda "Save After Fillup All General Information & Related Product, Up Sale, Cross Sale" uyari mesaji goruntulenebilme testi

    Given admin test data dosyasinda verilen "bscAdminUrl" sayfasina gider
    When admin "esra" hesabina giris yapar
    And   Dashboard Sidebar'da product'a tiklar
    And   Add New Product'a tiklar
    Then  Save After Fillup All General Information & Related Product, Up Sale, Cross Sale uyari mesajinin goruldugunu dogrular