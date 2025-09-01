package com.gec.zhs.fallback;

import com.gec.zhs.client.WMSClient;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-09-01
 * @description
 */
@Component
@Slf4j
public class WMSClientFallback implements FallbackFactory<WMSClient> {
    @Override
    public WMSClient create(Throwable cause) {
        return null;
    }
}
