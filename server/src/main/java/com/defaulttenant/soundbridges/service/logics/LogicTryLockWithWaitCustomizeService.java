package com.defaulttenant.soundbridges.service.logics; 

import com.cmnet.component.redis.tool.api.DistributedLockUtil; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LogicTryLockWithWaitCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DistributedLockUtil distributedLockUtil;

    public void logicTryLockWithWait() {
        Boolean lock = false;
        lock = distributedLockUtil.tryLockWithWait(2501001L, "YYQLOCK:NYACTIVITY", 40L, 30L, "4"); 
{
            Boolean _it0 = lock;
            if (Buildins.function().equals(_it0, true)) {
                LCAP_LOGGER.info(Buildins.function().toString("logicTryLockWithWait：拿到锁，执行核心内容"));
                distributedLockUtil.releaseLock(2501001L, "YYQLOCK:NYACTIVITY");
            } else if (Buildins.function().equals(_it0, false)) {
                LCAP_LOGGER.info(Buildins.function().toString("logicTryLockWithWait：没拿到锁，获取锁超时/失败（并发操作中）"));
            } else {
            } 

        } 
        LCAP_LOGGER.info(Buildins.function().toString("logicTryLockWithWait:结束"));
        return ;
    } 

}
