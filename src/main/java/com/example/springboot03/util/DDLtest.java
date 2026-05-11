package com.example.springboot03.util;

import java.text.Normalizer;

/**
 * @author yanhao
 * @data
 */
public class DDLtest {
    public static void main(String[] args) {
        String sql = " CREATE TABLE hive3.ods.s002_d_chnl_da (                                       \n" +
                "    chnl_id varchar COMMENT U&'\\6E20\\9053ID',                                  \n" +
                "    chnl_name varchar COMMENT U&'\\6E20\\9053\\540D\\79F0',                        \n" +
                "    chnl_cat varchar COMMENT U&'\\6E20\\9053\\7C7B\\578B',                         \n" +
                "    chnl_cls varchar COMMENT U&'\\6E20\\9053\\5206\\7C7B',                         \n" +
                "    chnl_desc varchar COMMENT U&'\\6E20\\9053\\5206\\7C7B\\63CF\\8FF0',              \n" +
                "    chnl_name_or varchar COMMENT U&'\\6E20\\9053\\540D\\79F0\\8865\\5145\\8BF4\\660E', \n" +
                "    chnl_cls_name varchar COMMENT '',                                          \n" +
                "    circ_cls varchar COMMENT '',                                               \n" +
                "    chnl_cls_kh varchar COMMENT ''                                             \n" +
                " )                                                                             \n" +
                " COMMENT U&'\\8BB0\\5F55\\6E20\\9053\\4FE1\\606F'                                    \n" +
                " WITH (                                                                        \n" +
                "    format = 'TEXTFILE',                                                       \n" +
                "    textfile_field_separator = U&'\\001F'                                       \n" +
                " )";




        String s = normalizeUnicode("\u6E20");

        System.out.println("---" + s);

    }

    public static String normalizeUnicode(String aa) {
        return Normalizer.normalize(aa, Normalizer.Form.NFKC);
    }
}
