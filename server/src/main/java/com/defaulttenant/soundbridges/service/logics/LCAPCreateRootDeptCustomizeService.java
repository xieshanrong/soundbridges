package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD; 
import com.defaulttenant.soundbridges.repository.LCAPCreateRootDeptCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.dto.filters.atomic.NumericLiteralQueryFilter; 
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter; 
import com.defaulttenant.soundbridges.service.entities.LCAPDepartmentService; 
import com.defaulttenant.soundbridges.service.entities.LCAPUserDeptMappingService; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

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
        List<AnonymousStructure_F9E505C142A6B2F09987EA516634F5CD> searchList = new ArrayList<>();
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> userList = new ArrayList<>();
        List<LCAPUserDeptMapping> userDeptList = new ArrayList<>();
        LCAPDepartment result = new LCAPDepartment();
        searchList = lCAPCreateRootDeptCustomizeServiceMapper.getAnonymousStructure_F9E505C142A6B2F09987EA516634F5CD(); 
        if (Buildins.function().hasValue(searchList)) {
        } else {
            createDept.param.name = "根部门"; 
            createDept.param.deptId = "根部门"; 

            createDept.param = lCAPDepartmentService.create(createDept.param); 
            userList = lCAPCreateRootDeptCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(); 
            if (Buildins.function().hasValue(userList)) {
                lCAPUserDeptMappingService.deleteBy(new EqualQueryFilter().left(new NumericLiteralQueryFilter("1")).right(new NumericLiteralQueryFilter("1")));
                userDeptList = Buildins.function().listTransform(userList, (item) -> Buildins.function().newWithInitiation(new LCAPUserDeptMapping(), _bean1 -> {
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
