package com.sky.utils;

import com.aliyun.oss.*;
import com.aliyun.oss.common.auth.CredentialsProviderFactory;
import com.aliyun.oss.common.auth.EnvironmentVariableCredentialsProvider;
import com.aliyun.oss.common.comm.SignVersion;
import com.aliyun.oss.model.PutObjectRequest;
import com.aliyun.oss.model.PutObjectResult;
import com.sky.properties.AliOssProperties;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

@Component
public class AliOssOperator {
	private final AliOssProperties aliOssProperties;
	public AliOssOperator(AliOssProperties aliOssProperties) {
		this.aliOssProperties = aliOssProperties;
	}

	// 生成文件目录和文件名
	public String createFileName(String originalFilename) {
		String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
		String dir = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy/MM"));
		return dir + "/" + UUID.randomUUID() + suffix;
	}

	// 上传文件到阿里云OSS
	public String upload(String fileName, InputStream inputStream) throws Exception {
		String endpoint = aliOssProperties.getEndpoint();
		String bucketName = aliOssProperties.getBucketName();
		String region = aliOssProperties.getRegion();

		if (endpoint == null || bucketName == null || region == null) {
			throw new IllegalArgumentException("阿里云OSS配置未正确加载！请检查 application.yml 中的 aliyun.oss 配置");
		}

		EnvironmentVariableCredentialsProvider credentialsProvider = CredentialsProviderFactory.newEnvironmentVariableCredentialsProvider();
		ClientBuilderConfiguration clientBuilderConfiguration = new ClientBuilderConfiguration();
		clientBuilderConfiguration.setSignatureVersion(SignVersion.V4);
		OSS ossClient = OSSClientBuilder.create()
				.endpoint(endpoint)
				.credentialsProvider(credentialsProvider)
				.clientConfiguration(clientBuilderConfiguration)
				.region(region)
				.build();

		try {
			// 创建PutObjectRequest对象
			PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, fileName, inputStream);
			// 上传文件。
			PutObjectResult result = ossClient.putObject(putObjectRequest);
		} catch (OSSException oe) {
			System.out.println("Caught an OSSException, which means your request made it to OSS, "
					+ "but was rejected with an error response for some reason.");
			System.out.println("Error Message:" + oe.getErrorMessage());
			System.out.println("Error Code:" + oe.getErrorCode());
			System.out.println("Request ID:" + oe.getRequestId());
			System.out.println("Host ID:" + oe.getHostId());
		} catch (ClientException ce) {
			System.out.println("Caught an ClientException, which means the client encountered "
					+ "a serious internal problem while trying to communicate with OSS, "
					+ "such as not being able to access the network.");
			System.out.println("Error Message:" + ce.getMessage());
		} finally {
			ossClient.shutdown();
		}

		return endpoint.split("//")[0] + "//" + bucketName + "." + endpoint.split("//")[1] + "/" + fileName;
	}
}
