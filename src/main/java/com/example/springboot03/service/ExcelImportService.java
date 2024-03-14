package com.example.springboot03.service;

import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;

/**
 * @author yanhao
 * @data 2024/3/14
 */
@Service
public class ExcelImportService {
    public void importExcel(MultipartFile file) throws IOException {
        Workbook workbook = WorkbookFactory.create(file.getInputStream());
        Sheet sheet = workbook.getSheetAt(0); // 假设导入的是第一个工作表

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
    }
}
