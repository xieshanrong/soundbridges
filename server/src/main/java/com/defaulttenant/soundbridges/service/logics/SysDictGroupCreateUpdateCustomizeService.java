package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.entities.SysDictGroupEntity; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_581F4B07E48163B810A540AA11794EA5; 
import com.defaulttenant.soundbridges.repository.SysDictGroupCreateUpdateCustomizeServiceMapper; 
import com.defaulttenant.soundbridges.service.entities.SysDictGroupEntityService; 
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
public class SysDictGroupCreateUpdateCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private SysDictGroupCreateUpdateCustomizeServiceMapper sysDictGroupCreateUpdateCustomizeServiceMapper;

    @Autowired
    private SysDictGroupEntityService sysDictGroupEntityService;

    public Map<String, String> sysDictGroupCreateUpdate(SysDictGroupEntity sysDictGroup) {
        List<AnonymousStructure_581F4B07E48163B810A540AA11794EA5> list = new ArrayList<>();
        Map<String, String> result = new HashMap<>();
        if (Buildins.function().hasValue(sysDictGroup.dictGroupName)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "分组名不能为空！");
            return result;
        } 

        if (Buildins.function().hasValue(sysDictGroup.dictGroupType)) {
        } else {
            Buildins.function().mapPut(result, "code", "-1");
            Buildins.function().mapPut(result, "msg", "字典类型不能为空！");
            return result;
        } 

{
            Boolean _it0 = Buildins.function().hasValue(sysDictGroup.id);
            if (Buildins.function().equals(_it0, true)) {
                list = sysDictGroupCreateUpdateCustomizeServiceMapper.getAnonymousStructure_581F4B07E48163B810A540AA11794EA5(sysDictGroup); 
            } else if (Buildins.function().equals(_it0, false)) {
                list = sysDictGroupCreateUpdateCustomizeServiceMapper.getAnonymousStructure_581F4B07E48163B810A540AA11794EA51(sysDictGroup); 
            } else {
            } 

        } 
        if (Buildins.function().hasValue(list)) {
            Buildins.function().mapPut(result, "code", "-2");
            Buildins.function().mapPut(result, "msg", "已存在当前分组编码数据，无法新增/修改！");
            return result;
        } else {
        } 

        sysDictGroupEntityService.createOrUpdate(sysDictGroup, null);
        Buildins.function().mapPut(result, "code", "1");
        Buildins.function().mapPut(result, "msg", "操作成功！");
        return result;
    } 

}
