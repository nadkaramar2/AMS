package ams.cms.encryptdecrypt;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Map;

@Component
public class FilterPrinter {

    private final ApplicationContext applicationContext;

    public FilterPrinter(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    //@PostConstruct
    public void printFilters() {
        Map<String, FilterRegistrationBean> beans = applicationContext.getBeansOfType(FilterRegistrationBean.class);
        beans.forEach((key, value) -> System.out.println("Filter: " + value.getFilter().getClass().getName()));
    }
}