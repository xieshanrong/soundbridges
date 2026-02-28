package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.DictItemListStructure; 
import com.defaulttenant.soundbridges.domain.structure.DictItemResultStructure; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_482F97A943F24B2926689AD6BE14797A; 
import com.defaulttenant.soundbridges.repository.GetDictItemByGroupCodeCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.util.GlobalContext; 
import com.defaulttenant.soundbridges.util.LambdaParamWrapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetDictItemByGroupCodeCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetDictItemByGroupCodeCustomizeServiceMapper getDictItemByGroupCodeCustomizeServiceMapper;

    public DictItemResultStructure getDictItemByGroupCode(String sysDictGroupCode, String userId) {
        List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> resultList = new ArrayList<>();
        List<AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF> groupCodeList = new ArrayList<>();
        List<DictItemListStructure> dictItemData = new ArrayList<>();
        AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF groupCode = new AnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF();
        Long dictItemId = 0L;
        DictItemResultStructure result = new DictItemResultStructure();
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getDictItemByGroupCode---userId:")).append(Buildins.function().toString(GlobalContext.getSessionVariable().currentUser.userId)).append(Buildins.function().toString("，userId:")).append(Buildins.function().toString(userId)).toString()));
        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("getDictItemByGroupCode---sysDictGroupCode:")).append(Buildins.function().toString(sysDictGroupCode)).toString()));
        groupCodeList = getDictItemByGroupCodeCustomizeServiceMapper.getAnonymousStructure_3898EF9700CD0ABB34CB7AB4C2F570DF(sysDictGroupCode); 
        if ((Buildins.function().length(groupCodeList).compareTo(0L) > 0)) {
            groupCode = Buildins.function().get(groupCodeList, 0L); 
            dictItemId = groupCode.sysDictGroup.id; 
        } else {
            result.code = "-2"; 
            result.msg = "数据字典组编码不存在，请核实！"; 

            return result;
        } 

        resultList = getDictItemByGroupCodeCustomizeServiceMapper.getAnonymousStructure_482F97A943F24B2926689AD6BE14797A(dictItemId); 
        for (Long index = 0L; index < resultList.size(); index++) {
            LambdaParamWrapper<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> item = new LambdaParamWrapper<>(resultList.get(index.intValue()));
            Buildins.function().add(dictItemData, Buildins.function().newWithInitiation(new DictItemListStructure(), _bean1 -> {
    _bean1.groupCode = item.param.sysDictItem.dictGroupId; 
    _bean1.groupId = item.param.sysDictItem.id; 
    _bean1.itemCode = item.param.sysDictItem.dict_code; 
    _bean1.itemValue = item.param.sysDictItem.dict_value; 
    _bean1.sort = item.param.sysDictItem.sort; 
} ));
        } 

        result.code = "0"; 
        result.msg = "查询成功！"; 
        result.dictitemList = dictItemData; 

        LCAP_LOGGER.info(Buildins.function().toString(new StringBuilder().append(Buildins.function().toString("调用getDictItemByGroupCode回参：")).append(Buildins.function().toString(result)).toString()));
        return result;
    } 

}
