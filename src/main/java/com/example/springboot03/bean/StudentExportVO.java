package com.example.springboot03.bean;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author yanhao
 * @data
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentExportVO {
    private String id;
    /**
     * 学生姓名
     */
    @Excel(name = "学生姓名", width = 30)
    private String name;
    /**
     * 学生性别
     */
    @Excel(name = "学生性别", replace = {"男_1", "女_0"}, suffix = "生")
    private int sex;

    @Excel(name = "出生日期", databaseFormat = "yyyyMMddHHmmss", format = "yyyy-MM-dd", width = 20)
    private Date birthday;
}
