package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77958136444F8791AC740F17B78E0844; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import com.defaulttenant.soundbridges.repository.LCAPGetDeptUsersCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPGetDeptUsersCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPGetDeptUsersCustomizeServiceMapper lCAPGetDeptUsersCustomizeServiceMapper;

    public AnonymousStructure_77958136444F8791AC740F17B78E0844 lCAPGetDeptUsers(String deptId, Long page, Long size) {
        List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> searchList = new ArrayList<>();
        AnonymousStructure_77958136444F8791AC740F17B78E0844 result = new AnonymousStructure_77958136444F8791AC740F17B78E0844();
        if (Buildins.function().hasValue(deptId)) {
            searchList = lCAPGetDeptUsersCustomizeServiceMapper.getAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(deptId); 
            if ((Buildins.function().length(searchList).compareTo(0L) > 0)) {
                result = Buildins.function().paginateList(searchList, page, size, AnonymousStructure_77958136444F8791AC740F17B78E0844.class); 
            } else {
            } 

        } else {
        } 

        return result;
    } 

}
