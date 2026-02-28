package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.RewardStatusEnumEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskNameEnum; 
import com.defaulttenant.soundbridges.domain.enumeration.TaskProgressEnumEnum; 
import com.defaulttenant.soundbridges.domain.structure.UserActivityFilterStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadProgressAndSendSmsTableViewCo2CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadProgressAndSendSmsTableViewCo2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadProgressAndSendSmsTableViewCo2CustomizeServiceMapper loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper;

    public AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0 loadProgressAndSendSmsTableViewCo2(Long page, Long size, String sort, String order, UserActivityFilterStructure filter) {
        String phone = "";
        String userName = "";
        String userIdNumber = "";
        List<Long> statusTwenty = new ArrayList<>();
        List<Long> receiveStatusTwenty = new ArrayList<>();
        List<Long> statusSeventy = new ArrayList<>();
        List<Long> receiveStatusSeventy = new ArrayList<>();
        List<Long> statusHundred = new ArrayList<>();
        List<Long> receiveStatusHundred = new ArrayList<>();
        List<Long> shareStatus = new ArrayList<>();
        List<Long> shareReceiveStatus = new ArrayList<>();
        AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0 result = new AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0();
        if (Buildins.function().hasValue(filter.phone)) {
            filter.phone = aesEncService.aesEnc(filter.phone); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("手机号码空"));
        } 

        if (Buildins.function().hasValue(filter.userName)) {
            filter.userName = aesEncService.aesEnc(filter.userName); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("用户名称空"));
        } 

        if (Buildins.function().hasValue(filter.userNumber)) {
            filter.userNumber = aesEncService.aesEnc(filter.userNumber); 
        } else {
            LCAP_LOGGER.info(Buildins.function().toString("身份证号码空"));
        } 

        if (Buildins.function().hasValue(filter.taskName)) {
{
                TaskNameEnum _it0 = filter.taskName;
                if (Buildins.function().equals(_it0, TaskNameEnum.FIELD_3277388239443968)) {
                    if (Buildins.function().hasValue(filter.taskProgress)) {
                        if ((Buildins.function().equals(filter.taskProgress, TaskProgressEnumEnum.FIELD_2))) {
                            statusTwenty = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
} ); 
                        } else {
                            statusTwenty = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(3L);
} ); 
                        } 

                    } else {
                    } 

                    if (Buildins.function().hasValue(filter.rewardStatus)) {
                        if ((Buildins.function().equals(filter.rewardStatus, RewardStatusEnumEnum.FIELD_2))) {
                            receiveStatusTwenty = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
    _list1.add(3L);
} ); 
                        } else {
                            receiveStatusTwenty = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(4L);
    _list1.add(5L);
} ); 
                        } 

                    } else {
                    } 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("loadProgressAndSendSmsTableViewCo2---查询sql:")).append(Buildins.function().toString(filter.taskProgress)).append(Buildins.function().toString("-")).append(Buildins.function().toString(filter.rewardStatus)).append(Buildins.function().toString("==")).append(Buildins.function().toString(statusTwenty)).append(Buildins.function().toString("-")).append(Buildins.function().toString(receiveStatusTwenty)).toString()));
                    result = Buildins.function().createListPage(loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.getSql1(filter, getLimit(size), getOffset(page, size), receiveStatusTwenty, statusTwenty), loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.countSql1(filter, getLimit(size), getOffset(page, size), receiveStatusTwenty, statusTwenty).intValue(), AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0.class); 
                } else if (Buildins.function().equals(_it0, TaskNameEnum.FIELD_3277388584187904)) {
                    if (Buildins.function().hasValue(filter.taskProgress)) {
                        if ((Buildins.function().equals(filter.taskProgress, TaskProgressEnumEnum.FIELD_2))) {
                            statusSeventy = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
} ); 
                        } else {
                            statusSeventy = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(3L);
} ); 
                        } 

                    } else {
                    } 

                    if (Buildins.function().hasValue(filter.rewardStatus)) {
                        if ((Buildins.function().equals(filter.rewardStatus, RewardStatusEnumEnum.FIELD_2))) {
                            receiveStatusSeventy = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
    _list1.add(3L);
} ); 
                        } else {
                            receiveStatusSeventy = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(4L);
    _list1.add(5L);
} ); 
                        } 

                    } else {
                    } 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("loadProgressAndSendSmsTableViewCo2---查询sql:")).append(Buildins.function().toString(filter.taskProgress)).append(Buildins.function().toString("-")).append(Buildins.function().toString(filter.rewardStatus)).append(Buildins.function().toString("==")).append(Buildins.function().toString(statusSeventy)).append(Buildins.function().toString("-")).append(Buildins.function().toString(receiveStatusSeventy)).toString()));
                    result = Buildins.function().createListPage(loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.getSql2(filter, statusSeventy, getLimit(size), getOffset(page, size), receiveStatusSeventy), loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.countSql2(filter, statusSeventy, getLimit(size), getOffset(page, size), receiveStatusSeventy).intValue(), AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0.class); 
                } else if (Buildins.function().equals(_it0, TaskNameEnum.FIELD_3277388826089472)) {
                    if (Buildins.function().hasValue(filter.taskProgress)) {
                        if ((Buildins.function().equals(filter.taskProgress, TaskProgressEnumEnum.FIELD_2))) {
                            statusHundred = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
} ); 
                        } else {
                            statusHundred = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(3L);
} ); 
                        } 

                    } else {
                    } 

                    if (Buildins.function().hasValue(filter.rewardStatus)) {
                        if ((Buildins.function().equals(filter.rewardStatus, RewardStatusEnumEnum.FIELD_2))) {
                            receiveStatusHundred = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
    _list1.add(3L);
} ); 
                        } else {
                            receiveStatusHundred = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(4L);
    _list1.add(5L);
} ); 
                        } 

                    } else {
                    } 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("loadProgressAndSendSmsTableViewCo2---查询sql:")).append(Buildins.function().toString(filter.taskProgress)).append(Buildins.function().toString("-")).append(Buildins.function().toString(filter.rewardStatus)).append(Buildins.function().toString("==")).append(Buildins.function().toString(statusHundred)).append(Buildins.function().toString("-")).append(Buildins.function().toString(receiveStatusHundred)).toString()));
                    result = Buildins.function().createListPage(loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.getSql3(statusHundred, filter, getLimit(size), receiveStatusHundred, getOffset(page, size)), loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.countSql3(statusHundred, filter, getLimit(size), receiveStatusHundred, getOffset(page, size)).intValue(), AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0.class); 
                } else if (Buildins.function().equals(_it0, TaskNameEnum.FIELD_3277389330462720)) {
                    if (Buildins.function().hasValue(filter.taskProgress)) {
                        if ((Buildins.function().equals(filter.taskProgress, TaskProgressEnumEnum.FIELD_2))) {
                            shareStatus = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
} ); 
                        } else {
                            shareStatus = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(3L);
} ); 
                        } 

                    } else {
                    } 

                    if (Buildins.function().hasValue(filter.rewardStatus)) {
                        if ((Buildins.function().equals(filter.rewardStatus, RewardStatusEnumEnum.FIELD_2))) {
                            shareReceiveStatus = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(2L);
    _list1.add(3L);
} ); 
                        } else {
                            shareReceiveStatus = Buildins.function().newWithInitiation(new ArrayList<Long>(), _list1 -> {
    _list1.add(0L);
    _list1.add(1L);
    _list1.add(4L);
    _list1.add(5L);
} ); 
                        } 

                    } else {
                    } 

                    LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("loadProgressAndSendSmsTableViewCo2---查询sql:")).append(Buildins.function().toString(filter.taskProgress)).append(Buildins.function().toString("-")).append(Buildins.function().toString(filter.rewardStatus)).append(Buildins.function().toString("==")).append(Buildins.function().toString(shareStatus)).append(Buildins.function().toString("-")).append(Buildins.function().toString(shareReceiveStatus)).toString()));
                    result = Buildins.function().createListPage(loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.getSql4(filter, getLimit(size), shareReceiveStatus, getOffset(page, size), shareStatus), loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.countSql4(filter, getLimit(size), shareReceiveStatus, getOffset(page, size), shareStatus).intValue(), AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0.class); 
                } else {
                } 

            } 
        } else {
            result = Buildins.function().createListPage(loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.getSql5(filter, getLimit(size), getOffset(page, size)), loadProgressAndSendSmsTableViewCo2CustomizeServiceMapper.countSql5(filter, getLimit(size), getOffset(page, size)).intValue(), AnonymousStructure_F7CF34881B67FBDDC5659AECCA7F8AE0.class); 
        } 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("查询sql:")).append(Buildins.function().toString(JacksonUtils.toJson(result))).toString()));
        return result;
    } 

    public Long getOffset(Long page, Long size) {
        if (page == null || page < 1) {
            throw new HttpCodeException(500, "分页变量page值必须大于0"); 
        } 

        if (size == null || size < 1) {
            throw new HttpCodeException(500, "分页变量size值必须大于0"); 
        } 

        return (page - 1) * size;
    } 

    public Long getLimit(Long size) {
        if (size == null || size < 1) {
            throw new HttpCodeException(500, "分页变量size值必须大于0"); 
        } 

        return size == null ? 20L : size;
    } 

}
