package com.example.springboot03.bean;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author yanhao
 * @data
 */
@Data
@AllArgsConstructor
public class UserExportVO implements Serializable {

    @Excel(name = "姓名", width = 15)
    private String realName;

    @Excel(name = "性别", replace = {"男_1", "女_2"}, suffix = "生")
    private Integer sex;

    @Excel(name = "出生日期", format = "yyyy-MM-dd", width = 15)
    private Date birthday;

    @Excel(name = "手机号码", width = 20)
    private String phone;

    @Excel(name = "邮箱", width = 20)
    private String email;

    // type =2 该字段类型为图片 imageType=1：从file读取；imageType=2：从数据库中读取；默认是文件，同样导入也是一样的。
    @Excel(name = "头像地址", type = 2, imageType = 1, width = 40, height = 40)
    private String avatar;

//    @Excel(name = "公司LOGO", type = 2, imageType = 2, width = 40, height = 40)
//    private byte[] avatar;

    @Excel(name = "描述", width = 20)
    private String remark;
}
