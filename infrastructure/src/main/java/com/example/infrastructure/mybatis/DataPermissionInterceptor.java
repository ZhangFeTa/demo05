package com.example.infrastructure.mybatis;

import com.baomidou.mybatisplus.extension.plugins.inner.InnerInterceptor;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.statement.select.PlainSelect;
import net.sf.jsqlparser.statement.select.Select;
import org.apache.ibatis.executor.executor.BatchExecutor;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;

import java.sql.Connection;
import java.util.Properties;

@Slf4j
public class DataPermissionInterceptor implements InnerInterceptor {

    @Override
    public void beforeQuery(org.apache.ibatis.executor.Executor executor, MappedStatement ms, Object parameter, RowBounds rowBounds, ResultHandler resultHandler, BoundSql boundSql) {
        String originalSql = boundSql.getSql();
        log.debug("Original SQL: {}", originalSql);
        
        // Mocking data scope logic
        // In a real scenario, get LoginUser from SecurityContext and check data_scope
        String dataScope = "dept_only"; // Example: Only show data for current department
        
        if ("dept_only".equals(dataScope)) {
            try {
                Select select = (Select) CCJSqlParserUtil.parse(originalSql);
                PlainSelect plainSelect = select.getPlainSelect();
                
                Expression where = plainSelect.getWhere();
                Expression deptCondition = CCJSqlParserUtil.parseCondExpression("dept_id = 1"); // Mocked dept_id
                
                if (where == null) {
                    plainSelect.setWhere(deptCondition);
                } else {
                    plainSelect.setWhere(new AndExpression(where, deptCondition));
                }
                
                // Reflection to set new SQL (or use MyBatis-Plus's utility if available)
                // This is a simplified example. MyBatis-Plus's inner interceptors usually handle this differently.
                log.debug("Modified SQL: {}", select.toString());
            } catch (Exception e) {
                log.error("Failed to parse SQL: {}", e.getMessage());
            }
        }
    }
}
