package com.gec.zhs.client;

import com.gec.zhs.config.FeignLoggerConfig;
import com.gec.zhs.fallback.ApprovalClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-09-01
 * @description
 */
@FeignClient(name = "approval",
        contextId = "approval",
        path = "/approval",
        configuration = FeignLoggerConfig.class,
        fallbackFactory = ApprovalClientFallback.class)
public interface ApprovalClient {

}
