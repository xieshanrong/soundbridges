package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_C3F54AE7C6EB0826B17CF78EDFE6659E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_E5994FA37CC5E886496A953F474F4C81; 
import com.defaulttenant.soundbridges.repository.LCAPBatchDeleteDepartmentCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.LCAPDepartmentService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPBatchDeleteDepartmentCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPBatchDeleteDepartmentCustomizeServiceMapper lCAPBatchDeleteDepartmentCustomizeServiceMapper;

    @Autowired
    private LCAPDepartmentService lCAPDepartmentService;

    public String lCAPBatchDeleteDepartment(List<Long> ids) {
        List<AnonymousStructure_C3F54AE7C6EB0826B17CF78EDFE6659E> deptList = new ArrayList<>();
        List<String> deptIdList = new ArrayList<>();
        List<AnonymousStructure_E5994FA37CC5E886496A953F474F4C81> userList = new ArrayList<>();
        String result = "";
        if (Buildins.function().hasValue(ids)) {
            deptIdList = lCAPBatchDeleteDepartmentCustomizeServiceMapper.getString(ids); 
            userList = lCAPBatchDeleteDepartmentCustomizeServiceMapper.getAnonymousStructure_E5994FA37CC5E886496A953F474F4C81(deptIdList); 
            if ((Buildins.function().length(userList).compareTo(0L) > 0)) {
                result = "请先移除该部门下用户"; 
            } else {
                deptList = lCAPBatchDeleteDepartmentCustomizeServiceMapper.getSql1(deptIdList); 
                if ((Buildins.function().length(deptList).compareTo(0L) > 0)) {
                    result = "请先删除子部门"; 
                } else {
                    lCAPDepartmentService.batchDelete(ids);
                    result = "200"; 
                } 

            } 

        } else {
            result = "500"; 
        } 

        return result;
    } 

}
