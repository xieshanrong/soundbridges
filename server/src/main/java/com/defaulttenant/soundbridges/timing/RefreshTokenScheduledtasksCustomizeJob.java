package com.defaulttenant.soundbridges.timing; 

import com.defaulttenant.soundbridges.service.logics.RefreshTokenScheduledtasksCustomizeService; 
import com.defaulttenant.soundbridges.timing.job.CronJob; 
import org.quartz.DisallowConcurrentExecution; 
import org.quartz.JobExecutionContext; 
import org.quartz.JobExecutionException; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Component; 

@Component
@DisallowConcurrentExecution
public class RefreshTokenScheduledtasksCustomizeJob extends CronJob{

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger("RefreshTokenScheduledtasksCustomizeJob.class");

    @Autowired
    private RefreshTokenScheduledtasksCustomizeService refreshTokenScheduledtasksCustomizeService;

    public RefreshTokenScheduledtasksCustomizeJob() {
        super("0 0 2 * * ?", "soundbridges", "refreshTokenScheduledtasks");
    } 

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            refreshTokenScheduledtasksCustomizeService.refreshTokenScheduledtasks();
        } catch (Exception e) {
            LCAP_LOGGER.info("job执行异常", e);
            throw new JobExecutionException(e.getMessage(), e.getCause()); 
        } 
    } 

    @Override
    public String getLogicName() {
        return this.logicName;
    } 

    @Override
    public String getAppName() {
        return this.appName;
    } 

}
