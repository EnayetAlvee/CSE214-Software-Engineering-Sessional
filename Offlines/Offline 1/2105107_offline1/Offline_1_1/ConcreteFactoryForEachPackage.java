package Offline_1_1;

// Factory for Basic Package
class BasicTicketingSystemFactory implements TicketingSystemFactory {
    @Override
    public Microcontroller createMicrocontroller() {
        return new ATMega32();
    }

    @Override
    public Display createDisplay() {
        return new LCD();
    }

    @Override
    public Internet createInternet() {
        return new BasicInternet();
    }

    @Override
    public Storage createStorage() {
        return new SDCard();
    }
}

// Factory for Premium Package
class PremiumTicketingSystemFactory implements TicketingSystemFactory {
    @Override
    public Microcontroller createMicrocontroller() {
        return new RaspberryPi();
    }

    @Override
    public Display createDisplay() {
        return new TouchScreen();
    }

    @Override
    public Internet createInternet() {
        return new EthernetInternet();
    }

    @Override
    public Storage createStorage() {
        return new InbuiltStorage();
    }
}


// Factory for Standard Package
class StandardTicketingSystemFactory implements TicketingSystemFactory {
    @Override
    public Microcontroller createMicrocontroller() {
        return new ArduinoMega();
    }

    @Override
    public Display createDisplay() {
        return new LED();
    }

    @Override
    public Internet createInternet() {
        return new BasicInternet();
    }

    @Override
    public Storage createStorage() {
        return new SDCard();
    }
}

// Factory for Advanced Package
class AdvancedTicketingSystemFactory implements TicketingSystemFactory {
    @Override
    public Microcontroller createMicrocontroller() {
        return new RaspberryPi();
    }

    @Override
    public Display createDisplay() {
        return new OLED();
    }

    @Override
    public Internet createInternet() {
        return new EthernetInternet();
    }

    @Override
    public Storage createStorage() {
        return new InbuiltStorage();
    }
}



