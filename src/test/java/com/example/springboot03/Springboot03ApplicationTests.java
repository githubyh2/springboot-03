package com.example.springboot03;

import com.example.springboot03.util.AESUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class Springboot03ApplicationTests {

    @Autowired
    JavaMailSender javaMailSender;

    @Test
    public void emailTest() {
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom("18334783795@qq.com");
        mailMessage.setTo("18334783795@qq.com");
        mailMessage.setSubject("主题，邮件测试");
        mailMessage.setText("我是一份邮件！！！");

        javaMailSender.send(mailMessage);
    }

    @Test
    public void contextLoads() {
        System.out.println("git test----4-");
        // master分支增加
        System.out.println("master ----");

        System.out.println("test---分支增加");
        System.out.println("2023//11/27-master");
        System.out.println("2023//11/27");
        System.out.println("2023/11/28---dev分支增加");
    }

    /**
     * 测试AES加解密算法的使用
     *
     * @throws Exception
     */
    @org.junit.Test
    public void TestAES() throws Exception {
        String hello = AESUtils.encrypt("hello");
        log.info("AES加密后的数据是：" + hello);  // O4bJQiAVEW4zzR8l/z2uSA==

//        String decrypt = AESUtils.decrypt("O4bJQiAVEW4zzR8l/z2uSA==");
//        log.info("AES解密后的数据是：" + decrypt);
    }

    @Value("${AES.SECRET_KEY}")
    private String value;

    @org.junit.Test
    public void getValue() {
        System.out.println("---" + value);
    }


    @Test
    public void genJwt() {
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", 1);
        claims.put("username", "Tom");

        String jwt = Jwts.builder()
                .setClaims(claims) //自定义内容(载荷)
                .signWith(SignatureAlgorithm.HS256, "itheima") //签名算法
                .setExpiration(new Date(System.currentTimeMillis() + 60 * 1000)) //有效期
                .compact();

        System.out.println(jwt);
    }

    @Test
    public void parseJwt() {
        Claims claims = Jwts.parser()
                .setSigningKey("itheima")//指定签名密钥（必须保证和生成令牌时使用相同的签名密钥）
                .parseClaimsJws("eyJhbGciOiJIUzI1NiJ9.eyJpZCI6MSwiZXhwIjoxNzEwMjk4NTI1LCJ1c2VybmFtZSI6IlRvbSJ9.kvMm9Ybkewy-ooFQxnd64hii4ulh1Di8dyt5mGoEEVs")
                .getBody();

        System.out.println(claims);
    }


}
