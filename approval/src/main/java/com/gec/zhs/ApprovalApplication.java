package com.gec.zhs;

import com.github.xiaoymin.knife4j.spring.annotations.EnableKnife4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-08-13
 * @description
 */
@SpringBootApplication
@EnableFeignClients
@EnableAspectJAutoProxy
@EnableDiscoveryClient
@EnableKnife4j
public class ApprovalApplication {
    public static void main(String[] args) {
        SpringApplication.run(ApprovalApplication.class, args);
    }
}
