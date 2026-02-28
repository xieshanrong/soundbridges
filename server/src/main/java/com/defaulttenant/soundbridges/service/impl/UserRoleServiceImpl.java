package com.defaulttenant.soundbridges.service.impl;

import com.defaulttenant.soundbridges.domain.entities.LCAPRole;
import com.defaulttenant.soundbridges.domain.entities.LCAPUserRoleMapping;
import com.defaulttenant.soundbridges.service.dto.filters.AbstractQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.StringLiteralQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.NumericLiteralQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ColumnQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.compare.EqualQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.InQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.logic.binary.matching.InQueryFilter;
import com.defaulttenant.soundbridges.service.dto.filters.atomic.ListLiteralQueryFilter;
import com.defaulttenant.soundbridges.service.entities.LCAPRoleService;
import com.defaulttenant.soundbridges.service.entities.LCAPUserRoleMappingService;
import com.defaulttenant.soundbridges.repository.LCAPUserResUnionMapper;
import com.defaulttenant.soundbridges.service.entities.LCAPUserService;
import com.defaulttenant.soundbridges.domain.entities.LCAPUser;
import com.defaulttenant.soundbridges.service.UserRoleService;
import com.defaulttenant.soundbridges.web.dto.RoleListReqDTO;
import com.defaulttenant.soundbridges.web.dto.UserListResDTO;
import com.defaulttenant.soundbridges.web.dto.RoleListResDTO;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.Collections;
/**
* auto generate UserRoleServiceImpl logic
* 权限下沉情况下 处理角色下用户逻辑
*
* @author sys
*/
@Service
public class UserRoleServiceImpl implements UserRoleService{

    private Logger log = LoggerFactory.getLogger(UserRoleServiceImpl.class);
    @Resource
    private LCAPUserRoleMappingService lcapUserRoleMappingService;

    @Resource
    private LCAPRoleService lcapRoleService;

    @Resource
    private LCAPUserResUnionMapper lcapUserResUnionMapper;

    @Resource
    private LCAPUserService lcapUserService;

    @Override
    public List<String> getUserListByRoleName(String roleName) {
        if (Objects.isNull(roleName)) {
            log.warn("查询角色下用户，角色名为空");
            return new ArrayList<>();
        }
        List<LCAPUserRoleMapping> userRoleMappings = lcapUserRoleMappingService.list(null);
        if (CollectionUtils.isEmpty(userRoleMappings)) {
            log.warn("查询用户角色映射关系为空");
            return new ArrayList<>();
        }

        AbstractQueryFilter queryFilter = new EqualQueryFilter()
            .left(new ColumnQueryFilter(null, null, "name", "name"))
            .right(new StringLiteralQueryFilter(roleName));
        // 因为同一个应用下角色不能重名，所以可以根据角色名取出唯一值
        Optional<LCAPRole> first = lcapRoleService.list(queryFilter).stream().findFirst();
        if (!first.isPresent()) {
            log.warn("查询 {} 角色结果为空", roleName);
            return new ArrayList<>();
        }
        Long id = first.get().getId();
        return userRoleMappings.stream().filter(x -> Objects.equals(x.getRoleId(), id)).map(LCAPUserRoleMapping::getUserName).distinct().collect(Collectors.toList());
    }


    @Override
    public List<UserListResDTO> getCompleteUserListByRoleName(String roleName) {
        if (Objects.isNull(roleName)) {
            log.warn("查询角色下用户，角色名为空");
            return new ArrayList<>();
        }
        AbstractQueryFilter queryFilter = new EqualQueryFilter().left(new ColumnQueryFilter("LCAPRole", "lcap_role_49dec6", "name", "name")).right(new StringLiteralQueryFilter(roleName));
        // 因为同一个应用下角色不能重名，所以可以根据角色名取出唯一值
        Optional<LCAPRole> first = lcapRoleService.list(queryFilter).stream().findFirst();
        if (!first.isPresent()) {
            log.warn("查询 {} 角色结果为空", roleName);
            return new ArrayList<>();
        }
        Long id = first.get().getId();
        queryFilter = new EqualQueryFilter().left(new ColumnQueryFilter("LCAPUserRoleMapping","lcap_user_role_mapping_49dec6", "roleId", "role_id")).right(new NumericLiteralQueryFilter(String.valueOf(id)));
        List<LCAPUserRoleMapping> userRoleMappings = lcapUserRoleMappingService.list(queryFilter);
        if (CollectionUtils.isEmpty(userRoleMappings)) {
            log.warn("查询用户角色映射关系为空");
            return new ArrayList<>();
        }
        List<String> batchIdList = userRoleMappings.stream().map(LCAPUserRoleMapping::getUserId).distinct().collect(Collectors.toList());
        AbstractQueryFilter inQueryFilter = new InQueryFilter().left(new ColumnQueryFilter("LCAPUser", "lcap_user_49dec6", "userId", "user_id")).right(new ListLiteralQueryFilter(batchIdList));
        List<LCAPUser> lcapUsers = lcapUserService.list(inQueryFilter);
        return lcapUsers.stream().map(x -> {
            UserListResDTO userData = new UserListResDTO();
            userData.setUserId(x.getUserId());
            userData.setDisplayName(x.getDisplayName());
            userData.setUserName(x.getUserName());
            userData.setSource(x.getSource().getCode());
            return userData;
        }).collect(Collectors.toList());

    }

    @Override
    public List<RoleListResDTO> getRoleList(RoleListReqDTO reqDTO) {
        String nameFilter = StringUtils.isEmpty(reqDTO.getRoleName()) ? "": reqDTO.getRoleName();
        if(Objects.isNull(reqDTO.getLimit())){
            reqDTO.setLimit(2000);
        }
        if(Objects.isNull(reqDTO.getOffset())){
            reqDTO.setOffset(0);
        }
        List<LCAPRole> lcapRoles = lcapUserResUnionMapper.pageQueryRole(reqDTO.getLimit(),reqDTO.getOffset(),nameFilter);
        return lcapRoles.stream().map(x -> {
            RoleListResDTO roleListResDTO = new RoleListResDTO();
            roleListResDTO.setRoleName(x.getName());
            roleListResDTO.setEnv("");
            roleListResDTO.setRoleId(x.getUuid());
            return roleListResDTO;
         }).collect(Collectors.toList());
    }
}
