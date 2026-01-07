package br.com.leandrocoelho.service.tasks.config;

import org.h2.server.web.JakartaWebServlet;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class H2ConsoleConfig {

    @Bean
    // 2. MUDAR O TIPO GENÉRICO PARA 'JakartaWebServlet'
    public ServletRegistrationBean<JakartaWebServlet> h2Servlet() {

        // 3. INSTANCIAR 'JakartaWebServlet'
        ServletRegistrationBean<JakartaWebServlet> registrationBean = new ServletRegistrationBean<>(new JakartaWebServlet());

        registrationBean.addUrlMappings("/h2-console/*");
        registrationBean.addInitParameter("webAllowOthers", "true");

        return registrationBean;
    }
}
