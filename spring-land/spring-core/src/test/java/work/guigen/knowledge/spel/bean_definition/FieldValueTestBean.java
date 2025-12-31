package work.guigen.knowledge.spel.bean_definition;


import org.springframework.beans.factory.annotation.Value;

public class FieldValueTestBean {

    @Value("#{ systemProperties['user.region'] }")
    private String defaultLocale;

//    @Value("#{ systemProperties['user.region'] }")
//    public void setDefaultLocale(String defaultLocale) {
//        this.defaultLocale = defaultLocale;
//    }

    public void setDefaultLocale(String defaultLocale) {
        this.defaultLocale = defaultLocale;
    }

    public String getDefaultLocale() {
        return this.defaultLocale;
    }
}