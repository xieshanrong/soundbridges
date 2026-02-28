package com.defaulttenant.soundbridges.timing; 

import com.defaulttenant.soundbridges.service.logics.RefreshTemplateModdleCustomizeService; 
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
public class RefreshTemplateModdleCustomizeJob extends CronJob{

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger("RefreshTemplateModdleCustomizeJob.class");

    @Autowired
    private RefreshTemplateModdleCustomizeService refreshTemplateModdleCustomizeService;

    public RefreshTemplateModdleCustomizeJob() {
        super("0 0 1 */5 * ?", "soundbridges", "refreshTemplateModdle");
    } 

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            refreshTemplateModdleCustomizeService.refreshTemplateModdle();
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
