package com.rb.initailzer;

import com.rb.config.BikeWebMVCConfig;
import com.rb.config.RootConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.ContextLoaderListener;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

public class BkeWebApplicationInitalizer  implements WebApplicationInitializer {
    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {

        AnnotationConfigWebApplicationContext rootAnnotationConfigWebApplicationContext = null;
        AnnotationConfigWebApplicationContext servletAnnotationConfigApplicationContext = null;
        ContextLoaderListener cll = null;
        DispatcherServlet dispatcherServlet = null;

        rootAnnotationConfigWebApplicationContext = new AnnotationConfigWebApplicationContext();
        rootAnnotationConfigWebApplicationContext.register(RootConfig.class);
        cll = new ContextLoaderListener(rootAnnotationConfigWebApplicationContext);
        servletContext.addListener(cll);

        servletAnnotationConfigApplicationContext = new AnnotationConfigWebApplicationContext();
        servletAnnotationConfigApplicationContext.register(BikeWebMVCConfig.class);
        dispatcherServlet = new DispatcherServlet(servletAnnotationConfigApplicationContext);
        ServletRegistration.Dynamic dynamic = servletContext.addServlet("dispatcher", dispatcherServlet);
        dynamic.addMapping("*.htm");
        dynamic.setLoadOnStartup(1);

    }
}
