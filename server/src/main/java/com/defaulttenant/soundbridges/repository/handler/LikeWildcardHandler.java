package com.defaulttenant.soundbridges.repository.handler;

import org.apache.ibatis.type.BaseTypeHandler;
import org.apache.ibatis.type.JdbcType;

import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


/**
 * like通配符漏洞值处理器
 **/
public class LikeWildcardHandler extends BaseTypeHandler  {

    @Override
    public void setNonNullParameter(PreparedStatement preparedStatement, int i, Object str, JdbcType jdbcType) throws SQLException {
        if (str instanceof String) {
            String value = ((String) str).replace("@", "@@")
                    .replace("%", "@%")
                    .replace("_", "@_")
                    .replace("\\", "@\\")
                    .replace("[", "@[");
            preparedStatement.setString(i, value);
        } else {
            preparedStatement.setObject(i, str);
        }
    }

    @Override
    public Object getNullableResult(ResultSet rs, String columnName) throws SQLException {
        return rs.getObject(columnName);
    }

    @Override
    public Object getNullableResult(ResultSet resultSet, int i) throws SQLException {
        return resultSet.getObject(i);
    }

    @Override
    public Object getNullableResult(CallableStatement callableStatement, int i) throws SQLException {
        return callableStatement.getObject(i);
    }
}