package com.gec.zhs.client;

import com.gec.zhs.config.FeignLoggerConfig;
import com.gec.zhs.fallback.ApprovalClientFallback;
import com.gec.zhs.fallback.AuthClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-09-01
 * @description
 */
@FeignClient(name = "auth",
        contextId = "auth",
        path = "/auth",
        configuration = FeignLoggerConfig.class,
        fallbackFactory = AuthClientFallback.class)
public interface AuthClient {
}
