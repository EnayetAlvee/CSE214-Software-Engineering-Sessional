package Offline_1_1;
// Concrete implementations for ATMega32 with LCD for the Basic package
class ATMega32 implements Microcontroller {
    @Override
    public void addMicrocontroller() {
        System.out.println("ATMega32 microcontroller added.");
    }
}

class ArduinoMega implements Microcontroller {
    @Override
    public void addMicrocontroller() {
        System.out.println("Arduino Mega microcontroller added.");
    }
}

// Concrete implementations for Raspberry Pi with Touch Screen for the Premium package
class RaspberryPi implements Microcontroller {
    @Override
    public void addMicrocontroller() {
        System.out.println("Raspberry Pi microcontroller added.");
    }
}

class LCD implements Display {
    @Override
    public void addDisplay() {
        System.out.println("LCD Display added.");
    }
}
class TouchScreen implements Display {
    @Override
    public void addDisplay() {
        System.out.println("Touch Screen Display added.");
    }
}

class LED implements Display {
    @Override
    public void addDisplay() {
        System.out.println("LED Display added.");
    }
}
class OLED implements Display {
    @Override
    public void addDisplay() {
        System.out.println("OLED Display added.");
    }
}



class SDCard implements Storage {
    @Override
    public void addStorage() {
        System.out.println("SD Card storage added.");
    }
}

class InbuiltStorage implements Storage {
    @Override
    public void addStorage() {
        System.out.println("Inbuilt storage added.");
    }
}



class BasicInternet implements Internet {
    @Override
    public void addInternet() {
        System.out.println("WiFi or GSM Module added.");
    }
}

class EthernetInternet implements Internet {
    @Override
    public void addInternet() {
        System.out.println("Ethernet Module added with wifi/gsm.");
    }
}


