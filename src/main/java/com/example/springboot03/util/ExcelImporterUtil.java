package com.example.springboot03.util;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

/**
 * @author yanhao
 * @data 2024/3/13
 * 读取 excel 文件中的内容
 */
public class ExcelImporterUtil {
    public static void main(String[] args) {

        try {
//            FileInputStream fis = new FileInputStream("path/to/your/excel/file.xlsx"); // 替换为你的 Excel 文件路径
            FileInputStream fis = new FileInputStream("C:\\Users\\86183\\Desktop\\测试导入表格文件.xlsx");
            Workbook workbook = WorkbookFactory.create(fis);
            Sheet sheet = workbook.getSheetAt(0); // 假设我们处理第一个工作表

            DecimalFormat df = new DecimalFormat("0"); // 格式化为非科学计数法
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd"); // 定义日期格式

            for (Row row : sheet) {
                for (Cell cell : row) {
                    switch (cell.getCellType()) {
                        case STRING:
                            System.out.printf("%-15s", cell.getStringCellValue());
                            break;
                        case NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                System.out.printf("%-15s", sdf.format(cell.getDateCellValue()));
                            } else {
                                System.out.printf("%-15s", df.format(cell.getNumericCellValue()));
                            }
                            break;
                        // 其他类型的单元格可以根据需要添加处理逻辑
                        case BOOLEAN:
                            System.out.printf("%-15s", cell.getBooleanCellValue());
                            break;
                        default:
                            System.out.print("\t");
                    }
                }
                System.out.println();
            }

            workbook.close();
            fis.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.println("File not found.");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error reading the file.");
        }


        /*
        try (FileInputStream fis = new FileInputStream("c:\\Users\\86183\\Desktop\\测试导入表格文件.xlsx");
             Workbook workbook = WorkbookFactory.create(fis)) {

            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                Sheet sheet = workbook.getSheetAt(i);
                System.out.println("Sheet: " + sheet.getSheetName());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd"); // 定义日期格式

                for (Row row : sheet) {
                    for (Cell cell : row) {
                        switch (cell.getCellType()) {
                            case STRING:
                                System.out.printf("%-15s", cell.getStringCellValue()); // 格式化输出字符串
                                break;
                            case NUMERIC:
                                if (DateUtil.isCellDateFormatted(cell)) {
                                    System.out.printf("%-15s", sdf.format(cell.getDateCellValue())); // 使用日期格式化
                                } else {
                                    System.out.printf("%-15s", cell.getNumericCellValue());
                                }
                                break;
                            case BOOLEAN:
                                System.out.printf("%-15s", cell.getBooleanCellValue());
                                break;
                            default:
                                System.out.print("\t");
                        }
                    }
                    System.out.println();
                }
                System.out.println(); // 分隔每个 sheet 页的内容
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error reading the Excel file.");
        }

        */
    }
}

