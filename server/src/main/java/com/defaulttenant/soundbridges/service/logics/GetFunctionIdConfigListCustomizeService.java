package com.defaulttenant.soundbridges.service.logics; 

import com.defaulttenant.soundbridges.config.Constants; 
import com.defaulttenant.soundbridges.domain.structure.anonymous.AnonymousStructure_D700819DA86A160D128E4042F9A4A049; 
import com.defaulttenant.soundbridges.repository.GetFunctionIdConfigListCustomizeServiceMapper; 
import com.netease.codewave.nasl.java.tools.Buildins; 
import java.util.ArrayList; 
import java.util.List; 
import org.slf4j.Logger; 
import org.slf4j.LoggerFactory; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service; 

@Service
public class GetFunctionIdConfigListCustomizeService {

    private static final Logger LCAP_LOGGER = LoggerFactory.getLogger(Constants.LCAP_CUSTOMIZE_LOGGER);

    @Autowired
    private GetFunctionIdConfigListCustomizeServiceMapper getFunctionIdConfigListCustomizeServiceMapper;

    public List<AnonymousStructure_D700819DA86A160D128E4042F9A4A049> getFunctionIdConfigList() {
        List<AnonymousStructure_D700819DA86A160D128E4042F9A4A049> result = new ArrayList<>();
        result = Buildins.function().listTransform(getFunctionIdConfigListCustomizeServiceMapper.getAnonymousStructure_1D3F68CCA8BEC3DD214F9391E9F880A5(), (item) -> item.functionIdConfig); 
        return result;
    } 

}
