package com.gec.zhs.client;

import com.gec.zhs.config.FeignLoggerConfig;
import com.gec.zhs.fallback.AuthClientFallback;
import com.gec.zhs.fallback.WMSClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-09-01
 * @description
 */
@FeignClient(name = "wms",
        contextId = "wms",
        path = "/wms",
        configuration = FeignLoggerConfig.class,
        fallbackFactory = WMSClientFallback.class)
public interface WMSClient {
}
