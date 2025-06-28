package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.repository.LCAPGetUserTableViewCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D387C2D8CFFDD8A44C90398816CDEF5D; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUser; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5; 
import org.springframework.beans.factory.annotation.Autowired; 
import com.defaulttenant.soundbridges.domain.structure.LCAPGetUserResultStructure; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.config.Constants; 

@Service
public class LCAPGetUserTableViewCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetUserTableViewCustomizeServiceMapper lCAPGetUserTableViewCustomizeServiceMapper;

    @Autowired
    private LCAPGetUserNameByUserIdCustomizeService lCAPGetUserNameByUserIdCustomizeService;

    public AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5 lCAPGetUserTableView(Long page, Long size, LCAPUser filter) {
        AnonymousStructure_D387C2D8CFFDD8A44C90398816CDEF5D search = new AnonymousStructure_D387C2D8CFFDD8A44C90398816CDEF5D();
        AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5 result = new AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5();
        search = CommonFunctionUtil.createListPage(lCAPGetUserTableViewCustomizeServiceMapper.getAnonymousStructure_C6A3D04956F42A30C586EC7F8F3D0EF7(filter, page, size), lCAPGetUserTableViewCustomizeServiceMapper.countAnonymousStructure_C6A3D04956F42A30C586EC7F8F3D0EF7(filter, page, size).intValue(), AnonymousStructure_D387C2D8CFFDD8A44C90398816CDEF5D.class); 
        result = CommonFunctionUtil.createListPage(CommonFunctionUtil.listTransform(search.list, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPGetUserResultStructure(), _bean1 -> {
    _bean1.deptUser = lCAPGetUserNameByUserIdCustomizeService.lCAPGetUserNameByUserId(item.lCAPUser.directLeaderId); 
    _bean1.dept = item.lCAPDepartment; 
    _bean1.userDept = item.lCAPUserDeptMapping; 
    _bean1.user = CommonFunctionUtil.newWithInitiation(new LCAPUser(), _bean2 -> {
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
} )), search.total, AnonymousStructure_0C1B55E3C02BF7727EF75A634EA6CEA5.class); 
        return result;
    } 

}
