package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C; 
import com.defaulttenant.soundbridges.repository.LCAPLoadDeptAddUserSelectCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPLoadDeptAddUserSelectCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPLoadDeptAddUserSelectCustomizeServiceMapper lCAPLoadDeptAddUserSelectCustomizeServiceMapper;

    public AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E lCAPLoadDeptAddUserSelect(Long page, Long size, String deptId, String search) {
        List<AnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C> searchList = new ArrayList<>();
        AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E result = new AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E();
        searchList = lCAPLoadDeptAddUserSelectCustomizeServiceMapper.getAnonymousStructure_B9D3B69ADC0192C2E3415A06C11BE63C(search, deptId); 
        if (Buildins.function().hasValue(searchList)) {
            result = Buildins.function().paginateList(Buildins.function().listDistinctBy(searchList, Buildins.function().newWithInitiation(new ArrayList<>(), _list1 -> {
    _list1.add((item) -> item.lCAPUser.id);
} )), page, size, AnonymousStructure_4D9A93BC63E89DBCE2EF1B81A413CF1E.class); 
        } else {
        } 

        return result;
    } 

}
