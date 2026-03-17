package Offline_1_1;

// Abstract Factory Interface for creating ticketing system components
interface TicketingSystemFactory {
    Microcontroller createMicrocontroller();
    Display createDisplay();
    Internet createInternet();
    Storage createStorage();
}
