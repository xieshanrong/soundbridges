package com.defaulttenant.soundbridges.task.annotation;

import com.defaulttenant.soundbridges.aspect.AnnotationManager;
import com.netease.lowcode.annotation.exception.LCAPAnnotationLogicHandlerException;
import com.netease.lowcode.annotation.exception.LCAPAnnotationSQLHandlerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * 应用启动时权限数据上报任务类
 *
 * @author sys
 * @since 3.9
 */
@Component
public class AnnotationReportTask implements ApplicationRunner {
    @Resource
    private AnnotationManager annotationManager;

    Logger log = LoggerFactory.getLogger(AnnotationReportTask.class);

    @Override
    public void run(ApplicationArguments args) {
        try {
            annotationManager.processAnnotationContextReport();
        } catch (LCAPAnnotationSQLHandlerException | LCAPAnnotationLogicHandlerException e) {
             log.error("AnnotationReportTask error", e);
        }
    }

}
