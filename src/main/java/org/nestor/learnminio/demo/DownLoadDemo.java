package org.nestor.learnminio.demo;

import io.minio.DownloadObjectArgs;
import io.minio.MinioClient;

public class DownLoadDemo {
    public static void main(String[] args) {
        // Create a minioClient with the MinIO server playground, its access key and secret key.
        MinioClient minioClient =
                MinioClient.builder()
                        .endpoint("http://localhost:9000")
                        .credentials("minioadmin", "minioadmin")
                        .build();
        // Download object given the bucket, object name and output file name
        try {
            minioClient.downloadObject(
                    DownloadObjectArgs.builder()
                            .bucket("tulingmall")
                            .object("蔗糖提取工业流程图-2015.png")
                            .filename("蔗糖提取工业流程图.png")
                            .build());
            System.out.println("下载成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}