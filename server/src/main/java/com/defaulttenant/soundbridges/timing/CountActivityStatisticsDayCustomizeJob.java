package com.defaulttenant.soundbridges.timing; 

import com.defaulttenant.soundbridges.service.logics.CountActivityStatisticsDayCustomizeService; 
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
public class CountActivityStatisticsDayCustomizeJob extends CronJob{

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger("CountActivityStatisticsDayCustomizeJob.class");

    @Autowired
    private CountActivityStatisticsDayCustomizeService countActivityStatisticsDayCustomizeService;

    public CountActivityStatisticsDayCustomizeJob() {
        super("0 1 0 * * ?", "soundbridges", "countActivityStatisticsDay");
    } 

    @Override
    public void execute(JobExecutionContext jobExecutionContext) throws JobExecutionException {
        try {
            countActivityStatisticsDayCustomizeService.countActivityStatisticsDay();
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
