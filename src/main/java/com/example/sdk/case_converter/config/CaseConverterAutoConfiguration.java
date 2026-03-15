package com.example.sdk.case_converter.config;

import com.example.sdk.case_converter.utility.CaseConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CaseConverterAutoConfiguration {

  @Bean
  public CaseConverter caseConverter() {
    return new CaseConverter();
  }
}