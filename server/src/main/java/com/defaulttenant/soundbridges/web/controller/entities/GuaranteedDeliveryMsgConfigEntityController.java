package com.defaulttenant.soundbridges.web.controller.entities;

import java.io.Serializable;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Arrays;
import java.math.BigDecimal;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.*;

import com.defaulttenant.soundbridges.domain.PageOf;
import com.defaulttenant.soundbridges.domain.entities.GuaranteedDeliveryMsgConfigEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.EntityFilter;
import com.defaulttenant.soundbridges.service.dto.filters.FilterWrapper;
import com.defaulttenant.soundbridges.service.entities.GuaranteedDeliveryMsgConfigEntityService;
import com.defaulttenant.soundbridges.util.JacksonUtils;
import com.defaulttenant.soundbridges.web.ApiReturn;
import com.defaulttenant.soundbridges.web.validation.*;

/**
* auto generate GuaranteedDeliveryMsgConfigEntity controller
*
* @author sys
*/
@RestController
public class GuaranteedDeliveryMsgConfigEntityController {
    @Resource
    private GuaranteedDeliveryMsgConfigEntityService service;



    /**
    * auto gen create method
    **/
    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/guaranteedDeliveryMsgPage/0",rules = { @ValidationRule(value = "maxLength",targetName = "body.templateContent",argvs = "{\"max\":4000}")})})
    @PostMapping("/api/guaranteed-delivery-msg-config")
    public ApiReturn<GuaranteedDeliveryMsgConfigEntity> create(@RequestBody GuaranteedDeliveryMsgConfigEntity body) {
        return ApiReturn.of(service.create(body));
    }

    /**
    * auto gen update method
    **/
    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/guaranteedDeliveryMsgPage/0",rules = { @ValidationRule(value = "maxLength",targetName = "filter.entity.templateContent",argvs = "{\"max\":4000}")})})
    @PutMapping("/api/guaranteed-delivery-msg-config")
    public ApiReturn<GuaranteedDeliveryMsgConfigEntity> update(@RequestBody EntityFilter filter) {
        if (filter == null || filter.getEntity() == null) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "");
        }
        Map map = filter.getEntity();
        GuaranteedDeliveryMsgConfigEntity entity = JacksonUtils.fromJson(map, GuaranteedDeliveryMsgConfigEntity.class);
        List<String> updateFields = filter.getProperties();
        return ApiReturn.of(service.update(entity, updateFields));
    }

    /**
    * auto gen delete method
    **/
    @Validation(value = { @ValidationRuleGroup(value = "/dashboard/guaranteedDeliveryMsgPage/0",rules = { })})
    @DeleteMapping("/api/guaranteed-delivery-msg-config")
    public ApiReturn<Long> delete( @RequestParam(required = true) Long id ) { 
        return ApiReturn.of(service.delete( id )); 
    }


    /**
    * auto gen import method
    **/
    @PostMapping("/api/guaranteed-delivery-msg-config/import")
    public ApiReturn<String> importEntities(@RequestParam("file") MultipartFile file) {
        return ApiReturn.of(service.importFile(file));
    }

}