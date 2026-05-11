package com.example.springboot03.bean;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * @author yanhao
 * @data
 */
@Data
@AllArgsConstructor
public class TeacherExportVO {
    /**
     * 老师姓名
     */
    @Excel(name = "老师姓名", width = 30, needMerge = true)
    private String name;

}
