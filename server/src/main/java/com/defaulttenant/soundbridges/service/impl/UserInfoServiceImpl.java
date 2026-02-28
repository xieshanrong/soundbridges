package com.defaulttenant.soundbridges.service.impl;

import com.defaulttenant.soundbridges.domain.entities.LCAPUser;
import com.defaulttenant.soundbridges.repository.LCAPUserInfoMapper;
import com.defaulttenant.soundbridges.service.UserInfoService;
import com.defaulttenant.soundbridges.web.dto.UserListReqDTO;
import com.defaulttenant.soundbridges.web.dto.UserListResDTO;
import com.netease.codewave.domain.iam.api.domain.Page;
import com.netease.codewave.domain.iam.api.domain.User;
import com.netease.codewave.domain.iam.api.domain.UserQuery;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.Collections;
import org.springframework.util.CollectionUtils;

/**
* auto generate UserInfoServiceImpl
*
* 应用内用户相关的系统逻辑
*
* @author sys
*/
@Service
public class UserInfoServiceImpl implements UserInfoService {
    private Logger logger = LoggerFactory.getLogger(UserInfoServiceImpl.class);
    @Resource
    private LCAPUserInfoMapper lcapUserInfoMapper;

    /**
     * 用户下沉的用户获取逻辑
     *
     * @return
     */
    @Override
    public List<UserListResDTO> getUserListFromAppOrNuims(UserListReqDTO reqDTO) {
        String userNameFilter = reqDTO.getUserNameFilter();
        String nameFilter = Objects.isNull(userNameFilter) ? StringUtils.EMPTY : userNameFilter;
        List<LCAPUser> lcapUsers = lcapUserInfoMapper.pageQuery(reqDTO.getLimit(), reqDTO.getOffset(), nameFilter, null);
            
        return lcapUsers.stream().map(x -> {
            UserListResDTO userData = new UserListResDTO();
            userData.setUserId(x.getUserId());
            userData.setUserName(x.getUserName());
            userData.setSource(x.getSource().getCode());
            return userData;
        }).collect(Collectors.toList());
    }


    @Override
    public Page<User> getUserPage(UserQuery userQuery) {
        String userNameFilter = userQuery.getUserName();
        String nameFilter = Objects.isNull(userNameFilter) ? StringUtils.EMPTY : userNameFilter;
        int offset = (int) ((userQuery.getPageIndex() - 1) * userQuery.getPageSize());
        int size = Math.toIntExact(userQuery.getPageSize());
        List<LCAPUser> lcapUsers = lcapUserInfoMapper.pageQuery(size,offset, nameFilter, userQuery.getExcludeUserNameList());
        Long total = lcapUserInfoMapper.pageQueryCount(nameFilter, userQuery.getExcludeUserNameList());
        List<User> userList = lcapUsers.stream().map(x -> {
            User userData = new User();
            userData.setUserId(x.getUserId());
            userData.setUserName(x.getUserName());
            userData.setSource(x.getSource().getCode());
            return userData;
            }).collect(Collectors.toList());
        return Page.of(userList, total, userQuery.getPageIndex(), userQuery.getPageSize());
     }
}
