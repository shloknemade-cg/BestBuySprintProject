package com.parameters;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelWriter {
	public static void main(String[] args) throws IOException {
		File file = new File(
				"C:\\Users\\skiranne\\eclipse-workspace\\SprintProject\\src\\test\\resource\\ExcelData\\data1.xlsx");
		FileOutputStream fos = new FileOutputStream(file);
		// create workbook
		Workbook work = new XSSFWorkbook();

		// create sheet
		Sheet sheet = work.createSheet();
		Sheet sheet1 = work.createSheet("InvalidEmails");

		// create row & cell
		sheet.createRow(0);
		sheet.getRow(0).createCell(0)
				.setCellValue("//*[@id=\"portal-spoke\"]/div/div[1]/div/div/div/div/div/div/div[2]/div/div[1]/span");
		sheet.getRow(0).createCell(1).setCellValue("Bad");
		sheet.getRow(0).createCell(2).setCellValue("shlok@gmail.com");
		sheet1.createRow(0);
		sheet1.getRow(0).createCell(0).setCellValue("123.com");
		sheet.createRow(1);
		sheet.getRow(1).createCell(0)
				.setCellValue("//*[@id=\"portal-spoke\"]/div/div[1]/div/div/div/div/div/div/div[2]/div/div[2]/span");
		sheet.getRow(1).createCell(1).setCellValue("Poor");
		sheet.getRow(1).createCell(2).setCellValue("shlok@rediffmail.com");
		sheet1.createRow(1);
		sheet1.getRow(1).createCell(0).setCellValue("Tester says hello!!!");
		sheet.createRow(2);
		sheet.getRow(2).createCell(0)
				.setCellValue("//*[@id=\"portal-spoke\"]/div/div[1]/div/div/div/div/div/div/div[2]/div/div[3]/span");
		sheet.getRow(2).createCell(1).setCellValue("Average");
		sheet.createRow(3);
		sheet.getRow(3).createCell(0)
				.setCellValue("//*[@id=\"portal-spoke\"]/div/div[1]/div/div/div/div/div/div/div[2]/div/div[4]/span");
		sheet.getRow(3).createCell(1).setCellValue("Good");
		sheet.createRow(4);
		sheet.getRow(4).createCell(0)
				.setCellValue("//*[@id=\"portal-spoke\"]/div/div[1]/div/div/div/div/div/div/div[2]/div/div[5]/span");
		sheet.getRow(4).createCell(1).setCellValue("Excellent");

		work.write(fos);
		work.close();
	}
}
