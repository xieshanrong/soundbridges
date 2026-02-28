package com.defaulttenant.soundbridges.web.controller;

import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.context.ApplicationListener;
import com.netease.codewave.nasl.java.definition.error.SystemInternalError;

import javax.servlet.http.HttpServletResponse;

@RestController
public class HealthMetricController implements ApplicationListener<ApplicationReadyEvent> {

    private boolean started = false;

    @RequestMapping(value = "/management/health")
    @ResponseBody
    public Health health(HttpServletResponse response) {
        if (started) {
            return Health.up().build();
        } else {
            throw new SystemInternalError("health check failed, application not fully started");
        }
    }

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        started = true;
    }

}
