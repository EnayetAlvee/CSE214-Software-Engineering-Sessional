package Offline_1_1;


// WebFramework Interface
interface WebFramework {
    String getFrameworkName();
}


// Django Web Framework Implementation
class DjangoWebFramework implements WebFramework {
    @Override
    public String getFrameworkName() {
        return "Django";
    }
}

// NodeJS Web Framework Implementation
class NodeJSWebFramework implements WebFramework {
    @Override
    public String getFrameworkName() {
        return "NodeJS";
    }
}

class Ruby implements WebFramework {
    @Override
    public String getFrameworkName() {
        return "NodeJS";
    }
}


