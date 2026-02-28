package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_77958136444F8791AC740F17B78E0844; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844; 
import com.defaulttenant.soundbridges.repository.LCAPSearchDeptUsersCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class LCAPSearchDeptUsersCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LCAPSearchDeptUsersCustomizeServiceMapper lCAPSearchDeptUsersCustomizeServiceMapper;

    public AnonymousStructure_77958136444F8791AC740F17B78E0844 lCAPSearchDeptUsers(String name) {
        List<AnonymousStructure_A4435D91E046C17D35D7B07D19FAA844> searchList = new ArrayList<>();
        AnonymousStructure_77958136444F8791AC740F17B78E0844 result = new AnonymousStructure_77958136444F8791AC740F17B78E0844();
        searchList = lCAPSearchDeptUsersCustomizeServiceMapper.getAnonymousStructure_A4435D91E046C17D35D7B07D19FAA844(name); 
        if ((Buildins.function().length(searchList).compareTo(0L) > 0)) {
            result = Buildins.function().createListPage(Buildins.function().listDistinctBy(searchList, Buildins.function().newWithInitiation(new ArrayList<>(), _list1 -> {
    _list1.add((item) -> item.lCAPUser.id);
} )), Buildins.function().length(searchList), AnonymousStructure_77958136444F8791AC740F17B78E0844.class); 
        } else {
        } 

        return result;
    } 

}
