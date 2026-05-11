package com.example.springboot03.bean;

import cn.afterturn.easypoi.excel.annotation.Excel;
import cn.afterturn.easypoi.excel.annotation.ExcelCollection;
import cn.afterturn.easypoi.excel.annotation.ExcelEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author yanhao
 * @data
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseExportVO {
    /**
     * 课程名称
     */
    @Excel(name = "课程名称", width = 25, needMerge = true)
    private String name;

    // @ExcelEntity 表示一个继续深入导出的实体,但他没有太多的实际意义,只是告诉系统这个对象里面同样有导出的字段
    @ExcelEntity
    private TeacherExportVO teachers;

    // @ExcelCollection 表示一个集合,主要针对一对多的导出,比如一个老师对应多个科目,科目就可以用集合表示
    @ExcelCollection(name = "学生")
    private List<StudentExportVO> students;
}
