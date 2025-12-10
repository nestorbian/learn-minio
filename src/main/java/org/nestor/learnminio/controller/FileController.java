package org.nestor.learnminio.controller;

import com.pig4cloud.plugin.oss.service.OssTemplate;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.services.s3.model.Bucket;
import software.amazon.awssdk.services.s3.model.HeadObjectResponse;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 测试oss-spring-boot-starter
 *
 * @author : Nestor.Bian
 * @date : 2025/12/7 22:20
 * @since : 1.0
 */
@RestController
@RequestMapping("/file")
public class FileController {

    @Autowired
    private OssTemplate ossTemplate;

    @GetMapping({"/bucket"})
    public List<String> getBuckets() {
        return this.ossTemplate.getAllBuckets().stream().map(Bucket::name).collect(Collectors.toList());
    }

    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) throws IOException {
        String objectName = UUID.randomUUID() +
                Objects.requireNonNull(file.getOriginalFilename()).substring(file.getOriginalFilename().lastIndexOf(
                        "."));
        // TODO 直接使用报错file.getInputStream()，临时解决：封装成ByteArrayInputStream
        ossTemplate.putObject("test", objectName, file.getContentType(), new ByteArrayInputStream(file.getBytes()));
        // try (final InputStream inputStream = file.getInputStream()) {
        //     ossTemplate.putObject("test", objectName, inputStream, file.getSize(), file.getContentType());
        // }
        return objectName;
    }

    @GetMapping("/download")
    public void download(@RequestParam String objectName, HttpServletResponse response) throws IOException {
        try (InputStream in = ossTemplate.getObject("test", objectName)) {
            final HeadObjectResponse objectInfo = ossTemplate.getObjectInfo("test", objectName);
            response.setContentType(objectInfo.contentType());
            response.setHeader("Content-Disposition", "attachment;filename=" +
                    URLEncoder.encode(objectName, "UTF-8"));
            IOUtils.copy(in, response.getOutputStream());
        }
    }
}