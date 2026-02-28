package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.UserCancelRecordEntity; 
import com.defaulttenant.soundbridges.domain.enumeration.ReRegisterStatusEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.UserStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267; 
import com.defaulttenant.soundbridges.repository.DelUserInfoNewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter.Property; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.IdentifierQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserService; 
import com.defaulttenant.soundbridges.service.entities.SoundBridgesTempTokenEntityService; 
import com.defaulttenant.soundbridges.service.entities.UserCancelRecordEntityService; 
import com.defaulttenant.soundbridges.service.system.configuration.NaslConfigurationComponent; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.time.ZonedDateTime; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class DelUserInfoNewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private DeleteUserDataNewCustomizeService deleteUserDataNewCustomizeService;

    @Autowired
    private DelUserInfoNewCustomizeServiceMapper delUserInfoNewCustomizeServiceMapper;

    @Autowired
    private NaslConfigurationComponent naslConfigurationComponent;

    @Autowired
    private UserCancelRecordEntityService userCancelRecordEntityService;

    @Autowired
    private LCAPUserService lCAPUserService;

    @Autowired
    private LCAPUserRoleMappingService lCAPUserRoleMappingService;

    @Autowired
    private SoundBridgesTempTokenEntityService soundBridgesTempTokenEntityService;

    public void delUserInfoNew(String cancelReason, String cancelSource) {
        LambdaParamWrapper<String> cancelReasonWrapper = new LambdaParamWrapper<>(cancelReason);
        LambdaParamWrapper<String> cancelSourceWrapper = new LambdaParamWrapper<>(cancelSource);
        LambdaParamWrapper<AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267> userInfo = new LambdaParamWrapper<>(new AnonymousStructure_C1B33B5C38A667CD7DA74841C0965267());
        List<ZonedDateTime> registerTimeList = new ArrayList<>();
        LambdaParamWrapper<ZonedDateTime> registerTime = new LambdaParamWrapper<>(ZonedDateTime.now());
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("delUserInfoNew:cancelReason是什么：")).append(Buildins.function().toString(cancelReasonWrapper.param)).append(Buildins.function().toString("，cancelSource是什么：")).append(Buildins.function().toString(cancelSourceWrapper.param)).toString()));
        deleteUserDataNewCustomizeService.deleteUserDataNew();
        userInfo.param = Buildins.function().listHead(Buildins.function().listTransform(delUserInfoNewCustomizeServiceMapper.getAnonymousStructure_C1B33B5C38A667CD7DA74841C0965267(GlobalContext.getSessionVariable().currentUser), (item) -> item)); 
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("delUserInfo:是什么")).append(Buildins.function().toString(userInfo.param)).toString()));
        if (Buildins.function().hasValue(userInfo.param.lCAPUser.id, userInfo.param.lCAPUserRoleMapping.id)) {
            if ((Buildins.function().equals(userInfo.param.lCAPUser.id, Buildins.function().fromString(naslConfigurationComponent.getCustomConfig("touristID"), Long.class)))) {
            } else {
                registerTimeList = Buildins.function().listTransform(delUserInfoNewCustomizeServiceMapper.getAnonymousStructure_5E0228FE27F966C53E6C4F973A8480ED(userInfo.param), (item) -> item.registration.createdTime); 
                LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("delUserInfoNew:获取用户注册时间registerTimeList为:")).append(Buildins.function().toString(registerTimeList)).toString()));
                if ((Buildins.function().length(registerTimeList).compareTo(0L) > 0)) {
                    registerTime.param = Buildins.function().get(registerTimeList, 0L); 
                } else {
                    registerTime.param = userInfo.param.lCAPUser.createdTime; 
                } 

                userCancelRecordEntityService.create(Buildins.function().newWithInitiation(new UserCancelRecordEntity(), _bean1 -> {
    _bean1.cancelTime = Buildins.function().currDateTime("global"); 
    _bean1.isReRegister = ReRegisterStatusEnum.FIELD_0; 
    _bean1.registerTime = registerTime.param; 
    _bean1.userId = userInfo.param.lCAPUser.userId; 
    _bean1.userName = userInfo.param.lCAPUser.userName; 
    _bean1.phone = userInfo.param.lCAPUser.phone; 
    _bean1.cancelReason = cancelReasonWrapper.param; 
    _bean1.cancelSource = cancelSourceWrapper.param; 
} ));
                LCAP_LOGGER.info(Buildins.function().toString("delUserInfoNew-新增用户注销记录表数据成功！"));
                userInfo.param.lCAPUser.status = UserStatusEnumEnum.FIELD_Forbidden; 
                lCAPUserService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "id", "id", new ColumnQueryFilter.Property("", "id"))).right(new IdentifierQueryFilter("id", userInfo.param.lCAPUser.id)));
                lCAPUserRoleMappingService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "id", "id", new ColumnQueryFilter.Property("", "id"))).right(new IdentifierQueryFilter("id", userInfo.param.lCAPUserRoleMapping.id)));
                LCAP_LOGGER.info(Buildins.function().toString("delUserInfoNew删除用户数据成功"));
                soundBridgesTempTokenEntityService.deleteBy(new EqualQueryFilter().left(new ColumnQueryFilter("", "", "userId", "userId", new ColumnQueryFilter.Property("", "userId"))).right(new IdentifierQueryFilter("userId", GlobalContext.getSessionVariable().currentUser.userId)));
                LCAP_LOGGER.info(Buildins.function().toString("delUserInfoNew删除token成功"));
                LCAP_LOGGER.info(Buildins.function().toString("调用deleteUserDataNew接口成功"));
            } 

        } else {
        } 

        return ;
    } 

}
