package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.exception.FileUploadException;
import com.sky.result.Result;
import com.sky.utils.AliOssOperator;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Objects;

@Slf4j
@RestController
@RequestMapping("/admin/common")
@Tag(name = "CommonController", description = "通用接口(包括文件上传)")
public class CommonController {
	private final AliOssOperator aliOssOperator;

	public CommonController(AliOssOperator aliOssOperator) {
		this.aliOssOperator = aliOssOperator;
	}

	@RequestMapping("/upload")
	@Schema(description = "文件上传接口")
	public Result<String> upload(MultipartFile file) {
		log.info("文件上传：{}", file);

		try {
			// 生成文件名
			String fileName = aliOssOperator.createFileName(Objects.requireNonNull(file.getOriginalFilename()));

			// 上传到阿里云OSS
			String url = aliOssOperator.upload(fileName, file.getInputStream());

			return Result.success(url);
		} catch (Exception e) {
			throw new FileUploadException(MessageConstant.FILE_UPLOAD_ERROR);
		}
	}
}
