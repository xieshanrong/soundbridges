package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_1995E58320A215C854EE83D1ECFF21A4; 
import com.defaulttenant.soundbridges.repository.DelUserInfoBpExpireTimeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.logicCalculate.AndQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelUserInfoBpExpireTimeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DelUserInfoBpExpireTimeCustomizeServiceMapper delUserInfoBpExpireTimeCustomizeServiceMapper;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private LCAPUserRoleMappingService lCAPUserRoleMappingService;

    public void delUserInfoBpExpireTime() {
        AnonymousStructure_1995E58320A215C854EE83D1ECFF21A4 userInfo = new AnonymousStructure_1995E58320A215C854EE83D1ECFF21A4();
        ZonedDateTime currentTime = ZonedDateTime.now();
        Long isSuccessDel = 0L;
        LCAP_LOGGER.info(Buildins.function().toString("delUserInfoBpExpireTime：【开始】定时清理已注销用户数据"));
        currentTime = Buildins.function().currDateTime("global"); 
        userInfo = Buildins.function().listHead(Buildins.function().listTransform(delUserInfoBpExpireTimeCustomizeServiceMapper.getAnonymousStructure_1995E58320A215C854EE83D1ECFF21A4(currentTime), (item) -> item)); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("delUserInfoBpExpireTime:是什么")).append(Buildins.function().toString(userInfo)).toString()));
        isSuccessDel = lCAPUserService.deleteBy(new AndQueryFilter().left(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "id", "id", new ColumnQueryFilter.Property("", "id"))).right(new IdentifierQueryFilter("id", userInfo.lCAPUser.id))).right(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "status", "status", new ColumnQueryFilter.Property("", "status"))).right(new IdentifierQueryFilter("FIELD_Forbidden", "Forbidden")))); 
        if ((isSuccessDel.compareTo(0L) > 0)) {
            LCAP_LOGGER.info(Buildins.function().toString("delUserInfoBpExpireTime：LCAPUser表清理成功"));
            lCAPUserRoleMappingService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", userInfo.lCAPUser.userId)));
            LCAP_LOGGER.info(Buildins.function().toString("delUserInfoBpExpireTime：LCAPUserRoleMapping表清理成功"));
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("delUserInfoBpExpireTime：LCAPUser表无数据清理"));
        } 

        LCAP_LOGGER.info(Buildins.function().toString("delUserInfoBpExpireTime：【结束】定时清理已注销用户数据"));
        return ;
    } 

}
