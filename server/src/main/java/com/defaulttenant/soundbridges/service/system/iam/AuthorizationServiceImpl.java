package com.defaulttenant.soundbridges.service.system.iam;

import com.defaulttenant.soundbridges.service.UserResourceService;
import java.util.Objects;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import org.springframework.util.CollectionUtils;
import com.netease.codewave.domain.iam.api.authorization.IAuthorizationService;
import com.netease.codewave.domain.iam.api.domain.Resource;
import org.springframework.stereotype.Service;

/**
* 鉴权系统服务
*/
@Service
public class AuthorizationServiceImpl implements IAuthorizationService {


    @javax.annotation.Resource
    private UserResourceService userResourceService;

    public List<Resource> getUserResourceList(String userId) {
        List<Resource> uiResourceList = new ArrayList<>();
        List<String> list = userResourceService.getUserResourceList(userId);
        if(!CollectionUtils.isEmpty(list)){
            list.forEach(resValue->{
                Resource item = new Resource();
                item.setResourceType("ui");//与前端页约定类型，统一为ui
                item.setResourceValue(resValue);
                uiResourceList.add(item);
            });
        }
        return uiResourceList;
   }



}