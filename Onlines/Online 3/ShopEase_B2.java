import javax.print.attribute.standard.Media;

interface CommunicationTools{
    void sendMessage(String message, Colleague sender);
    
}

class LiveChat implements CommunicationTools{
    @Override
    public void sendMessage(String message, Colleague sender) {
        // TODO Auto-generated method stub
        System.out.println(message +" is send from"+sender +"via livechat");
    }
}
class Email implements CommunicationTools{
    @Override
    public void sendMessage(String message, Colleague sender) {
        // TODO Auto-generated method stub
        System.out.println(message +" is send from"+sender +"via Email");
    }
}
class Phone implements CommunicationTools{
    @Override
    public void sendMessage(String message, Colleague sender) {
        // TODO Auto-generated method stub
        System.out.println(message +" is send from"+sender +"via Phone");
    }
}
interface Mediator {
    void sendMessage(String message, Colleague sender,Colleague reciever);

}
abstract class Colleague {
    protected Mediator mediator;
    

    public Colleague(Mediator mediator) {
        this.mediator = mediator;
    }

    public abstract void receiveMessage(String message);
}

class Inventory extends Colleague {
    public Inventory(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("Inventory received: " + message);
    }
}

class Billing extends Colleague {
    public Billing(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("Billing received: " + message);
    }
}
class Shipping extends Colleague {
    public Shipping(Mediator mediator) {
        super(mediator);
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println("Shipping received: " + message);
    }
}// Concrete Mediator
class ConcreteMediator implements Mediator {
    private CommunicationTools communicationtool;
    private Inventory inventory;
    private Billing billing;
    private Shipping shipping;
    ConcreteMediator(CommunicationTools communicationTool){
        this.communicationtool=communicationTool;
    }

    public void setinventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public void setbilling(Billing billing) {
        this.billing = billing;
    }
    public void setShipping(Shipping shipping){
        this.shipping=shipping;
    }

    @Override
    public void sendMessage(String message, Colleague sender,Colleague reciever) {
        communicationtool.sendMessage(message, sender);
        if (reciever == inventory) {
            billing.receiveMessage(message);
        } else if (reciever == billing) {
            inventory.receiveMessage(message);
        }
        else if(reciever==shipping){
            shipping.receiveMessage(message);
        }
    }
}




public class ShopEase_B2 {
    public static void main(String[] args) {
        
    }
    
}
