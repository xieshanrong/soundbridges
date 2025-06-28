package com.defaulttenant.soundbridges.service.logics; 

import org.springframework.stereotype.Service; 
import java.util.ArrayList; 
import java.util.List; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_47C167E7217746A55100F50A57F637C0; 
import com.defaulttenant.soundbridges.util.CommonFunctionUtil; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.defaulttenant.soundbridges.repository.LCAPCreateRootDeptCustomizeServiceMapper; 
import org.slf4j.Logger; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.service.entities.LCAPDepartmentService; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.slf4j.LoggerFactory; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.NumericLiteralQueryFilter; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 

@Service
public class LCAPCreateRootDeptCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPCreateRootDeptCustomizeServiceMapper lCAPCreateRootDeptCustomizeServiceMapper;

    @Autowired
    private LCAPDepartmentService lCAPDepartmentService;

    @Autowired
    private LCAPUserDeptMappingService lCAPUserDeptMappingService;

    public LCAPDepartment lCAPCreateRootDept() {
        LambdaParamWrapper<LCAPDepartment> createDept = new LambdaParamWrapper<>(new LCAPDepartment());
        List<AnonymousStructure_FF3D47421C85AD91C2FDAE6821984202> searchList = new ArrayList<>();
        List<AnonymousStructure_47C167E7217746A55100F50A57F637C0> userList = new ArrayList<>();
        List<LCAPUserDeptMapping> userDeptList = new ArrayList<>();
        LCAPDepartment result = new LCAPDepartment();
        searchList = lCAPCreateRootDeptCustomizeServiceMapper.getAnonymousStructure_FF3D47421C85AD91C2FDAE6821984202(); 
        if (CommonFunctionUtil.hasValue(searchList)) {
        } else {
            createDept.param.name = "根部门"; 
            createDept.param.deptId = "根部门"; 

            createDept.param = lCAPDepartmentService.create(createDept.param); 
            userList = lCAPCreateRootDeptCustomizeServiceMapper.getAnonymousStructure_47C167E7217746A55100F50A57F637C0(); 
            if (CommonFunctionUtil.hasValue(userList)) {
                lCAPUserDeptMappingService.deleteBy(new EqualQueryFilter().left(new NumericLiteralQueryFilter("1")).right(new NumericLiteralQueryFilter("1")));
                userDeptList = CommonFunctionUtil.listTransform(userList, (item) -> CommonFunctionUtil.newWithInitiation(new LCAPUserDeptMapping(), _bean1 -> {
    _bean1.deptId = createDept.param.deptId; 
    _bean1.isDeptLeader = 0L; 
    _bean1.userId = item.lCAPUser.userId; 
} )); 
                lCAPUserDeptMappingService.batchCreate(userDeptList);
            } else {
            } 

        } 

        result = createDept.param; 
        return result;
    } 

}
