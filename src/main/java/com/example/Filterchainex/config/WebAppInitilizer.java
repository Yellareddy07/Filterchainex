package com.example.Filterchainex.config;

import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebAppInitilizer extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        Class[] configfiles = {MyAppConfig.class};
        return configfiles;
    }

    @Override
    protected String[] getServletMappings() {
        String[] mappings={"/"};
        return mappings;
    }
}
