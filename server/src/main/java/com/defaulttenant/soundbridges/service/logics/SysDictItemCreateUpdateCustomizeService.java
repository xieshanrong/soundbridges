package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SysDictItemEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_482F97A943F24B2926689AD6BE14797A; 
import com.defaulttenant.soundbridges.repository.SysDictItemCreateUpdateCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SysDictItemEntityService; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.HashMap; 
import java.util.List; 
import java.util.Map; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class SysDictItemCreateUpdateCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SysDictItemCreateUpdateCustomizeServiceMapper sysDictItemCreateUpdateCustomizeServiceMapper;

    @Autowired
    private SysDictItemEntityService sysDictItemEntityService;

    public Map<String, String> sysDictItemCreateUpdate(SysDictItemEntity sysDictItem) {
        List<AnonymousStructure_482F97A943F24B2926689AD6BE14797A> list = new ArrayList<>();
        Map<String, String> result = new HashMap<>();
        if (Buildins.function().hasValue(sysDictItem.dict_code)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "字典编码不能为空！");
            return result;
        } 

        if (Buildins.function().hasValue(sysDictItem.dict_value)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "字典值不能为空！");
            return result;
        } 

        if (Buildins.function().hasValue(sysDictItem.dictGroupId)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "字典组id不能为空！");
            return result;
        } 

{
            Boolean _it0 = Buildins.function().hasValue(sysDictItem.id);
            if (Buildins.function().equals(_it0, true)) {
                list = sysDictItemCreateUpdateCustomizeServiceMapper.getAnonymousStructure_482F97A943F24B2926689AD6BE14797A(sysDictItem); 
            } else if (Buildins.function().equals(_it0, false)) {
                list = sysDictItemCreateUpdateCustomizeServiceMapper.getAnonymousStructure_482F97A943F24B2926689AD6BE14797A1(sysDictItem); 
            } else {
            } 

        } 
        if (Buildins.function().hasValue(list)) {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "已存在当前分组编码数据，无法新增/修改！");
            return result;
        } else {
        } 

        sysDictItemEntityService.createOrUpdate(sysDictItem, null);
        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "操作成功！");
        return result;
    } 

}
