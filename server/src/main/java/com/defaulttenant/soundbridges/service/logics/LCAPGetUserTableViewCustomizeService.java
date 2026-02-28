package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetUserResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_274CBD4828C9CA7A5D5DA5A4F7411F24; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_7A509C191A2A030F83C3065F63B29F88; 
import com.defaulttenant.soundbridges.javalogic.AesEncService; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserTableViewCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetUserTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private AesEncService aesEncService;

    @Autowired
    private LCAPGetUserTableViewCustomizeServiceMapper lCAPGetUserTableViewCustomizeServiceMapper;

    @Autowired
    private LCAPGetUserNameByUserIdCustomizeService lCAPGetUserNameByUserIdCustomizeService;

    public AnonymousStructure_7A509C191A2A030F83C3065F63B29F88 lCAPGetUserTableView(Long page, Long size, LCAPUser filter) {
        AnonymousStructure_274CBD4828C9CA7A5D5DA5A4F7411F24 search = new AnonymousStructure_274CBD4828C9CA7A5D5DA5A4F7411F24();
        AnonymousStructure_7A509C191A2A030F83C3065F63B29F88 result = new AnonymousStructure_7A509C191A2A030F83C3065F63B29F88();
        if (Buildins.function().hasValue(filter.phone)) {
            filter.phone = aesEncService.aesEnc(filter.phone); 
        } else {
        } 

        search = Buildins.function().createListPage(lCAPGetUserTableViewCustomizeServiceMapper.getAnonymousStructure_793EABBAF3E3073D6A1616649B174E9C(filter, page, size), lCAPGetUserTableViewCustomizeServiceMapper.countAnonymousStructure_793EABBAF3E3073D6A1616649B174E9C(filter, page, size).intValue(), AnonymousStructure_274CBD4828C9CA7A5D5DA5A4F7411F24.class); 
        result = Buildins.function().createListPage(Buildins.function().listTransform(search.list, (item) -> Buildins.function().newWithInitiation(new LCAPGetUserResultStructure(), _bean1 -> {
    _bean1.deptUser = lCAPGetUserNameByUserIdCustomizeService.lCAPGetUserNameByUserId(item.lCAPUser.directLeaderId); 
    _bean1.dept = item.lCAPDepartment; 
    _bean1.userDept = item.lCAPUserDeptMapping; 
    _bean1.user = Buildins.function().newWithInitiation(new LCAPUser(), _bean2 -> {
    _bean2.userId = item.lCAPUser.userId; 
    _bean2.userName = item.lCAPUser.userName; 
    _bean2.phone = item.lCAPUser.phone; 
    _bean2.email = item.lCAPUser.email; 
    _bean2.displayName = item.lCAPUser.displayName; 
    _bean2.status = item.lCAPUser.status; 
    _bean2.source = item.lCAPUser.source; 
    _bean2.directLeaderId = item.lCAPUser.directLeaderId; 
    _bean2.id = item.lCAPUser.id; 
    _bean2.createdTime = item.lCAPUser.createdTime; 
    _bean2.updatedTime = item.lCAPUser.updatedTime; 
    _bean2.password = null; 
} ); 
} )), search.total, AnonymousStructure_7A509C191A2A030F83C3065F63B29F88.class); 
        return result;
    } 

}
