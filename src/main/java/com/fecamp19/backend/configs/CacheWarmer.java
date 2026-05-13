package com.fecamp19.backend.configs;

import com.fecamp19.backend.services.iam.CustomDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
public class CacheWarmer implements ApplicationListener<ApplicationReadyEvent> {
    @Autowired
    private CustomDetailsService customDetailsService;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        customDetailsService.warmupCache();
    }
}
