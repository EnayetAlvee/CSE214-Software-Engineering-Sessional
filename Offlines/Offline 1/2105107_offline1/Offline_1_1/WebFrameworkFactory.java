package Offline_1_1;

// Web Framework Factory
class WebFrameworkFactory {
    public static WebFramework getWebFramework(String frameworkType) {
        if (frameworkType.equalsIgnoreCase("django")) {
            return new DjangoWebFramework();
        } else if (frameworkType.equalsIgnoreCase("nodejs")) {
            return new NodeJSWebFramework();
        } else if(frameworkType.equalsIgnoreCase("ruby")){
            return new Ruby();
        }
         else {
            throw new IllegalArgumentException("Invalid Web Framework selected: " + frameworkType);
        }
    }
}

