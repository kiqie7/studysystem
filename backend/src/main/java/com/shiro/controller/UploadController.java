package com.shiro.controller;

import com.shiro.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        log.info("文件上传: {}", file.getOriginalFilename());

        // 获取原始文件名后缀
        String originalFilename = file.getOriginalFilename();
        String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));

        // 生成唯一文件名
        String newFileName = UUID.randomUUID().toString() + suffix;

        // 保存到本地目录
        String dirPath = System.getProperty("user.dir") + "/uploads/";
        File dir = new File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        file.transferTo(new File(dirPath + newFileName));

        // 返回文件访问URL
        String url = "http://localhost:8080/uploads/" + newFileName;
        return Result.success(url);
    }
}
