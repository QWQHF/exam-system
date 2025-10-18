package com.hf.exam.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * projectName: com.hf.exam.config
 *
 * @author: hf
 * description:
 */
@Configuration
@MapperScan("com.hf.exam.mapper")
public class MybatisPlusConfiguration {

}