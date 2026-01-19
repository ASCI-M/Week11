public class Wheat extends Crop
{
    private double harvestedQuantity;//total quantity of wheat that is harvested
    
    Wheat(String cropName , String season , double landArea , double harvestedQuantity){
        super(cropName ,season ,landArea);
        this.harvestedQuantity=harvestedQuantity;
    }
    
    @Override
    double calculateYield(){
        return harvestedQuantity/super.getLandArea();// formula for : total yeild of a crop  = total harvested / total land from which the crop was harvested(quantity per area)
    }
    String calculateWaterRequirement(){
        return "Moderate Water Requirement";
    }
    void displayCropInfo(){
        super.displayCropInfo();
        System.out.println("Harvested wheat quantity is : "+this.harvestedQuantity);
    }
    
    @Override
    public double calculateTransportCost(){
        return this.harvestedQuantity*300 + super.calculateTransportCost();//cost Rs. = 300/harvestedQuantity for bullock cart + 15000 (basic cost for transportation)
    }
    public String getTransportMethod(){
        return super.getTransportMethod()+"Bullock Cart";// village based mode transport
    }
}