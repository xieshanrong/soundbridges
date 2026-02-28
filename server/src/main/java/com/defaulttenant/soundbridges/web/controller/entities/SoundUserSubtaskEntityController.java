package com.defaulttenant.soundbridges.web.controller.entities;

import java.io.Serializable;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Arrays;
import java.math.BigDecimal;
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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;

import com.defaulttenant.soundbridges.domain.PageOf;
import com.defaulttenant.soundbridges.domain.entities.SoundUserSubtaskEntity;
import com.defaulttenant.soundbridges.domain.enumeration.*;
import com.defaulttenant.soundbridges.exception.HttpCodeException;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.EntityFilter;
import com.defaulttenant.soundbridges.service.dto.filters.FilterWrapper;
import com.defaulttenant.soundbridges.service.entities.SoundUserSubtaskEntityService;
import com.defaulttenant.soundbridges.util.JacksonUtils;
import com.defaulttenant.soundbridges.web.ApiReturn;

/**
* auto generate SoundUserSubtaskEntity controller
*
* @author sys
*/
@RestController
public class SoundUserSubtaskEntityController {
    @Autowired
    private SoundUserSubtaskEntityService service;



    /**
    * auto gen create method
    **/
    @PostMapping("/api/sound-user-subtask")
    public ApiReturn<SoundUserSubtaskEntity> create(@RequestBody SoundUserSubtaskEntity body) {
        return ApiReturn.of(service.create(body));
    }

    /**
    * auto gen update method
    **/
    @PutMapping("/api/sound-user-subtask")
    public ApiReturn<SoundUserSubtaskEntity> update(@RequestBody EntityFilter filter) {
        if (filter == null || filter.getEntity() == null) {
            throw new HttpCodeException(400, ErrorCodeEnum.PARAM_REQUIRED.code, "");
        }
        Map map = filter.getEntity();
        SoundUserSubtaskEntity entity = JacksonUtils.fromJson(map, SoundUserSubtaskEntity.class);
        List<String> updateFields = filter.getProperties();
        return ApiReturn.of(service.update(entity, updateFields));
    }

    /**
    * auto gen delete method
    **/
    @DeleteMapping("/api/sound-user-subtask")
    public ApiReturn<Long> delete( @RequestParam(required = true) Long id ) { 
        return ApiReturn.of(service.delete( id )); 
    }


    /**
    * auto gen import method
    **/
    @PostMapping("/api/sound-user-subtask/import")
    public ApiReturn<String> importEntities(@RequestParam("file") MultipartFile file) {
        return ApiReturn.of(service.importFile(file));
    }

}