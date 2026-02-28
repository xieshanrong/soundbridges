package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SoundBridgesLoginlogEntity; 
import com.defaulttenant.soundbridges.domain.structure.UserReqStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_97E330FC70F47C6131A197960D1A11CE; 
import com.defaulttenant.soundbridges.exception.HttpCodeException; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LoadUserManagementTableCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LoadUserManagementTableCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LoadUserManagementTableCustomizeServiceMapper loadUserManagementTableCustomizeServiceMapper;

    public AnonymousStructure_97E330FC70F47C6131A197960D1A11CE loadUserManagementTable(Long page, Long size, String sort, String order, SoundBridgesLoginlogEntity filter, UserReqStructure userReq) {
        Long offsetPage = 0L;
        Long offsetSize = 0L;
        AnonymousStructure_97E330FC70F47C6131A197960D1A11CE result = new AnonymousStructure_97E330FC70F47C6131A197960D1A11CE();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("入参 2：")).append(Buildins.function().toString(JacksonUtils.toJson(userReq))).toString()));
        if (Buildins.function().hasValue(userReq.phoneStr)) {
            userReq.phoneStr = aesEncService.aesEnc(userReq.phoneStr); 
        } else {
        } 

        result = Buildins.function().createListPage(loadUserManagementTableCustomizeServiceMapper.getSql1(userReq, getLimit(size), getOffset(page, size)), loadUserManagementTableCustomizeServiceMapper.countSql1(userReq, getLimit(size), getOffset(page, size)).intValue(), AnonymousStructure_97E330FC70F47C6131A197960D1A11CE.class); 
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
