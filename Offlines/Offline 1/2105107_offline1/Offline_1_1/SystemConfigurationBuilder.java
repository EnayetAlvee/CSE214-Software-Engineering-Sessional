package Offline_1_1;

class SystemConfiguration {
    private WebFramework webFramework;

    public void setWebFramework(WebFramework webFramework) {
        this.webFramework = webFramework;
    }

    public void showConfiguration() {
        System.out.println("Web Framework: " + webFramework.getFrameworkName());
    }
}

class SystemConfigurationBuilder {
    private SystemConfiguration config;

    public SystemConfigurationBuilder() {
        this.config = new SystemConfiguration();
    }

    public SystemConfigurationBuilder setWebFramework(String frameworkType) {
        WebFramework webFramework = WebFrameworkFactory.getWebFramework(frameworkType);
        config.setWebFramework(webFramework);
        return this;
    }

    public SystemConfiguration build() {
        return config;
    }
}
