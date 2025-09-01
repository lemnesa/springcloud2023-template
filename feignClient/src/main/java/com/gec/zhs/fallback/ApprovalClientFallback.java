package com.gec.zhs.fallback;

import com.gec.zhs.client.ApprovalClient;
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
public class ApprovalClientFallback implements FallbackFactory<ApprovalClient> {
    @Override
    public ApprovalClient create(Throwable cause) {
        return null;
    }
}
