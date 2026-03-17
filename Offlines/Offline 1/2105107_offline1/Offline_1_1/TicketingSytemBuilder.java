package Offline_1_1;

// Client Class to integrate Abstract Factory and Builder Pattern
class TicketingSystemBuilder {
    private Microcontroller microcontroller;
    private Display display;
    private Internet internet;
    private Storage storage;
    private SystemConfiguration configuration;

    public TicketingSystemBuilder(TicketingSystemFactory factory) {
        this.microcontroller = factory.createMicrocontroller();
        this.display = factory.createDisplay();
        this.internet = factory.createInternet();
        this.storage = factory.createStorage();
    }

    // Method to integrate the builder pattern for custom configurations
    public TicketingSystemBuilder withConfiguration(SystemConfigurationBuilder configBuilder) {
        this.configuration = configBuilder.build();
        return this;
    }

    public void buildSystem() {
        microcontroller.addMicrocontroller();
        display.addDisplay();
        internet.addInternet();
        storage.addStorage();
        if (configuration != null) {
            configuration.showConfiguration();
        }
    }
}

