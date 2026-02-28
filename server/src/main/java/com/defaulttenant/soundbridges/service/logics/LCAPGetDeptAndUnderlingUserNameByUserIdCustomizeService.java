package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.LCAPDepartment; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDeptAndUnderlingUserNameByUserIdCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptIdByUserIdCustomizeService lCAPGetDeptIdByUserIdCustomizeService;

    @Autowired
    private LCAPGetDeptsCustomizeService lCAPGetDeptsCustomizeService;

    @Autowired
    private LCAPGetDeptUsersCustomizeService lCAPGetDeptUsersCustomizeService;

    public List<String> lCAPGetDeptAndUnderlingUserNameByUserId(String userId) {
        List<LCAPDepartment> childDepts = new ArrayList<>();
        List<String> selfDeptId = new ArrayList<>();
        List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> deptUsers = new ArrayList<>();
        List<String> allDeptId = new ArrayList<>();
        List<String> result = new ArrayList<>();
        if (Buildins.function().hasValue(userId)) {
            selfDeptId = lCAPGetDeptIdByUserIdCustomizeService.lCAPGetDeptIdByUserId(userId); 
            if (Buildins.function().hasValue(selfDeptId)) {
                childDepts = lCAPGetDeptsCustomizeService.lCAPGetDepts(Buildins.function().listHead(selfDeptId)).list; 
                if (Buildins.function().hasValue(childDepts)) {
                    Buildins.function().addAll(allDeptId, Buildins.function().listTransform(childDepts, (item) -> item.deptId));
                } else {
                } 

                Buildins.function().addAll(allDeptId, selfDeptId);
            } else {
            } 

            for (Long index = 0L; index < allDeptId.size(); index++) {
                String item = allDeptId.get(index.intValue());
                deptUsers = lCAPGetDeptUsersCustomizeService.lCAPGetDeptUsers(item, 1L, 999999999L).list; 
                if (Buildins.function().hasValue(deptUsers)) {
                    Buildins.function().addAll(result, Buildins.function().listTransform(deptUsers, (item1) -> item1.lCAPUser.userName));
                } else {
                } 

            } 

        } else {
            result = Buildins.function().New(List.class); 
        } 

        return result;
    } 

}
