package com.hyl.controller;


import com.hyl.pojo.Result;
import com.hyl.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    //注入阿里云OSS工具类
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    //接收上传的文件
    //本地保存文件
    /*@PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("接收参数{}，{}，{}", name, age, file);
        //获取文件名
        String fileName = file.getOriginalFilename();
        //保证文件名唯一
        String extension = fileName.substring(fileName.lastIndexOf("."));
        String newfileName = UUID.randomUUID().toString() + extension;

        //本地保存文件
        file.transferTo(new File("D:/image/" + newfileName));
        return Result.success();*/

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传：{}", file.getOriginalFilename());
        //交给阿里云OSS保存
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传成功：{}", url);
        return Result.success(url);

    }
}
