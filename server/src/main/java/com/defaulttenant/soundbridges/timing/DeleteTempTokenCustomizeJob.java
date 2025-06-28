package com.defaulttenant.soundbridges.timing; 

import org.quartz.DisallowConcurrentExecution; 
import com.defaulttenant.soundbridges.timing.job.CronJob; 
import org.springframework.stereotype.Component; 
import org.quartz.JobExecutionException; 
import org.quartz.JobExecutionContext; 
import com.defaulttenant.soundbridges.service.logics.DeleteTempTokenCustomizeService; 
import org.slf4j.Logger; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 

@Component
@DisallowConcurrentExecution
public class DeleteTempTokenCustomizeJob extends CronJob{

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger("DeleteTempTokenCustomizeJob.class");

    @Autowired
    private DeleteTempTokenCustomizeService deleteTempTokenCustomizeService;

    public DeleteTempTokenCustomizeJob() {
        super("0 0 23 * * ?", "soundbridges", "deleteTempToken");
    } 

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            deleteTempTokenCustomizeService.deleteTempToken();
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
