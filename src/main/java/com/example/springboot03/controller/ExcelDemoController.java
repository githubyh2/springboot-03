package com.example.springboot03.controller;

import cn.afterturn.easypoi.excel.entity.ExportParams;
import com.example.springboot03.bean.CourseExportVO;
import com.example.springboot03.bean.StudentExportVO;
import com.example.springboot03.bean.TeacherExportVO;
import com.example.springboot03.bean.UserExportVO;
import com.example.springboot03.util.ExcelUtil;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author yanhao
 * @data
 */
@RestController
@RequestMapping("/excel")
public class ExcelDemoController {

    @GetMapping("/exportExcel")
    public void export(HttpServletResponse response) {
        //查询要导出的数据
        // List<UserExportVO> users = userService.getUserExportList();
        // 模拟数据
        List<UserExportVO> users = new ArrayList<>();
        users.add(new UserExportVO("悟纤", 1, new Date(), "18688888888", "1688@qq.com", "/tempFilePath/11.png", "公众号SpringBoot"));
        users.add(new UserExportVO("师傅", 1, new Date(), "18666666666", "1888@qq.com", "/tempFilePath/11.png", "公众号SpringBoot"));
        ExcelUtil.exportExcelX(users, "测试导出表", "sheet1", UserExportVO.class, "测试导出表.xlsx", response);
    }

    @GetMapping("/exportExcel1")
    public void exportExcel1(HttpServletResponse response) throws IOException {
        //查询要导出的数据
        // List<UserExportVO> users = userService.getUserExportList();
        // ==========   模拟数据
        //1. 学生数据
        List<StudentExportVO> students1 = new ArrayList<>();
        students1.add(new StudentExportVO("001", "悟纤", 1, new Date()));
        students1.add(new StudentExportVO("002", "刘亦菲", 0, new Date()));
        students1.add(new StudentExportVO("003", "赵丽颖", 0, new Date()));
        List<StudentExportVO> students2 = new ArrayList<>();
        students2.add(new StudentExportVO("001", "刘诗诗", 1, new Date()));
        students2.add(new StudentExportVO("002", "迪丽热巴", 0, new Date()));
        students2.add(new StudentExportVO("003", "杨幂", 0, new Date()));

        //2.老师数据.
        TeacherExportVO teacher1 = new TeacherExportVO("林老师");
        TeacherExportVO teacher2 = new TeacherExportVO("王老师");

        //3.课程数据以及关联数据.
        List<CourseExportVO> courseList = new ArrayList<>();
        courseList.add(new CourseExportVO("数学", teacher1, students1));
        courseList.add(new CourseExportVO("语文", teacher2, students2));

        ExcelUtil.exportExcelX(courseList, "学生数据表", "sheet1", CourseExportVO.class, "测试导出表2.xlsx", response);
    }


    @GetMapping("/exportExcel2")
    public void exportExcel2(HttpServletResponse response) throws IOException {
        //多sheet对list对象
        List<Map<String, Object>> exportParamList = Lists.newArrayList();

        // 模拟数据
        List<UserExportVO> users = new ArrayList<>();
        users.add(new UserExportVO("悟纤", 1, new Date(), "18688888888", "1688@qq.com", null, "公众号SpringBoot"));
        users.add(new UserExportVO("师傅", 1, new Date(), "18666666666", "1888@qq.com", null, "公众号SpringBoot"));

        Map<String, Object> sheetMap = Maps.newHashMap();
        sheetMap.put("title", new ExportParams("用户数据", "用户信息"));
        sheetMap.put("entity", UserExportVO.class);
        sheetMap.put("data", users);
        exportParamList.add(sheetMap);

        // ==========   模拟数据
        // 1. 学生数据
        List<StudentExportVO> students1 = new ArrayList<>();
        students1.add(new StudentExportVO("001", "悟纤", 1, new Date()));
        students1.add(new StudentExportVO("002", "刘亦菲", 0, new Date()));
        students1.add(new StudentExportVO("003", "赵丽颖", 0, new Date()));
        List<StudentExportVO> students2 = new ArrayList<>();
        students2.add(new StudentExportVO("001", "刘诗诗", 1, new Date()));
        students2.add(new StudentExportVO("002", "迪丽热巴", 0, new Date()));
        students2.add(new StudentExportVO("003", "杨幂", 0, new Date()));
        //2.老师数据.
        TeacherExportVO teacher1 = new TeacherExportVO("林老师");
        TeacherExportVO teacher2 = new TeacherExportVO("王老师");
        //3.课程数据以及关联数据.
        List<CourseExportVO> courseList = new ArrayList<>();
        courseList.add(new CourseExportVO("数学", teacher1, students1));
        courseList.add(new CourseExportVO("语文", teacher2, students2));
        sheetMap = Maps.newHashMap();
        sheetMap.put("title", new ExportParams("学生数据", "学生课程表"));
        sheetMap.put("entity", CourseExportVO.class);
        sheetMap.put("data", courseList);
        exportParamList.add(sheetMap);
        ExcelUtil.exportExcel(exportParamList, "数据汇总导出.xlsx", response);
    }
}
