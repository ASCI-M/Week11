public class Maize extends Crop 
{
    private double harvestedQuantity;//total quantity of maize that is harvested
    
    Maize(String cropName , String season , double landArea , double harvestedQuantity){
        super(cropName ,season ,landArea);
        this.harvestedQuantity=harvestedQuantity;
    }
    
    @Override
    double calculateYield(){
        return harvestedQuantity/super.getLandArea();// formula for : total yeild of a crop  = total harvested / total land from which the crop was harvested(quantity per land area)
    }
    String calculateWaterRequirement(){
        return "Low Water Requirement";
    }
    void displayCropInfo(){
        super.displayCropInfo();
        System.out.println("Harvested maize quantity is : "+this.harvestedQuantity);
    }
    
   @Override
    public double calculateTransportCost(){
        return this.harvestedQuantity*700 + super.calculateTransportCost();//cost Rs. = 700/harvestedQuantity for mini train + 15000 (basic cost for transportation)
    }
    public String getTransportMethod(){
        return super.getTransportMethod()+"Mini Train";// village based mode transport
    }
}