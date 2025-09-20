package utils;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class CreateTestDataExcel {
	public static void main(String[] args) {
		Workbook workbook = new XSSFWorkbook();

		// Sheet1: Kullanıcı Bilgileri
		Sheet sheet1 = workbook.createSheet("Sheet1");
		Object[][] userData = {
				{"Kullanıcı Adı", "Şifre", "Yetki Seviyesi"},
				{"admin", "admin123", "Yüksek"},
				{"test_user", "test@123", "Orta"},
				{"guest", "guest123", "Düşük"}
		};
		populateSheet(sheet1, userData);

		// Sheet2: Ürün Bilgileri
		Sheet sheet2 = workbook.createSheet("Sheet2");
		Object[][] productData = {
				{"Ürün Adı", "Fiyat", "Stok Durumu"},
				{"Telefon", 5000, "Var"},
				{"Laptop", 10000, "Yok"},
				{"Tablet", 3000, "Var"}
		};
		populateSheet(sheet2, productData);

		// Sheet3: Customer Bilgileri
		Sheet sheet3 = workbook.createSheet("Kullanıcı Info");
		Object[][] customerData = {
				{"Kullanıcı Adı", "Şifre"},
				{"customer.ahmet@gmail.com", "Bsc.0425"},
				{"customer.anil@gmail.com", "Bsc.0425"},
				{"customer.bahadir@gmail.com", "Bsc.0425"},
				{"customer.bahadiroz@gmail.com", "Bsc.0425"},
				{"customer.ceren@gmail.com", "Bsc.0425"},
				{"customer.elif@gmail.com", "Bsc.0425"},
				{"customer.esra@gmail.com", "Bsc.0425"},
				{"customer.ipek@gmail.com", "Bsc.0425"},
				{"customer.neslihan@gmail.com", "Bsc.0425"},
				{"customer.sema@gmail.com", "Bsc.0425"},
				{"customer.serat@gmail.com", "Bsc.0425"}
		};
		populateSheet(sheet3, customerData);

		// Sheet4: Admin Bilgileri
		Sheet sheet4 = workbook.createSheet("Admin Info");
		Object[][] adminData = {
				{"Kullanıcı Adı", "Şifre"},
				{"admin.ahmet@buysellcycle.com", "Bsc.0425"},
				{"admin.anil@buysellcycle.com", "Bsc.0425"},
				{"admin.bahadir@buysellcycle.com", "Bsc.0425"},
				{"admin.bahadiroz@buysellcycle.com", "Bsc.0425"},
				{"admin.ceren@buysellcycle.com", "Bsc.0425"},
				{"admin.elif@buysellcycle.com", "Bsc.0425"},
				{"admin.esra@buysellcycle.com", "Bsc.0425"},
				{"admin.ipek@buysellcycle.com", "Bsc.0425"},
				{"admin.neslihan@buysellcycle.com", "Bsc.0425"},
				{"admin.sema@buysellcycle.com", "Bsc.0425"},
				{"admin.serat@buysellcycle.com", "Bsc.0425"}
		};
		populateSheet(sheet4, adminData);

		// Sheet: US003 dataları
		Sheet us003 = workbook.createSheet("US_003");
		Object[][] us03Data = {
				{"Valid Order Tracking Number","Invalid Order Tracking Number"},
				{"20250410000029","2025041aaaaaaa"},
				{"20250410000025","AAAAAAAAAAAAAA"},
				{"20250409000022","ADCSASD9000022"},
				{"20250409000021","adadas00033300"},
				{"20250409000020","00000000000000"},
		};
		populateSheet(us003, us03Data);

		// Sheet: US030 dataları
		Sheet us030 = workbook.createSheet("US_030");
		Object[][] us030Data = {
				{"MyWishlistPageUrl","https://qa.buysellcycle.com/my-wishlist"},

		};
		populateSheet(us030, us030Data);

		// Sheet: US022 dataları
		Sheet us022 = workbook.createSheet("US_022");
		Object[][] us022Data = {
				{"Valid Coupon Code","Invalid Coupon Code"},
				{"SMARTTV250","GECERSİZ100"},
				{"GALAXYS24","INVALIDCOUPON"},
				{"KARGO","XYZ1555"},
				{"BEDAVA250","ABC3550"},
				{"ELECTRONICS150","145533"},
				{"LUMBER100","34266FF"}
		};
		populateSheet(us022, us022Data);

		Sheet us024 = workbook.createSheet("US_024");
		Object[][] us24Data = {
				{"Elif Merve","Demirci Kavlak"},
				{"Elif_____?","Demirci________?"},
				{"customer.elif@gmail.com","+905556566565"},
				{"customer.elif@gmail.com_1","+905556566565abc"},
				{"11/15/1999","13/15/1999"},
				{"yazıdeneme", "........"},
				{"Bsc.0425","newPasword1"},
				{"252525","streetAdresdeneme"},
				{"Turkey","Ankara"},
				{"Beypazarı","adresDenemeYazısı"},
				{"Japan","Fukushima"},
				{"Sukagawa"},
		};
		populateSheet(us024, us24Data);



		// Sheet: US002 dataları
		Sheet US_002 = workbook.createSheet("US_002");
		Object[][] US_002Datalari = {
				{"SearchBoxData"},
				{"iPhone"},
				{"H&M"},
				{"Asus"}
		};
		populateSheet(US_002, US_002Datalari);

		Sheet us034 = workbook.createSheet("US_034");
		Object[][] us034Data = {
				{"Invalid E-mail","Invalid Password"},
				{"furkan.bahceci@gmail.coma","Yanlisifre123"},

		};
		populateSheet(us034, us034Data);

		// Sheet: US038 dataları
		Sheet us038 = workbook.createSheet("US_038");
		Object[][] us038Data = {
				{"Data Name","Value"},
				{"Name","Baby Walkers"},
				{"Category","Baby Toys"},
				{"Unit","Select Unit"},
				{"Minimum Order","1"},
				{"Tags","Baby walker"},
				{"Selling Price","125"},
		};
		populateSheet(us038, us038Data);

		// Sheet: US004 dataları
		Sheet us004 = workbook.createSheet("US_004");
		Object[][] us004Data = {
				{"dataName","value"},
				{"FirstName","Amelie"},
				{"EmptyFirstName",""},
				{"LastName","Poulain"},
				{"Email","amelie@gmail.com"},
				{"EmptyEmailPhone",""},
				{"EmailWithout@","ameliegmail.com"},
				{"EmailWithout.com","@gmail"},
				{"EmailWithoutGmail","amelie@.com"},
				{"Phone","05558887496"},
				{"MissingPhone","055588"},
				{"ReferalCode",""},
				{"Password","Amelie123*"},
				{"PasswordIsSevenCharacter","Amelie*"},
				{"ConfirmPassword","Amelie123*"},
				{"ConfirmPasswordIsSevenCharacter","Amelie*"},
				{"MismatchedConfirmPassword","amelie12"},
		};
		populateSheet(us004, us004Data);

		// Sheet3: US_005 GecersizDatalari
		Sheet us005 = workbook.createSheet("Gecersiz Kullanici Info");
		Object[][] gecersizCustomerData = {
				{"Gecersiz Kullanici Info", "Şifre"},
				{"customer.nes123333.com", "Bsc.0777425"},
				{" ", "Bsc.0425"},
				{"customer.neslihan@gmail.com", " "},
		};
		populateSheet(us005, gecersizCustomerData);
		// Sheet: US033 dataları
		Sheet US_033 = workbook.createSheet("US_033");
		Object[][] US_033Datalari = {
				{"ValidCouponu","InvalidCoupon"},
				{"WISE123COUPON","INVALIDCOUPON"},
				{"ShiptoInformation","Çankaya Mahallesi Lale Sokak Cengacer Apartmanı 65/6"}
		};
		populateSheet(US_033, US_033Datalari);

		// Excel dosyası olarak kaydet
		try (FileOutputStream fos = new FileOutputStream("src/test/resources/TestData.xlsx")) {
			workbook.write(fos);
			System.out.println("Excel dosyası başarıyla oluşturuldu: TestData.xlsx");
		} catch (IOException e) {
			System.err.println("Excel dosyası oluşturulurken hata meydana geldi: " + e.getMessage());
		}


		// Excel dosyasını kaydet
		try (FileOutputStream fos = new FileOutputStream("src/test/resources/TestData.xlsx")) {
			workbook.write(fos);
			System.out.println("Excel dosyası başarıyla oluşturuldu: TestData.xlsx");
		} catch (IOException e) {
			System.err.println("Excel dosyası oluşturulurken hata meydana geldi: " + e.getMessage());
		}


	}

	private static void populateSheet(Sheet sheet, Object[][] data) {
		int rowCount = 0;
		for (Object[] rowData : data) {
			Row row = sheet.createRow(rowCount++);
			int columnCount = 0;
			for (Object field : rowData) {
				Cell cell = row.createCell(columnCount++);
				if (field instanceof String) {
					cell.setCellValue((String) field);
				} else if (field instanceof Integer) {
					cell.setCellValue((Integer) field);
				}
			}
		}
	}
}
