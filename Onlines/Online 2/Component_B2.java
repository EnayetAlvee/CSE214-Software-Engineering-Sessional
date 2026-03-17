import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

interface Component_B2 {
    double getPrice();

    String getDescription();
}

// Concrete Component representing individual hardware components
class HardwareComponent implements Component_B2 {
    private String name;
    private double price;

    public HardwareComponent(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public String getDescription() {
        return name;
    }
}


class ExtendFeatures{
    private String name;
    private double price;
    ExtendFeatures(String fname,double price){
        this.name=fname;
        this.price=price;
    }

    public double getPrice() {
        return this.price;
    }

    
    public String getName() {
        return this.name;
    }
}


class HardwareComponentAdapter extends HardwareComponent{
    List<ExtendFeatures> featurelists=new ArrayList<ExtendFeatures>(0);
    HardwareComponentAdapter(String name,double price){
        super(name,price);
    }
    public void addextendedfeatures(String fname,double price){
        ExtendFeatures temp=new ExtendFeatures(fname,price);
        featurelists.add(temp);
    }
    public void getextendedFeatures(String fname){
        for (ExtendFeatures extendFeatures : featurelists) {
            if(extendFeatures.getName().equals(fname)){
                
            }
        }
    }
    public void ExtendFeatur(){
        System.out.println("Extended features: ");
    }
    public void display(){
        System.out.println(this.getPrice()+this.getDescription());
    }
}




