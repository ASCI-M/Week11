public class Rice extends Crop 
{
    private double harvestedQuantity;//total quantity of rice that is harvested
    
    Rice(String cropName , String season , double landArea , double harvestedQuantity){
        super(cropName ,season ,landArea);
        this.harvestedQuantity=harvestedQuantity;
    }
    
    @Override
    double calculateYield(){
        return harvestedQuantity/super.getLandArea();// formula for : total yeild of a crop  = total harvested / total land from which the crop was harvested(quantity per land area)
    }
    String calculateWaterRequirement(){
        return "High Water Requirement";
    }
    void displayCropInfo(){
        super.displayCropInfo();
        System.out.println("Harvested rice quantity is : "+this.harvestedQuantity);
    }
    
    @Override
    public double calculateTransportCost(){
        return this.harvestedQuantity*500 + super.calculateTransportCost();//cost Rs. = 500/harvestedQuantity for horse cart + 15000 (basic cost for transportation)
    }
    public String getTransportMethod(){
        return super.getTransportMethod()+"Horse Cart";// village based mode transport
    }
}