package com.framework.springbase.global.config.db;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;

/**
 * ================================================================
 * MyBatis 설정
 * ================================================================
 * MyBatis SqlSessionFactory 및 MapperScan 설정
 * 
 * @author Framework Team
 * @since 1.0.0
 * ================================================================
 */
@Configuration
@MapperScan(
        basePackages = "com.framework.springbase.domain.**.mapper",
        sqlSessionFactoryRef = "sqlSessionFactory"
)
public class MyBatisConfig {

    /**
     * SqlSessionFactory 설정
     */
    @Bean(name = "sqlSessionFactory")
    public SqlSessionFactory sqlSessionFactory(@Qualifier("dataSource") DataSource dataSource) throws Exception {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        sqlSessionFactoryBean.setDataSource(dataSource);
        
        // MyBatis 설정
        org.apache.ibatis.session.Configuration configuration = new org.apache.ibatis.session.Configuration();
        configuration.setMapUnderscoreToCamelCase(true);  // snake_case -> camelCase 자동 변환
        configuration.setCallSettersOnNulls(true);        // NULL 값도 setter 호출
        configuration.setJdbcTypeForNull(org.apache.ibatis.type.JdbcType.NULL);
        sqlSessionFactoryBean.setConfiguration(configuration);
        
        // Mapper XML 위치 설정
        PathMatchingResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        sqlSessionFactoryBean.setMapperLocations(
                resolver.getResources("classpath:/mapper/**/*.xml")
        );
        
        // Type Alias 패키지 설정
        sqlSessionFactoryBean.setTypeAliasesPackage(
                "com.framework.springbase.domain.**.entity," +
                "com.framework.springbase.domain.**.dto"
        );

        return sqlSessionFactoryBean.getObject();
    }

    /**
     * SqlSessionTemplate 설정
     */
    @Bean(name = "sqlSessionTemplate")
    public SqlSessionTemplate sqlSessionTemplate(
            @Qualifier("sqlSessionFactory") SqlSessionFactory sqlSessionFactory) {
        return new SqlSessionTemplate(sqlSessionFactory);
    }
}
