package com.defaulttenant.soundbridges.repository;

import com.defaulttenant.soundbridges.domain.entities.LCAPUser;
import com.defaulttenant.soundbridges.domain.entities.LCAPUserDeptMapping;
import com.defaulttenant.soundbridges.web.dto.UserListResDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* auto generate LCAPLoadUserRoleMappingTableViewCustomizeService Mapper
*
* @author sys
*/
public interface UserDeptMappingMapper {

    LCAPUserDeptMapping selectLeader(@Param("userId") String userId);

    LCAPUserDeptMapping selectLeaderByDeptId(@Param("deptId") String deptId);

    List<LCAPUserDeptMapping> selectByUserId(@Param("userId") String userId);

    List<LCAPUser> getUserByDept(@Param("deptId")String deptId,@Param("onlyLeader") Boolean onlyLeader);

    LCAPUser getUserByUserId(@Param("userId")String userId);

}
