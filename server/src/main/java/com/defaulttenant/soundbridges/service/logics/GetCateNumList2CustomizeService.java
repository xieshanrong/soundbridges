package com.defaulttenant.soundbridges.service.logics; 

import com.cola.standardLog.api.LogService; 
import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.enumeration.MaterTypeEnum; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_324B20DF77326A532457DC455C65A921; 
import com.defaulttenant.soundbridges.repository.GetCateNumList2CustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.JacksonUtils; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetCateNumList2CustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private LogService logService;

    @Autowired
    private GetCateNumList2CustomizeServiceMapper getCateNumList2CustomizeServiceMapper;

    public List<AnonymousStructure_324B20DF77326A532457DC455C65A921> getCateNumList2(MaterTypeEnum category) {
        List<AnonymousStructure_324B20DF77326A532457DC455C65A921> result = new ArrayList<>();
        logService.logMethodInput("getCateNumList2", GlobalContext.getSessionVariable().currentUser.userId, JacksonUtils.toJson(category));
        if (Buildins.function().hasValue(category)) {
{
                MaterTypeEnum _it0 = category;
                if (Buildins.function().equals(_it0, MaterTypeEnum.FIELD_4)) {
                    result = getCateNumList2CustomizeServiceMapper.getSql1(GlobalContext.getSessionVariable().currentUser); 
                } else if (Buildins.function().equals(_it0, MaterTypeEnum.FIELD_6)) {
                    result = getCateNumList2CustomizeServiceMapper.getSql2(GlobalContext.getSessionVariable().currentUser); 
                    Buildins.function().insert(result, 0L, Buildins.function().newWithInitiation(new AnonymousStructure_324B20DF77326A532457DC455C65A921(), _bean1 -> {
    _bean1.materialName = "新增用语"; 
    _bean1.category = MaterTypeEnum.FIELD_6; 
    _bean1.cover3 = "https://yyq.ability.yun.139.com/upload/1761895920216_2996e21516904ddda7675e00798b3280.png?fileName=1761895920216_2996e21516904ddda7675e00798b3280.png&fut=1770963619502&ai=49dec575-07eb-485e-b6d7-daedce96cc1b&con=lcap_default_connection&fpp=/app";
    _bean1.progress = 0L; 
    _bean1.id = null; 
} ));
                } else {
                    result = getCateNumList2CustomizeServiceMapper.getSql3(GlobalContext.getSessionVariable().currentUser, category); 
                } 

            } 
        } else {
        } 

        logService.logMethodOutput("getCateNumList2", GlobalContext.getSessionVariable().currentUser.userId, JacksonUtils.toJson(result));
        return result;
    } 

}
