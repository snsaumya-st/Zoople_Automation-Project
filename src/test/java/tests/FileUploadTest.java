package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.FileUploadPage;

public class FileUploadTest extends  BaseTest{

	@Test
	public void uploadFiles() {
		
		FileUploadPage chooseFile1 = new FileUploadPage(driver, wait);
		
		chooseFile1.fileUpload1("C:\\Users\\HP\\Desktop\\2026\\Fileupload2.txt");
		chooseFile1.fileUpload2("C:\\Users\\HP\\Desktop\\2026\\FileUploadPage1.docx");
		
		String uploadedValue = chooseFile1.getUploadedFileName();
		Assert.assertTrue(uploadedValue.contains("Fileupload2.txt"), "File was not uploaded");
	}
}
