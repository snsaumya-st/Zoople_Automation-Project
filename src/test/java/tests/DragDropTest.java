package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DragDropPage;



public class DragDropTest extends BaseTest{

	@Test
	public void DragDropAct() {
		DragDropPage page = new DragDropPage(driver,wait);
		page.dragAndDrop();
		
		
		String dropped = page.getDroppedMsg();
		Assert.assertEquals(dropped, "Dropped!", "Did not drop correctly");
	}
}
