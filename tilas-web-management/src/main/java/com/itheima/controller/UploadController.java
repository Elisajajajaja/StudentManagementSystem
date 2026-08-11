package com.itheima.controller;

import com.itheima.pojo.Result;
import com.itheima.utils.AliyunOSSOperator;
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
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("文件上传：{}", file.getOriginalFilename());
        //讲文件交给OSS
        String url = aliyunOSSOperator.upload(file.getBytes(),file.getOriginalFilename());
        log.info("文件上传url={}", url);
        return Result.success(url);
    }

/**
 * 本地存储方案,不推荐
    @PostMapping("/upload")
    public Result upload(String name,Integer age,MultipartFile file) throws IOException { //形参和前端名字一致就不需要@RequestParam注解,请求体数据格式以表单形式提交而不是json也不用加@RequestBody
        log.info("接收参数:{},{},{}",name,age,file);

        String originalFileName = file.getOriginalFilename();
        String newFileName = UUID.randomUUID().toString()+originalFileName.substring(originalFileName.lastIndexOf("."));
        //保存文件
        file.transferTo(new File("D:\\java\\JavaWeb\\images\\" + newFileName ));
        return Result.success();
    }
 **/
}
