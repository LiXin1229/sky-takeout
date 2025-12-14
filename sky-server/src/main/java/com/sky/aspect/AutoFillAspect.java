package com.sky.aspect;

import com.sky.annotation.AutoFill;
import com.sky.constant.MessageConstant;
import com.sky.entity.BaseEntity;
import com.sky.enums.OperationType;
import com.sky.exception.AccountNotFoundException;
import com.sky.utils.BaseInfoContext;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Slf4j
@Aspect
@Component
public class AutoFillAspect {
	// 切入点
	@Pointcut("execution(* com.sky.mapper.*.*(..)) && @annotation(autoFill)")
	public void autoFillPointCut(AutoFill autoFill) {
	};

	// 前置通知
	@Before(
			value = "autoFillPointCut(autoFill)",   // 指定要应用的切点（带参数）
			argNames = "joinPoint, autoFill"        // 显式声明通知方法参数名
	)
	public void autoFill(JoinPoint joinPoint, AutoFill autoFill) {
		// 获取方法参数
		Object[] args = joinPoint.getArgs();
		if (args == null) {
			return;
		}

		// 遍历参数，找到 BaseEntity 子类对象
		for (Object arg : args) {
			if (arg instanceof BaseEntity entity) {
				// log.info("开始进行数据填充: {}", entity);

				LocalDateTime localDateTime = LocalDateTime.now();
				Long userId = BaseInfoContext.getAdminId();

				if (userId == null) {
					throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
				}

				// 赋值
				if (autoFill.value() == OperationType.INSERT) {
					entity.setCreateTime(localDateTime);
					entity.setUpdateTime(localDateTime);
					entity.setCreateUser(userId);
					entity.setUpdateUser(userId);
				} else if (autoFill.value() == OperationType.UPDATE) {
					entity.setUpdateTime(localDateTime);
					entity.setUpdateUser(userId);
				}
			}
		}
	}
}
